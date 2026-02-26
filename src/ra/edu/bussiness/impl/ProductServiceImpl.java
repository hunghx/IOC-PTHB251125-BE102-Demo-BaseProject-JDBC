package ra.edu.bussiness.impl;

import ra.edu.bussiness.IProductService;
import ra.edu.model.Product;
import ra.edu.util.ConnectionDB;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.*;

public class ProductServiceImpl implements IProductService {

    @Override
    public void add(Product product) {
        try(
                Connection conn = ConnectionDB.getConnection();
                PreparedStatement pre = conn.prepareStatement("INSERT INTO PRODUCTs values (?,?,?,?,?,?)");
        ){
            pre.setString(1, product.getId());
            pre.setString(2, product.getName());
            pre.setBigDecimal(3, BigDecimal.valueOf(product.getPrice()));
            pre.setInt(4, product.getQuantity());
            pre.setDate(5, new Date(new java.util.Date().getTime()));
            pre.setDate(6, null);

            pre.executeUpdate();

        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void update(Product product, String id) {
    }

    @Override
    public void delete(String id) {

    }

    @Override
    public Product findById(String id) {
        return null;
    }

    @Override
    public List<Product> findAll() {
        List<Product> list = new ArrayList<>();
        try(
                Connection conn = ConnectionDB.getConnection();
                PreparedStatement pre = conn.prepareStatement("Select * from products");
        ){
            ResultSet rs = pre.executeQuery();
            while (rs.next()){
                Product p = new Product(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getBigDecimal("price").doubleValue(),
                        rs.getInt("quantity"),
                        rs.getTimestamp("create_at").toLocalDateTime(),
                        rs.getTimestamp("create_at").toLocalDateTime()
                );
                list.add(p);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void sort() {

    }

    @Override
    public boolean existById(String id) {
return false;
    }

    @Override
    public Map<String, Integer> statisticsProduct() {
        return null;
    }
}
