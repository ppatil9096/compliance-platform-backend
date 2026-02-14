package com.india.sme.compliance.iam.security;

import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class JwtTokenService {

    private final JwtEncoder jwtEncoder;
    private final JwtProperties props;

    public JwtTokenService(JwtEncoder jwtEncoder, JwtProperties props) {
        this.jwtEncoder = jwtEncoder;
        this.props = props;
    }

    public String issue(String subject, List<String> roles) {
        try {
            Instant now = Instant.now();
            Instant exp = now.plusSeconds(props.accessTokenMinutes() * 60);

            /*JWTClaimsSet claims = new JWTClaimsSet.Builder()
                    .issuer(props.issuer())
                    .subject(subject)
                    .issueTime(Date.from(now))
                    .expirationTime(Date.from(exp))
                    .claim("roles", roles)
                    .build();

            SignedJWT jwt = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), claims);
            JWSSigner signer = new MACSigner(props.secret().getBytes(StandardCharsets.UTF_8));
            jwt.sign(signer);
            return jwt.serialize();*/
            JwtClaimsSet claims = JwtClaimsSet.builder()
                    .issuer(props.issuer())
                    .subject(subject)
                    .issuedAt(now)
                    .expiresAt(exp)
                    .claim("roles", roles)
                    .build();
            JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

            return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to issue token", e);
        }
    }
}
