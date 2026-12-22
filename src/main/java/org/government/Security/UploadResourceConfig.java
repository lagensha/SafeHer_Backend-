package org.government.Security;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;

@Configuration
public class UploadResourceConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry registry) {
     String location = Path.of("uploads").toAbsolutePath().toUri().toString();
     registry.addResourceHandler("/uploads/**")
             .addResourceLocations(location.endsWith("/") ? location : location + "/");
    }
}
