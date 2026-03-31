package com.microservices1.config;

import com.microservices1.filter.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class AppSecurityConfig {

    @Autowired
    private JwtFilter filter;

    /*
      "/api/v1/auth/register",
            "/api/v1/auth/login",
            "/api/v1/auth/loggedinuser",
            "/api/v1/auth/welcome2"
     */

    String[] publicEndpoints = {
            "/actuator/**",
            "/eureka/**",
            "/api/v1/ms1/m1",
    };

    @Bean
    public PasswordEncoder getEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityConfig(HttpSecurity http) throws Exception {

        /*
        http.csrf(csrf -> csrf.disable()).authorizeRequests(req -> {
                    req.requestMatchers(publicEndpoints)
                            .permitAll()
                            .requestMatchers("/message").hasRole("ADMIN")  // Ensure no "ROLE_" prefix is used here
                            .anyRequest()
                            .authenticated();
                })
                .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);
        */

        http.authorizeRequests(req -> {
                    req.requestMatchers(publicEndpoints)
                            .permitAll()
                            .requestMatchers("/api/v1/ms1/message").hasRole("ADMIN")  // Ensure no "ROLE_" prefix is used here
                            .anyRequest()
                            .authenticated();
                })
                .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);

        //http.build();
        //http.csrf().disable().build();
        return http.csrf(httpSecurityCsrfConfigurer -> httpSecurityCsrfConfigurer.disable()).build();
    }
}
