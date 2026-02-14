package com.india.sme.compliance.iam.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class DemoUsersConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(PasswordEncoder encoder) {
        var admin = User.withUsername("admin").password(encoder.encode("admin"))
                .roles("ADMIN")
                .build();
        var owner = User.withUsername("owner").password(encoder.encode("owner"))
                .roles("OWNER")
                .build();
        var reviewer = User.withUsername("reviewer").password(encoder.encode("reviewer"))
                .roles("REVIEWER")
                .build();
        var auditor = User.withUsername("auditor").password(encoder.encode("auditor"))
                .roles("AUDITOR")
                .build();
        return new InMemoryUserDetailsManager(admin, owner, reviewer, auditor);
    }
}
