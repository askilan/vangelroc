package org.vangelroc.product.ashari.windows.x64.configuration.properties;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;


@Configuration(proxyBeanMethods = true)
@EnableConfigurationProperties({
        ApplicationProperties.class,
        RuntimeProperties.class,
        NetworkProperties.class,
        StorageProperties.class
})
public class ConfigurationRegistration {



}
