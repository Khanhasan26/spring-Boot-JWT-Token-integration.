package com.task1.project.hospitalManagement.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class WebSecurityConfig {

    private final OAuth2SuccessHandler oAuth2SuccessHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers(
                            "/api/patients/all",
                            "/oauth2/**",
                            "/login/**",
                            "/patients/**",
                            "/api/css/**",
                            "/css/**"
                    )
                    .permitAll()
                    .anyRequest().authenticated()
            )
            .oauth2Login(oauth2 -> oauth2
                    .failureHandler((request, response, exception) -> {
                        log.error("OAuth2 error: {}", exception.getMessage());
                    })
                    .successHandler(oAuth2SuccessHandler)
            )
            .formLogin(form -> form.disable());  
        return httpSecurity.build();

    }

}
