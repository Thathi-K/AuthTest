package com.example.authentication.config;

import com.example.authentication.repositories.UserRepository;
import com.example.authentication.security.AuthUserDetailsService;
import com.example.authentication.security.JwtAuthenticationFilter;
import com.example.authentication.service.AuthenticationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
    public class SecurityConfig {

        @Bean
        public JwtAuthenticationFilter jwtAuthenticationFilter(AuthenticationService authenticationService){
            return new JwtAuthenticationFilter(authenticationService);
        }

        @Bean
        public UserDetailsService userDetailsService(UserRepository userRepository){
            return new AuthUserDetailsService(userRepository);
        }

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http,
                                               JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {
            http
                    .csrf(csrf -> csrf.disable()) // disable CSRF for Postman
                    .sessionManagement(session ->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                    .authorizeHttpRequests(auth -> auth
                            .requestMatchers(HttpMethod.POST,"/auth/**").permitAll()
                            .requestMatchers("/users/**").permitAll() // allow create user without auth
                            .anyRequest().authenticated() // protect everything else
                    ).addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

            return http.build();
        }

        @Bean
        public PasswordEncoder passwordEncoder(){
            return PasswordEncoderFactories.createDelegatingPasswordEncoder();

        }

        @Bean
        public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception{
            return config.getAuthenticationManager();
        }

    }
