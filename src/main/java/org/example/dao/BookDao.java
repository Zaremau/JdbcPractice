package org.example.dao;

import org.example.dto.BookFilter;
import org.example.entity.Author;
import org.example.entity.Book;
import org.example.exception.DaoException;
import org.example.utils.ConnectionManager;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class BookDao implements Dao<Long, Book>{
    public static final BookDao INSTANCE = new BookDao();
    private static final AuthorDao authorDao = AuthorDao.getInstance();

    private final static String SAVE_SQL = """
              INSERT INTO book(book_name, date, pages, author_id)
              VALUES(?, ?, ?)
            """;

    private final static String DELETE_SQL = """
            DELETE FROM book
            WHERE book_id = ?
            """;

    private final static String FIND_ALL_SQL = """
            SELECT b.book_id, b.book_name, b.date, b.pages, b.author_id,
            a.author_id, a.name, a.surname
            FROM book b
            JOIN author a on a.author_id = b.author_id
            """;

    private final static String FIND_BY_ID_SQL = """
            SELECT book_id, book_name, date, pages, author_id
            FROM book
            WHERE id = ?
            """;

    private final static String UPDATE_SQL = """
            UPDATE book
            SET book_id = ?,
                book_name = ?,
                date = ?,
                pages = ?,
                author_id = ?
            WHERE book_id = ?
            """;

    public Book save(Book book){
        try(var connection = ConnectionManager.get();
            var statement = connection.prepareStatement(SAVE_SQL, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, book.getBook_name());
            statement.setDate(2, book.getDate());
            statement.setInt(3, book.getPages());
            statement.setLong(4, book.getAuthor().getAuthor_id());

            statement.executeUpdate();
            var keys = statement.getGeneratedKeys();

            if(keys.next()){
                book.setBook_id(keys.getLong("book_id"));
            }

            return book;
        } catch (SQLException e) {
            throw new DaoException(e);
        }
    }

    public boolean delete(Long book_id){
        try(var connection = ConnectionManager.get();
            var statement = connection.prepareStatement(DELETE_SQL)) {
            statement.setLong(1, book_id);
            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Book> findAll(){
        try(var connection = ConnectionManager.get();
            var statement = connection.prepareStatement(FIND_ALL_SQL)) {
            List<Book> books = new ArrayList<>();
             var result = statement.executeQuery();
             while (result.next()){
                 Book book = buildBook(result);
                 books.add(book);
             }
            return books;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Book> findAll(BookFilter filter){
        List<Object> parameters = new ArrayList<>();
        List<String> whereSQL = new ArrayList<>();

        if(filter.bookName() != null) {
            parameters.add(filter.bookName());
            whereSQL.add("book_name = ?");
        }

        parameters.add(filter.limit());
        parameters.add(filter.offset());
       var where = whereSQL.stream().collect(Collectors.joining(
                " AND ",
                parameters.size() > 2 ? " WHERE " : " ",
                " LIMIT ? OFFSET ? "
        ));
        if(filter.authorId() != null) {
            parameters.add(filter.authorId());
            whereSQL.add("author_id = ?");
        }

        String sql = FIND_ALL_SQL + where;
        try(var connection = ConnectionManager.get();
            var statement = connection.prepareStatement(sql)) {
            List<Book> books = new ArrayList<>();
            for (int i = 0; i < parameters.size(); i++){
                statement.setObject(i+1, parameters.get(i));
            }
            var result = statement.executeQuery();
            while (result.next()){
                Book book = buildBook(result);
                books.add(book);
            }
            return books;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<Book> findById(Long book_id){
        try(var connection = ConnectionManager.get();
            var statement = connection.prepareStatement(FIND_BY_ID_SQL)) {
            statement.setLong(1, book_id);
            var result = statement.executeQuery();

            Book book = null;

            if(result.next()){
               book = buildBook(result);
            }
            return Optional.ofNullable(book);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean update(Book book){
        try(var connection = ConnectionManager.get();
            var statement = connection.prepareStatement(UPDATE_SQL)) {
            statement.setDate(1, book.getDate());
            statement.setString(2, book.getBook_name());
            statement.setInt(3, book.getPages());
            statement.setLong(4, book.getAuthor().getAuthor_id());

            statement.setLong(5, book.getBook_id());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    private static Book buildBook(ResultSet result) throws SQLException {
//        var author = new Author(result.getLong("author_id"),
//                result.getString("name"),
//                result.getString("surname"));

        return new Book(result.getLong("book_id"),
                result.getString("book_name"),
                result.getDate("date"),
                result.getInt("pages"),
                authorDao.findById(
                        result.getLong("author_id"),
                        result.getStatement().getConnection()

                ).orElse(null)
        );
    }


    public static BookDao getInstance(){
        return INSTANCE;
    }

    private BookDao() {
    }
}
