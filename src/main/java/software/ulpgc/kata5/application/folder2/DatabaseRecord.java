package software.ulpgc.kata5.application.folder2;

import software.ulpgc.kata5.architecture.io.Recorder;
import software.ulpgc.kata5.architecture.model.Movie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.stream.Stream;

public class DatabaseRecord implements Recorder {

    private final Connection connection;
    private final PreparedStatement preparedStatement;
    private int counter = 0;

    public DatabaseRecord(Connection connection, PreparedStatement preparedStatement) throws SQLException {
        this.connection = connection;
        createTableIfNotExists();
        this.preparedStatement = connection.prepareStatement("INSERT INTO movies (title, year, duration) VALUES (?, ?, ?)");
    }

    private void createTableIfNotExists() throws SQLException {
        connection.createStatement().execute("CREATE TABLE IF NOT EXISTS movies (title TEXT, year INTEGER, duration INTEGER)");
    }

    @Override
    public void record(Stream<Movie> movies) {
        try{
            movies.forEach(this::record);
            flushBatch();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void flushBatch() throws SQLException {
        preparedStatement.executeBatch();
        connection.commit();;
    }

    private void record(Movie movie) {
        try{
            insert(movie);
            flushbatchIfRequired();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void insert(Movie movie) throws SQLException {
        preparedStatement.setString(1, movie.name());
        preparedStatement.setInt(2, movie.year());
        preparedStatement.setInt(3, movie.duration());
        preparedStatement.addBatch();
    }

    private void flushbatchIfRequired() throws SQLException {
        if(++counter % 1000 == 0) {preparedStatement.executeBatch();
        }
    }
}
