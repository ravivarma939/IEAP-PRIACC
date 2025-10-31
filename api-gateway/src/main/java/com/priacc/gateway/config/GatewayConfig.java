
package com.priacc.gateway.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@Configuration
public class GatewayConfig {
    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder){
        return builder.routes()
                .route("employee", r -> r.path("/employees/**").uri("http://employee-service:8081"))
                .route("finance", r -> r.path("/finance/**").uri("http://finance-service:8082"))
                .route("sales", r -> r.path("/orders/**").uri("http://sales-service:8083"))
                .build();
    }
}
