package com.project.ecommerce.config;

import com.project.ecommerce.entity.Product;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
public class RestConfig implements RepositoryRestConfigurer {
    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
        HttpMethod[] unsupportedMethods = { HttpMethod.POST, HttpMethod.PUT, HttpMethod.DELETE };
        config.getExposureConfiguration()
                .forDomainType(Product.class)
                .withCollectionExposure(((metdata, httpMethods) -> httpMethods.disable(unsupportedMethods)))
                .withItemExposure(((metdata, httpMethods) -> httpMethods.disable(unsupportedMethods)));
    }
}
