package org.vangelroc.product.ashari.windows.x64.platform.windows;


import org.springframework.stereotype.Component;
import org.vangelroc.product.ashari.windows.x64.platform.spi.ApplicationDirectories;

import java.nio.file.Path;

@Component
public class WindowDirectoryResolver implements ApplicationDirectories {

    private static final String VENDOR = "Vangelroc";

    private static final String PRODUCT = "Fortroc";

    public String requiredEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Required Windows environment variable is unavailable");
        }
        return value;
    }

    @Override
    public Path installationDirectory() {
        return Path.of(System.getProperty("user.dir"));
    }



    @Override
    public Path configurationDirectory() {
        return Path.of(
                requiredEnvironmentVariable("LOCALAPPDATA"),
                VENDOR,
                PRODUCT,
                "config"
        );
    }



    @Override
    public Path logDirectory() {
        return Path.of(
                requiredEnvironmentVariable("LOCALAPPDATA"),
                VENDOR,
                PRODUCT,
                "config"
        );
    }



    @Override
    public Path cacheDirectory() {
        return Path.of(
                requiredEnvironmentVariable("LOCALAPPDATA"),
                VENDOR,
                PRODUCT,
                "cache"
        );
    }



    @Override
    public Path dataDirectory() {
        return Path.of(
                requiredEnvironmentVariable("LOCALAPPDATA"),
                VENDOR,
                PRODUCT,
                "data"
        );
    }



    @Override
    public Path userPreferencesDirectory() {
        return Path.of(
                requiredEnvironmentVariable("LOCALAPPDATA"),
                VENDOR,
                PRODUCT,
                "preferences"
        );
    }



    @Override
    public Path temporaryDirectory() {
        return Path.of(
                requiredEnvironmentVariable("LOCALAPPDATA"),
                VENDOR,
                PRODUCT,
                "temporary"
        );
    }
}
