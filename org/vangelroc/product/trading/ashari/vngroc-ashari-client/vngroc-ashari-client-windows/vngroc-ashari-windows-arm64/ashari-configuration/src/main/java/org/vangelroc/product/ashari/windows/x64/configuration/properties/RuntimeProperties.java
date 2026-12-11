package org.vangelroc.product.ashari.windows.x64.configuration.properties;


import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "ashari.runtime")
public record RuntimeProperties(
        Integer minimumJavaVersion,
        String architecture,
        Boolean verifyArchitecture,
        Boolean allowUnsupportedRuntime
) {
}
