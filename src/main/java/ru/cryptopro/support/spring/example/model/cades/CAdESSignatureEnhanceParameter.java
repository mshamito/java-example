package ru.cryptopro.support.spring.example.model.cades;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CAdESSignatureEnhanceParameter {
    @Builder.Default
    private boolean detached = false;
    @Builder.Default
    private boolean encodeToB64 = false;
    @Builder.Default
    private String tsp = "";
    @Builder.Default
    private String type = "t";
}
