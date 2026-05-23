package services.impt;
import config.ConnectionDB;
import entities.Book;
import entities.Category;
import services.IBook;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Bookimpt implements IBook {
    private ConnectionDB db =new ConnectionDB();
    private ResultSet rs;
    private int ok;
    private Category mapCategory(ResultSet rs) throws Exception{
        int categoryId = rs.getInt("c_id");
        if(rs.wasNull()){
            return null;
        }

        return new Category(
                categoryId,
                rs.getObject("c_created_at", LocalDateTime.class),
                rs.getObject("c_updated_at", LocalDateTime.class),
                rs.getString("c_name"),
                rs.getBoolean("c_state")
        );
    }
    //creation de livre

    @Override
    public int create(Book book) {
        String sql = "insert into book (title, author, isbn, count_pages, publication_year, category_id, created_at, updated_at) values (?,?,?,?,?,?,?,?)";
        try {
            // Préparer la requête
            db.initPrepar(sql);

            // Passage des paramètres depuis l'objet Book
            db.getPstm().setString(1, book.getTitle());
            db.getPstm().setString(2, book.getAuthor());
            db.getPstm().setString(3, book.getIsbn());
            db.getPstm().setString(4, book.getCountPage());
            db.getPstm().setString(5, book.getPublication_years());

            // La catégorie peut être null : gérer ce cas
            if (book.getCategory() != null) {
                db.getPstm().setInt(6, book.getId());

            } else {
                db.getPstm().setObject(6, null);
            }

            // Dates de création / mise à jour
            db.getPstm().setObject(7, LocalDateTime.now());
            db.getPstm().setObject(8, null);

            ok = db.executeMaj();
            db.closeConnection();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return ok;
    }
    //mise a jour de livres

    @Override
    public int update(Book book) {
        String sql = "update book set title=?, author=?, isbn=?, count_pages=?, publication_year=?, category_id=?, updated_at=? where id=?";
        try {
            db.initPrepar(sql);

            db.getPstm().setString(1, book.getTitle());
            db.getPstm().setString(2, book.getAuthor());
            db.getPstm().setString(3, book.getIsbn());
            db.getPstm().setString(4, book.getCountPage());
            db.getPstm().setString(5, book.getPublication_years());

            if (book.getCategory() != null) {
                db.getPstm().setInt(6, book.getId());
            } else {
                db.getPstm().setObject(6, null);
            }

            // updated_at = now
            db.getPstm().setObject(7, LocalDateTime.now());
            db.getPstm().setInt(8, book.getId());

            ok = db.executeMaj();
            db.closeConnection();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return ok;
    }

    // supprimer un livre

    @Override
    public int delete(int id) {
        String sql = "delete from book where id=?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            ok = db.executeMaj();
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ok;
    }

    //recuperer toutes les inf de book

    @Override
    public List<Book> getAll() {
        // On récupère aussi les informations de catégorie via LEFT JOIN
        String sql = "select b.*, c.id as c_id, c.name as c_name, c.state as c_state, c.created_at as c_created_at, c.updated_at as c_updated_at " +
                "from book b left join category c on b.category_id = c.id order by b.title asc";

        List<Book> books = new ArrayList<Book>();

        try {
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs.next()) {
                // Construire l'objet Category si présent
                Category category = mapCategory(rs);

                // Construire l'objet Book avec le constructeur complet
                Book book = new Book(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getString("count_pages"),
                        rs.getString("publication_year"),
                        category
                );

                books.add(book);
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return books;
    }
    //

    @Override
    public Book get(int id) {
        String sql = "select b.*, c.id as c_id, c.name as c_name, c.state as c_state, c.created_at as c_created_at, c.updated_at as c_updated_at " +
                "from book b left join category c on b.category_id = c.id where b.id=?";

        Book book = null;
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            rs = db.executeSelect();
            if (rs.next()) {
                Category category = mapCategory(rs);

                book = new Book(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getString("count_pages"),
                        rs.getString("publication_year"),
                        category
                );
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return book;
    }

    //rechercher par autheurs

    @Override
    public List<Book> getAllByAuthor(String author) {
        String sql = "select b.*, c.id as c_id, c.name as c_name, c.state as c_state, c.created_at as c_created_at, c.updated_at as c_updated_at " +
                "from book b left join category c on b.category_id = c.id where b.author ilike ? order by b.title asc";

        List<Book> books = new ArrayList<Book>();
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, "%" + author + "%");
            rs = db.executeSelect();
            while (rs.next()) {
                Category category = mapCategory(rs);

                Book book = new Book(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getString("count_pages"),
                        rs.getString("publication_year"),
                        category
                );

                books.add(book);
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return books;
    }

    //recherche par categorie

    @Override
    public List<Book> getAllByCategory(String Category) {
        String sql = "select b.*, c.id as c_id, c.name as c_name, c.state as c_state, c.created_at as c_created_at, c.updated_at as c_updated_at " +
                "from book b left join category c on b.category_id = c.id where c.name ilike ? order by b.title asc";

        List<Book> books = new ArrayList<Book>();
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, "%" + Category + "%");
            rs = db.executeSelect();
            while (rs.next()) {
                Category category = mapCategory(rs);

                Book book = new Book(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getString("count_pages"),
                        rs.getString("publication_year"),
                        category
                );

                books.add(book);
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return books;
    }

    //recherche par annee de publication

    @Override
    public List<Book> getAllByPublicationYear(int year) {
        String sql = "select b.*, c.id as c_id, c.name as c_name, c.state as c_state, c.created_at as c_created_at, c.updated_at as c_updated_at " +
                "from book b left join category c on b.category_id = c.id where b.publication_year = ? order by b.title asc";

        List<Book> books = new ArrayList<Book>();
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, year);
            rs = db.executeSelect();
            while (rs.next()) {
                Category category = mapCategory(rs);

                Book book = new Book(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getString("count_pages"),
                        rs.getString("publication_year"),
                        category
                );

                books.add(book);
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return books;
    }

}
