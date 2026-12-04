package ru.cryptopro.support.spring.example.config.tls;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import javax.net.ssl.*;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

@Configuration
@Log4j2
@RequiredArgsConstructor
public class SSLContextConfig {
    private final TrustManager[] trustManagers;
    private final KeyManager[] keyManagers;

    @SneakyThrows
    private SSLContext getInstance(boolean mTLS) {
        SSLContext context;
        try {
            log.info("Trying to get an instance of GOST TLS Provider (sspiSSL.jar) with GostTLSv1.3 support");
            context = SSLContext.getInstance("GostTLSv1.3");
            log.info("sspiSSL provided an SSLContext with GostTLSv1.3 protocol");
        } catch (NoSuchAlgorithmException e) {
            log.warn("Failed to get an instance of GostTLSv1.3 provider");
            log.warn("Trying to get an instance of GOST TLS Provider (cpSSL.jar/sspiSSL.jar) with GostTLSv1.2 support");
            try {
                context = SSLContext.getInstance("GostTLSv1.2");
                log.info("cpSSL / sspiSSL provided an SSLContext with GostTLSv1.2 protocol");
            } catch (NoSuchAlgorithmException ex) {
                log.error("GOST TLS Provider was not found. Add and use cpSSL.jar / sspiSSL.jar");
                throw new NoSuchAlgorithmException(ex);
            }
        }
        context.init(mTLS ? keyManagers : null, trustManagers, null);
        return context;
    }

    @PostConstruct
    @SneakyThrows
    public void init() {
        SSLContext context = getInstance(false);
        try (
                SSLSocket socket = (SSLSocket) context
                        .getSocketFactory()
                        .createSocket()
        ) {
            log.info("TLS: Provider = {}", context.getProvider());
            log.info("TLS: supported protocols = {}", Arrays.toString(socket.getSupportedProtocols()));
            log.info("TLS: enabled protocols = {}", Arrays.toString(socket.getEnabledProtocols()));
            log.info("TLS: supported cipher suites = {}", Arrays.toString(socket.getSupportedCipherSuites()));
        }
    }

    @Bean
    public SSLContext oneWaySslContext() {
        return getInstance(false);
    }

    @Bean
    public SSLContext mutualSSLContext() {
        return getInstance(true);
    }
}
