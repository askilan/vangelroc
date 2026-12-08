package org.vangelroc.product.ashari.windows.x32.boot.ignite;


import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication(
        scanBasePackages = "org.vangelroc.product.ashari.windows.x32"
)
@ConfigurationPropertiesScan(
        basePackages = "org.vangelroc.product.ashari.windows.x32"
)
public class AshariWin32Application {
}
