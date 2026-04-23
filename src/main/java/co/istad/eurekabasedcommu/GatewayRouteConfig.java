package co.istad.eurekabasedcommu;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
public class GatewayRouteConfig {

    @Bean
    public RouteLocator customerRoute(RouteLocatorBuilder builder){
        return builder.routes()
                .route("question-service", r -> r
                        .path("/questions/**")
                        .filters(f -> f.rewritePath(
                                "/questions/?(?<segment>.*)",
                                "/api/v1/questions/${segment}"
                        )
                        )
                        .uri("lb://question -service")            // destination
                )
                .build();

//                .route("express-service", r -> r
//                            .path("/express/**")
//                            .filters(f -> f.rewritePath("/express/(?<segment>.*)", "/users/${segment}"))
//                            .uri("lb://express-service")            // destination
//                    )


    }


}
