package com.app.auth;


import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Date;

import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.entity.UserEntity;
import com.app.exception.BadRequestException;
import com.app.exception.ServerErrorException;
import com.app.repository.UserRepository;
import com.app.request.SignupRequest;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.KeyLengthException;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
    private final int JWT_EXPIRATION_MINUTES = 60;
    private final String JWT_PRIVATE_KEY = "ZSHfUaLdAQlXdnnbgSVIFWba8Iutqq3X4QBosTnO81d";

    /**
     * 
     * @param request サインアップリクエスト
     * @return
     */
    public String signup(SignupRequest request){
        // 同じメールアドレスのユーザーが既に存在する場合は例外を投げる
        boolean isExistEmail = userRepository.existsByEmail(request.getEmail());
        if (isExistEmail) {
            throw new BadRequestException();
        }

        // パスワード暗号化
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        // ユーザー作成
        UserEntity createdUserEntity = userRepository.save(new UserEntity(request, encodedPassword));

        // JWT作成
        SignedJWT signedJWT = createJws(createdUserEntity);

        // Base64エンコード
        return signedJWT.serialize();
    }

    public SignedJWT createJws(UserEntity userEntity) {
        // 秘密鍵の作成
        byte[] sharedSecret = JWT_PRIVATE_KEY.getBytes(StandardCharsets.UTF_8);
        System.out.println("\n\n\n\n\nsecretBytesLength: " + sharedSecret.length);

        // HMAC署名者の作成
        JWSSigner signer;
        try {
            signer = new MACSigner(sharedSecret);
        } catch (KeyLengthException e) {
            throw new ServerErrorException();
        }

        // ヘッダーの作成
        JWSHeader jwsHeader = new JWSHeader(JWSAlgorithm.HS256);

        // トークンの有効期限の作成
        Date exp = Date.from(Instant.now());

        // ペイロードの作成
        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                                                    .subject(String.valueOf(userEntity.getId()))
                                                    .expirationTime(exp)
                                                    .claim("name", userEntity.getName())
                                                    .claim("email", userEntity.getEmail())
                                                    .build();
        SignedJWT signedJWT = new SignedJWT(jwsHeader, jwtClaimsSet);

        // 署名
        try {
            signedJWT.sign(signer);
        } catch (JOSEException e) {
            throw new ServerErrorException();
        }
        
        return signedJWT;
    }
}
