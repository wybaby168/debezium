/*
 * Copyright Debezium Authors.
 *
 * Licensed under the Apache Software License version 2.0, available at http://www.apache.org/licenses/LICENSE-2.0
 */
package io.debezium.connector.postgresql.connection;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import io.debezium.config.Configuration;
import io.debezium.jdbc.JdbcConfiguration;

public class PostgresConnectionSettingsTest {

    @Test
    public void shouldDefaultClientEncodingToUtf8() {
        JdbcConfiguration configuration = JdbcConfiguration.adapt(Configuration.create().build());

        JdbcConfiguration updated = PostgresConnection.addDefaultSettings(configuration, PostgresConnection.CONNECTION_GENERAL);

        assertEquals("UTF8", updated.getString("clientEncoding"));
    }

    @Test
    public void shouldPreserveExplicitClientEncoding() {
        JdbcConfiguration configuration = JdbcConfiguration.adapt(Configuration.create()
                .with("clientEncoding", "LATIN2")
                .build());

        JdbcConfiguration updated = PostgresConnection.addDefaultSettings(configuration, PostgresConnection.CONNECTION_GENERAL);

        assertEquals("LATIN2", updated.getString("clientEncoding"));
    }
}
