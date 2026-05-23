package services.impt;
import config.ConnectionDB;
import entities.Category;
import services.ICategory;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
public class Categoryimpt implements ICategory {
    private ConnectionDB db = new ConnectionDB();
    private ResultSet rs;
    private int ok;

    @Override
    public int create(Category category) {
        String sql = "insert into category(name,state,created_at,updated_at) values (?,?,?,?)";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, category.getName());
            db.getPstm().setBoolean(2, true);
            db.getPstm().setObject(3, LocalDateTime.now());
            db.getPstm().setObject(4, null);
            ok = db.executeMaj();
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ok;
    }

    @Override
    public int update(Category category) {
        String sql = "update category set name=?,state=?, updated_at=? where id=?";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, category.getName());
            db.getPstm().setBoolean(2, category.isState());
            db.getPstm().setObject(3, LocalDateTime.now());
            db.getPstm().setObject(4, category.getId());
            ok = db.executeMaj();
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();//pour voir la trace d'erreur
        }
        return ok;
    }

    @Override
    public int delete(int id) {
        String sql = "delete from category where id=?";
        try {
            //connexion et preparation de la requete
            db.initPrepar(sql);

            //Passage des valeurs

            db.getPstm().setInt(1, id);
            ok = db.executeMaj();
            db.closeConnection();

        }catch (Exception e) {
            e.printStackTrace();//pour voir la trace d'erreur
        }
        return ok;
    }

    @Override
    public List<Category> getAll() {
        String sql = "Select * from category order by name ASC";
        List<Category> categories= new ArrayList<Category>();
        try
        {
            db.initPrepar(sql);
            rs= db.executeSelect();
            while (rs.next()){
                //1ere methode
                Category category=new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));
                category.setState(rs.getBoolean("state"));
                category.setCreateAt(rs.getObject("created_at",LocalDateTime.class));
                category.setCreateAt(rs.getObject("updated_at",LocalDateTime.class));

                //Deuxième methode : passage par constructeur.
               /*  Category category = new Category(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("name"),
                        rs.getBoolean("state")
                );*/
                categories.add(category);
            }
            db.closeConnection();
        }catch (Exception e){
            e.printStackTrace();
        }
        return categories;
    }

    @Override
    public Category get(int id) {
        String sql = "Select * from category where id=?";
        Category category = null;
        try
        {
            db.initPrepar(sql);
            db.getPstm().setInt(1,id);
            rs = db.executeSelect();
            if (rs.next()){
                //1ere methode
                category =new Category(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("name"),
                        rs.getBoolean("state"));

            }
            db.closeConnection();
        }catch (Exception e){
            e.printStackTrace();
        }
        return category;
    }
}
