package io.github.hello09x.fakeplayer.core.repository.model;

import io.github.hello09x.devtools.database.jdbc.RowMapper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.sql.ResultSet;
import java.sql.SQLException;

public record FakeplayerSpawnState(
        @NotNull String name,
        @NotNull String creator,
        @NotNull String world,
        double x,
        double y,
        double z,
        float yaw,
        float pitch
) {

    public static class FakeplayerSpawnStateRowMapper implements RowMapper<FakeplayerSpawnState> {

        public static final FakeplayerSpawnStateRowMapper instance = new FakeplayerSpawnStateRowMapper();

        @Override
        public @Nullable FakeplayerSpawnState mapRow(@NotNull ResultSet rs, int rowNum) throws SQLException {
            return new FakeplayerSpawnState(
                    rs.getString("name"),
                    rs.getString("creator"),
                    rs.getString("world"),
                    rs.getDouble("x"),
                    rs.getDouble("y"),
                    rs.getDouble("z"),
                    rs.getFloat("yaw"),
                    rs.getFloat("pitch")
            );
        }
    }
}
