package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf().disable()
                .authorizeHttpRequests()
                .requestMatchers("/api/auth/**").permitAll()  // signup & login allowed
                .requestMatchers(HttpMethod.POST, "/api/artists/create").permitAll() // Add this line
                .requestMatchers(HttpMethod.GET, "/api/artists/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/albums/create").permitAll() // Add this
                .requestMatchers(HttpMethod.GET, "/api/albums/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/playlists/create").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/playlists/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/playlists/*/tracks/*").permitAll()
                .requestMatchers(HttpMethod.DELETE, "/api/playlists/*/tracks/*").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/tracks/upload").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/tracks/**").permitAll()
                .requestMatchers("/api/follows/follow").permitAll()
                .requestMatchers("/api/follows/unfollow").permitAll()
                .requestMatchers("/api/follows/artist/*/followers").permitAll()
                .requestMatchers("/api/follows/user/*/following").permitAll()
                .requestMatchers("/api/follows/artist/*/count").permitAll()
                .requestMatchers("/api/follows/check").permitAll()
                .requestMatchers("/api/follows").permitAll()
                
                .anyRequest().authenticated()
                .and()
                .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS) // ✅ stateless
                .and()
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
