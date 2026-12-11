package org.vangelroc.product.ashari.windows.x64.platform.spi;

import java.nio.file.Path;

public interface ApplicationDirectories {

    Path installationDirectory();

    Path configurationDirectory();

    Path logDirectory();

    Path cacheDirectory();

    Path dataDirectory();

    Path temporaryDirectory();

    Path userPreferencesDirectory();

}
