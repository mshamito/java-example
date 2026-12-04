package ru.cryptopro.support.spring.example.config.tls;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.util.Arrays;

@Configuration
public class X509TrustManagerConfig {
    @Bean
    public X509TrustManager x509TrustManager(TrustManager[] trustManagers) {
        return Arrays.stream(trustManagers)
                .map(X509TrustManager.class::cast)
                .findFirst()
                .orElseThrow();
    }
}