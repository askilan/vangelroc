package org.vangelroc.product.ashari.windows.x32.boot;

import javafx.application.Application;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.vangelroc.product.ashari.windows.x32.boot.ignite.AshariWin32Application;
import org.vangelroc.product.ashari.windows.x32.boot.ignite.AshariWin32Bootstrap;

public class AshariWin32Launcher {

    private AshariWin32Launcher() {

    }


    public static void main(String[] args) {
        try {
            ConfigurableApplicationContext context =
                    new SpringApplicationBuilder(AshariWin32Application.class)
                            .headless(false)
                            .web(WebApplicationType.NONE)
                            .run(args);

            AshariWin32Bootstrap.initialize(context);

            Application.launch(AshariWin32Application.class, args);

        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

}
