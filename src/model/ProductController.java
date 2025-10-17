package controller;

import dao.ProductDAO;
import model.Product;
import java.util.List;

public class ProductController {
    private ProductDAO dao;

    public ProductController() throws Exception {
        dao = new ProductDAO();
    }

    public void add(String name, double price, int qty) throws Exception {
        dao.addProduct(new Product(0, name, price, qty));
    }

    public List<Product> viewAll() throws Exception {
        return dao.getAll();
    }

    public void update(int id, double newPrice) throws Exception {
        dao.updateProduct(id, newPrice);
    }

    public void delete(int id) throws Exception {
        dao.deleteProduct(id);
    }
}
