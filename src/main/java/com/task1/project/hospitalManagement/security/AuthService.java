package com.task1.project.hospitalManagement.security;



import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import jakarta.servlet.http.HttpServletResponse;
import com.task1.project.hospitalManagement.dto.LoginResponseDto;
import com.task1.project.hospitalManagement.entity.Patient;
import com.task1.project.hospitalManagement.entity.type.AuthProviderType;
import com.task1.project.hospitalManagement.repository.PatientRepository;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthUtil authUtil;
    private final PatientRepository patientRepository;

    @Transactional
    public ResponseEntity<LoginResponseDto> handleOAuth2LoginRequest(OAuth2User oAuth2User, String registrationId,HttpServletResponse response) {
        AuthProviderType providerType = authUtil.getProviderTypeFromRegistrationId(registrationId);
        String providerId = authUtil.determineProviderIdFromOAuth2User(oAuth2User, registrationId);

        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        Patient patient = patientRepository.findByEmail(email).orElse(null);

        if (patient == null) {

            patient = Patient.builder()
                    .name(name)
                    .email(email)
                    .providerId(providerId)
                    .providerType(providerType)
                    .build();

            patientRepository.save(patient);
        }
        // To Generate JWT
        String token = authUtil.generateAccessToken(patient);

        // Store JWT in Cookie
        Cookie cookie = new Cookie("jwt", token);

        cookie.setHttpOnly(true);
        cookie.setSecure(false); // true in production HTTPS
        cookie.setPath("/");
        cookie.setMaxAge(60 * 60);

        // Add cookie to response
        response.addCookie(cookie);

        LoginResponseDto loginResponseDto = new LoginResponseDto(token,patient.getId());
        return ResponseEntity.ok(loginResponseDto);
    }

}
