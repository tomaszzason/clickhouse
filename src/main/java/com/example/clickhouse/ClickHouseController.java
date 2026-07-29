package com.example.clickhouse;

import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public final class ClickHouseController {
    private static final String QUERY = "SELECT sleep(0.1), 1 AS value FROM system.one";
    private final DatabaseClient databaseClient;

    public ClickHouseController(final DatabaseClient databaseClient) {
        this.databaseClient = databaseClient;
    }

    @GetMapping("/clickhouse/test")
    public Mono<Integer> executeQuery() {
        return databaseClient.sql(QUERY)
                .map((row, metadata) -> row.get("value", Integer.class))
                .one();
    }
}