package org.vangelroc.product.ashari.windows.x64.configuration.properties;


import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "ashari.storage")
public record StorageProperties(
        String rootDirectory,
        String configurationDirectory,
        String dataDirectory,
        String cacheDirectory,
        String logDirectory,
        String temporaryDirectory
) {
}
