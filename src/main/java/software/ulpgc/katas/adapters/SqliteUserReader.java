package software.ulpgc.katas.adapters;

import software.ulpgc.katas.domain.model.Gender;
import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.ports.UserReader;

import java.nio.file.Path;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqliteUserReader implements UserReader {

    private final Path database;

    public SqliteUserReader(Path database) {
        this.database = database;
    }

    @Override
    public List<User> read() {
        List<User> users = new ArrayList<>();

        String url = "jdbc:sqlite:" + database.toUri() + "?mode=ro";
        String sql = "SELECT name, gender, age FROM users ORDER BY id";

        try (Connection connection = DriverManager.getConnection(url);
             Statement statement = connection.createStatement();
             ResultSet rows = statement.executeQuery(sql)) {

            while (rows.next()) {
                users.add(new User(
                        rows.getString("name"),
                        Gender.valueOf(rows.getString("gender")),
                        rows.getInt("age")
                ));
            }

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Error al leer la base de datos: " + e.getMessage(), e);
        }

        return users;
    }
}