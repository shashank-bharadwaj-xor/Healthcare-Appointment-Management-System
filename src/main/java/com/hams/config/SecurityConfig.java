package com.hams.config;
 
import com.hams.jwt.JwtRequestFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
 
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
 
    private final JwtRequestFilter jwtRequestFilter;
    private final UserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;
 
    public SecurityConfig(
            JwtRequestFilter jwtRequestFilter,
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder
    ) {
        this.jwtRequestFilter = jwtRequestFilter;
        this.userDetailsService = userDetailsService;
        this.passwordEncoder = passwordEncoder;
    }
 
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
 
        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> {})
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authorizeHttpRequests(auth -> auth
 
                // 🔓 PUBLIC APIs
                .requestMatchers(new AntPathRequestMatcher("/api/patient/register", "POST")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/api/doctor/register", "POST")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/api/receptionist/register", "POST")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/api/user/login", "POST")).permitAll()
 
                // 🧑‍⚕️ PATIENT APIs
                .requestMatchers(new AntPathRequestMatcher("/api/patient/**"))
                    .hasRole("PATIENT")
 
                // 👨‍⚕️ DOCTOR APIs
                .requestMatchers(new AntPathRequestMatcher("/api/doctor/**"))
                    .hasRole("DOCTOR")
 
                // 🧑‍💼 RECEPTIONIST APIs
                .requestMatchers(new AntPathRequestMatcher("/api/receptionist/**"))
                    .hasRole("RECEPTIONIST")
 
                // 🔐 EVERYTHING ELSE
                .anyRequest().authenticated()
            );
 
        // JWT filter
        http.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);
 
        return http.build();
    }
 
    @Bean
    public AuthenticationManager authenticationManager() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(provider);
    }
}