package org.vangelroc.product.ashari.windows.x64.configuration.properties;


import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "ashari.network")
public record NetworkProperties(
        Duration connectionTimeout,
        Duration readTimeout,
        Duration writeTimeout,
        Duration maximumConnections,
        Duration maximumRetries
) {
}
