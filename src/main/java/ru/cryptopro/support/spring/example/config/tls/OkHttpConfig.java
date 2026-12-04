package ru.cryptopro.support.spring.example.config.tls;

import lombok.RequiredArgsConstructor;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

@Configuration
@RequiredArgsConstructor
public class OkHttpConfig {

    private final TlsConfig tlsConfig;

    private ConnectionSpec connectionSpec() {
        return new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS)
                .tlsVersions(tlsConfig.getProtocols())
                .cipherSuites(tlsConfig.getCiphersSuites())
                .build();
    }

    private OkHttpClient buildClient(SSLContext sslContext, X509TrustManager x509TrustManager) {
        SSLSocketFactory socketFactory = sslContext.getSocketFactory();

        return new OkHttpClient.Builder()
                .sslSocketFactory(
                        socketFactory,
                        x509TrustManager
                )
                .connectionSpecs(Collections.singletonList(connectionSpec()))
                .connectionPool(new ConnectionPool(50, 5, TimeUnit.MINUTES))
                .connectTimeout(10, TimeUnit.SECONDS)
                .writeTimeout(15, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .retryOnConnectionFailure(true)
                .build();
    }

    @Bean
    public OkHttpClient tlsOkHttpClient(SSLContext oneWaySslContext, X509TrustManager x509TrustManager) {
        return buildClient(oneWaySslContext, x509TrustManager);
    }

    @Bean
    public OkHttpClient mutualTlsOkHttpClient(SSLContext mutualSSLContext, X509TrustManager x509TrustManager) {
        return buildClient(mutualSSLContext, x509TrustManager);
    }
}