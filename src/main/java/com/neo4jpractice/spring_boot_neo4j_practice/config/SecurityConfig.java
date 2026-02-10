package com.neo4jpractice.spring_boot_neo4j_practice.config;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.neo4jpractice.spring_boot_neo4j_practice.services.NeoUserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	private final NeoUserDetailsService neoUserDetailsService;
	
	public SecurityConfig(NeoUserDetailsService neoUserDetailsService)
	{
		this.neoUserDetailsService=neoUserDetailsService;
	}
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception
	{
		return httpSecurity
				.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.csrf(csrf->csrf.disable())
				.cors(Customizer.withDefaults())
				.authorizeHttpRequests(auth->auth
						.requestMatchers("/api/v1/auth/me","/api/v1/enrollments/**").authenticated()
						.anyRequest().permitAll())
				.userDetailsService(neoUserDetailsService)
				.httpBasic(Customizer.withDefaults())
				.build();
	}
	
	@Bean
	CorsConfigurationSource corsConfigurationSource()
	{
		CorsConfiguration corsConfiguration=new CorsConfiguration();
		corsConfiguration.setAllowedOrigins(Arrays.asList("http://localhost:3000","http://127.0.0.1:3000"));
		corsConfiguration.setAllowedMethods(Arrays.asList("GET","POST","PATCH","PUT","DELETE","OPTIONS","HEAD"));
		corsConfiguration.setAllowCredentials(true);
		corsConfiguration.setAllowedHeaders(Arrays.asList("Authorization","Request-Type","Content-Type"));
		corsConfiguration.setExposedHeaders(Arrays.asList("X-Get-Header"));
		corsConfiguration.setMaxAge(3600L);
		
		UrlBasedCorsConfigurationSource urlBasedConfigurationSource = new UrlBasedCorsConfigurationSource();
		urlBasedConfigurationSource.registerCorsConfiguration("/**", corsConfiguration);
		
		return urlBasedConfigurationSource;
	}
	
	@Bean
	PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
}

