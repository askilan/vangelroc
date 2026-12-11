package org.vangelroc.product.ashari.windows.arm64.boot;

import javafx.application.Application;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class WindowsFXApp extends Application {

    private ConfigurableApplicationContext context;

    @Override
    public void init() {
        context = SpringApplication.run(WindowsFXApp.class);
    }

    @Override
    public void start(Stage primaStage) {

    }

}
