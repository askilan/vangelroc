package org.vangelroc.product.ashari.windows.x32.boot.win;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.vangelroc.product.ashari.windows.x32.boot.ignite.AshariWin32Bootstrap;



@Component
public class DesktopShutdownManager {

    private static final Logger log = LoggerFactory.getLogger(DesktopShutdownManager.class);

    public void shutdown() {
        log.info("Ashari Desktop shutdown initiated.");
        AshariWin32Bootstrap.close();
        log.info("Ashari Desktop shutdown completed.");
    }
}
