package dao;

import java.sql.*;
import java.util.*;
import model.Product;

public class ProductDAO {
    private Connection con;

    public ProductDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/shopdb", "root", "your_password");
    }

    public void addProduct(Product p) throws Exception {
        String sql = "INSERT INTO products(name, price, quantity) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getName());
        ps.setDouble(2, p.getPrice());
        ps.setInt(3, p.getQuantity());
        ps.executeUpdate();
        System.out.println("✅ Product added successfully!");
    }

    public List<Product> getAll() throws Exception {
        List<Product> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");
        while (rs.next()) {
            list.add(new Product(rs.getInt("id"), rs.getString("name"),
                                 rs.getDouble("price"), rs.getInt("quantity")));
        }
        return list;
    }

    public void updateProduct(int id, double newPrice) throws Exception {
        PreparedStatement ps = con.prepareStatement("UPDATE products SET price = ? WHERE id = ?");
        ps.setDouble(1, newPrice);
        ps.setInt(2, id);
        ps.executeUpdate();
        System.out.println("✅ Product updated!");
    }

    public void deleteProduct(int id) throws Exception {
        PreparedStatement ps = con.prepareStatement("DELETE FROM products WHERE id = ?");
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("✅ Product deleted!");
    }
}
