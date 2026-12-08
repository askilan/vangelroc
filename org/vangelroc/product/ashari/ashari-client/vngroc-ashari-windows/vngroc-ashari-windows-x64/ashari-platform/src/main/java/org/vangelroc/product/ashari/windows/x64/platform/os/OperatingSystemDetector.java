package org.vangelroc.product.ashari.windows.x64.platform.os;

import org.springframework.stereotype.Component;


@Component
public class OperatingSystemDetector {

    public OperatingSystem detect() {
        String osName = System.getProperty("os.name");
        String osArch = System.getProperty("os.arch");

        if (osName.contains("windows") && osArch.contains("amd64") || osArch.contains("arm64")) {
            return OperatingSystem.WINDOWSx64;
        }

        if (osName.contains("linux")) {
            return OperatingSystem.LINUX;
        }

        if (osName.contains("mac")) {
            return OperatingSystem.MACOS;
        }

        return OperatingSystem.UNKNOWN;
    }

}
