package com.example.clickhouse;

import io.r2dbc.spi.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.r2dbc.core.binding.BindMarkersFactory;

@Configuration(proxyBeanMethods = false)
public class ClickHouseR2dbcConfiguration {

    @Bean
    public DatabaseClient databaseClient(
            final ConnectionFactory connectionFactory) {

        return DatabaseClient.builder()
                .connectionFactory(connectionFactory)
                .bindMarkers(BindMarkersFactory.named(":", "p", 32))
                .build();
    }
}