package org.vangelroc.product.ashari.windows.x32.boot.ignite;


import org.springframework.context.ConfigurableApplicationContext;

public final class AshariWin32Bootstrap {

    private static ConfigurableApplicationContext context;

    private AshariWin32Bootstrap() {}


    public static synchronized void initialize(
            ConfigurableApplicationContext appContext
    ) {
        if (context != null) {
            throw new IllegalArgumentException("Ashari-win32 application context already initialize");
        }

        context = appContext;
    }

    public static ConfigurableApplicationContext getContext() {
        if (context == null || context.isActive()) {
            throw new IllegalArgumentException("Spring application context is unavailable");
        }

        return context;
    }

    public static synchronized void close() {
        if (context != null && context.isActive()) {
            context.close();
        }
        context = null;
    }

}
