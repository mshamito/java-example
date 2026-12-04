package ru.cryptopro.support.spring.example.config.tls;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

@Configuration
public class X509TrustManagerConfig {
    @Bean
    public X509TrustManager x509TrustManager(TrustManager[] trustManagers) {
        return (X509TrustManager) trustManagers[0];
    }
}