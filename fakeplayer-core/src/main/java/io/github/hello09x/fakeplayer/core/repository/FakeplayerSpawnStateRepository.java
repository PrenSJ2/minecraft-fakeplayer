package io.github.hello09x.fakeplayer.core.repository;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import io.github.hello09x.devtools.database.jdbc.JdbcTemplate;
import io.github.hello09x.fakeplayer.core.repository.model.FakeplayerSpawnState;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@Singleton
public class FakeplayerSpawnStateRepository {

    private final JdbcTemplate jdbc;

    @Inject
    public FakeplayerSpawnStateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.initTables();
    }

    public void saveAll(@NotNull List<FakeplayerSpawnState> states) {
        this.clear();
        var sql = "INSERT INTO fakeplayer_spawn_state (name, creator, world, x, y, z, yaw, pitch) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        for (var state : states) {
            jdbc.update(sql,
                    state.name(),
                    state.creator(),
                    state.world(),
                    state.x(),
                    state.y(),
                    state.z(),
                    state.yaw(),
                    state.pitch()
            );
        }
    }

    public @NotNull List<FakeplayerSpawnState> loadAll() {
        var sql = "SELECT * FROM fakeplayer_spawn_state";
        return jdbc.query(sql, FakeplayerSpawnState.FakeplayerSpawnStateRowMapper.instance);
    }

    public void clear() {
        jdbc.execute("DELETE FROM fakeplayer_spawn_state");
    }

    private void initTables() {
        jdbc.execute("""
                create table if not exists fakeplayer_spawn_state
                (
                    id      integer     not null primary key autoincrement,
                    name    text(32)    not null,
                    creator text(32)    not null,
                    world   text(64)    not null,
                    x       real        not null,
                    y       real        not null,
                    z       real        not null,
                    yaw     real        not null,
                    pitch   real        not null
                );
                """);
    }
}
