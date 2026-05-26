package com.example.SecurityExample;

// Importing required Spring Security classes

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;

import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


// Marks this class as a configuration class
@Configuration

// Enables Spring Security for the application
@EnableWebSecurity
public class SecurityConfig {

    // Injecting custom UserDetailsService
    // Used to load user details from database
    @Autowired
    private UserDetailsService userDetailsService;

    // Injecting custom JWT filter
    @Autowired
    JwtFilter jwtFilter;


    // Creates SecurityFilterChain Bean
    // This method configures Spring Security
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http

                // Disable CSRF protection
                // Usually disabled in REST APIs
                .csrf(customizer -> customizer.disable())

                // Configure authorization rules
                .authorizeHttpRequests(request -> request

                        // Allow these endpoints without authentication
                        .requestMatchers("/register", "/login").permitAll()

                        // Any other request requires authentication
                        .anyRequest().authenticated()
                )

                // Enables HTTP Basic Authentication
                // Example:
                // Authorization : Basic base64(username:password)
                // Currently commented
//                .httpBasic(Customizer.withDefaults())

                // Enables default login form
                // Currently commented
//                .formLogin(Customizer.withDefaults())

                // Configure session management
                .sessionManagement(session ->

                        // Stateless means:
                        // Spring Security will NOT create session
                        // JWT handles authentication instead
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // Add JWT filter before UsernamePasswordAuthenticationFilter
                // JWT filter executes first
                .addFilterBefore(jwtFilter,
                        UsernamePasswordAuthenticationFilter.class)

                // Build and return SecurityFilterChain object
                .build();

    }


    // In-memory authentication example
    // Currently commented
    // Used for testing without database

//    @Bean
//    public UserDetailsService userDetailService(){
//
//        // Create in-memory user
//        UserDetails user1 = User.withDefaultPasswordEncoder()
//                .username("peter")
//                .password("p@123")
//                .roles("user")
//                .build();
//
//        // Return user manager
//        return new InMemoryUserDetailsManager(user1);
//
//    }


    // AuthenticationProvider Bean
    // Responsible for authenticating users
    @Bean
    public AuthenticationProvider authenticationProvider() {

        // DaoAuthenticationProvider uses UserDetailsService
        // to fetch user details from DB
        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        // NoOpPasswordEncoder compares plain text passwords
        // Not secure
        // Currently commented
//        provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());

        // BCryptPasswordEncoder hashes passwords securely
        // Strength = 12
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));

        // Another way to set UserDetailsService
        // Currently commented
//        provider.setUserDetailsService(userDetailsService);

        // Return configured provider
        return provider;
    }


    // AuthenticationManager Bean
    // Used during login authentication
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {

        // Return AuthenticationManager from configuration
        return config.getAuthenticationManager();
    }

}




























//package com.example.SecurityExample;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.AuthenticationProvider;
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.NoOpPasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//    @Autowired
//    private UserDetailsService userDetailsService;
//    @Autowired
//    JwtFilter jwtFilter;
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http ){
//
//        return http.csrf(customizer->customizer.disable())
//                .authorizeHttpRequests(request->request.
//                        requestMatchers("/register","/login").permitAll().anyRequest().authenticated())
////                .httpBasic(Customizer.withDefaults())
////                .formLogin(Customizer.withDefaults())
//                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
//                .build();
//
//    }
////    @Bean
////    public UserDetailsService userDetailService(){
////        UserDetails user1 = User.withDefaultPasswordEncoder()
////                .username("peter")
////                .password("p@123")
////                .roles("user")
////                .build();
////
////
////        return new InMemoryUserDetailsManager(user1);
////
////    }
//
//    @Bean
//
//    public AuthenticationProvider authenticationProvider(){
//        DaoAuthenticationProvider provider =new DaoAuthenticationProvider( userDetailsService);
////        provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
//        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
////        provider.setUserDetailsService(userDetailsService);
//        return provider;
//    }
//    @Bean
//    public AuthenticationManager authenticationManager (AuthenticationConfiguration config){
//        return config.getAuthenticationManager();
//    }
//
//}

