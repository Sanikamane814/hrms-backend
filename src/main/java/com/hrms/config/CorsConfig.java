//////package com.hrms.config;
//////
//////import org.springframework.context.annotation.Bean;
//////import org.springframework.context.annotation.Configuration;
//////import org.springframework.web.servlet.config.annotation.CorsRegistry;
//////import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//////
//////@Configuration
//////public class CorsConfig {
//////
//////    @Bean
//////    public WebMvcConfigurer corsConfigurer() {
//////        return new WebMvcConfigurer() {
//////            @Override
//////            public void addCorsMappings(CorsRegistry registry) {
//////                registry.addMapping("/api/**")
//////                        .allowedOrigins("http://localhost:3000", "http://localhost:5173")
//////                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
//////                        .allowedHeaders("*")
//////                        .allowCredentials(true);
//////            }
//////        };
//////    }
//////}
////
////
////
//////package com.hrms.config;
//////
//////import org.springframework.context.annotation.Bean;
//////import org.springframework.context.annotation.Configuration;
//////import org.springframework.web.cors.CorsConfiguration;
//////import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
//////import org.springframework.web.filter.CorsFilter;
//////
//////@Configuration
//////public class CorsConfig {
//////
//////    @Bean
//////    public CorsFilter corsFilter() {
//////        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//////        CorsConfiguration config = new CorsConfiguration();
//////
//////        // Allow all origins, methods, and headers
//////        config.addAllowedOriginPattern("*");
//////        config.addAllowedMethod("*");
//////        config.addAllowedHeader("*");
//////        config.setAllowCredentials(true);
//////        config.addExposedHeader("Authorization");
//////
//////        source.registerCorsConfiguration("/**", config);
//////        return new CorsFilter(source);
//////    }
//////}
////
////package com.hrms.config;
////
////import org.springframework.context.annotation.Bean;
////import org.springframework.context.annotation.Configuration;
////import org.springframework.web.cors.CorsConfiguration;
////import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
////import org.springframework.web.filter.CorsFilter;
////import java.util.List;
////
////@Configuration
////public class CorsConfig {
////
////    @Bean
////    public CorsFilter corsFilter() {
////        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
////        CorsConfiguration config = new CorsConfiguration();
////
////        config.setAllowedOriginPatterns(List.of("*"));
////        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
////        config.setAllowedHeaders(List.of("*"));
////        config.setAllowCredentials(true);
////        config.setExposedHeaders(List.of("Authorization", "Content-Disposition"));
////        config.setMaxAge(3600L);
////
////        source.registerCorsConfiguration("/**", config);
////        return new CorsFilter(source);
////    }
////}
//
//
//
//
//package com.hrms.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
//import org.springframework.web.filter.CorsFilter;
//
//import java.util.Arrays;
//import java.util.List;
//
//@Configuration
//public class CorsConfig {
//
//    @Bean
//    public CorsFilter corsFilter() {
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        CorsConfiguration config = new CorsConfiguration();
//
//        // ✅ CRITICAL FIX - Use allowedOriginPatterns
//        config.setAllowedOriginPatterns(List.of("*"));
//        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
//        config.setAllowedHeaders(List.of("*"));
//        config.setAllowCredentials(true);
//        config.setExposedHeaders(List.of("Authorization", "Content-Disposition"));
//        config.setMaxAge(3600L);
//
//        source.registerCorsConfiguration("/**", config);
//        return new CorsFilter(source);
//    }
//}




package com.hrms.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOriginPatterns(List.of("*"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);
        config.setExposedHeaders(List.of("Authorization", "Content-Disposition"));
        config.setMaxAge(3600L);

        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}