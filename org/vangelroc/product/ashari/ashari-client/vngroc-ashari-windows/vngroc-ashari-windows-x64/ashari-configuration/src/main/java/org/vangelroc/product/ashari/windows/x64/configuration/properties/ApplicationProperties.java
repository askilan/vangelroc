package org.vangelroc.product.ashari.windows.x64.configuration.properties;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "ashari.application")
public record ApplicationProperties(

        @NotBlank
        String id,

        @NotBlank
        String name,

        @NotBlank
        String vendor,

        @NotBlank
        String product,

        @NotNull
        String firstLaunch

) {

}
