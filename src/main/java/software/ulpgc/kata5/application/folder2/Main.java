package software.ulpgc.kata5.application.folder2;

import software.ulpgc.kata5.application.folder1.RemoteStore;
import software.ulpgc.kata5.architecture.io.Store;
import software.ulpgc.kata5.architecture.model.Movie;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.stream.Stream;

public class Main {

    private static String database = "movies.db";

    public static void main(String[] args) throws SQLException {
        Connection connection = DriverManager.getConnection("jdbc:sqlite:" + database);
        connection.setAutoCommit(false);
        DesktopBuilder.with(moviesIn(connection))
                .display()
                .setVisible(true);
    }

    private static Store moviesIn(Connection connection) throws SQLException {
        if (isDatabaseEmpty()) insertMoviesInto(connection);
        return new DatabaseStore(connection);
    }

    private static void insertMoviesInto(Connection connection) throws SQLException {
        Stream<Movie> movies = new RemoteStore(MovieDeserializer::fromTsv).movies();
        new DatabaseRecord(connection).record(movies);
    }

    private static boolean isDatabaseEmpty() {
        return new File(database).length() == 0;
    }
}
