package com.example.API_Gateway.routes;


import org.springframework.cloud.gateway.server.mvc.filter.CircuitBreakerFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.function.*;

import java.net.URI;

@Configuration
public class Routes {


   @Bean
    public RouterFunction<ServerResponse> teluskoService1()
    {

        return GatewayRouterFunctions.route("MICROSERVICEAPP1")
                .route(RequestPredicates.path("/course-info"),
                        HandlerFunctions.http("http://localhost:8481"))
                .filter(CircuitBreakerFilterFunctions
                        .circuitBreaker("MICROSERVICEAPP1CircuitBreaker",
                                URI.create("forward:/fallbackRoute")))
                .build();

    }


    @Bean
    public RouterFunction<ServerResponse> fallbackRoute()
    {

        return GatewayRouterFunctions.route("fallbackRoute")
                .GET("/fallbackRoute",request->ServerResponse.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body("Service Currently Unavailabe try after some time "))
                .build();

    }



    @Bean
    public RouterFunction<ServerResponse> teluskoService2()
    {

        return GatewayRouterFunctions.route("MICROSERVICEAPP2")
                .route(RequestPredicates.path("/course-details"),
                        HandlerFunctions.http("http://localhost:8485")).build();

    }

}
