package repository.custom.impl;

import model.Item;
import model.OrderDetails;
import repository.custom.ItemRepository;
import util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemRepositoryImpl implements ItemRepository {
    @Override
    public boolean save(Item item) throws SQLException {
        return CrudUtil.execute("INSERT INTO item VALUES(?,?,?,?)",item.getCode(),item.getDescription(),item.getQty(),item.getUnitPrice());
    }

    @Override
    public List<Item> getAll() throws SQLException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM item");
        ArrayList<Item> itemArray = new ArrayList<>();
        while (resultSet.next()){
            Item item = new Item(resultSet.getString(1), resultSet.getString(2), resultSet.getInt(3), resultSet.getDouble(4));
            itemArray.add(item);
        }
        return itemArray;
    }

    @Override
    public boolean delete(String code) throws SQLException {
        return CrudUtil.execute("DELETE FROM item WHERE code = ?",code);
    }

    @Override
    public Item search(String code) throws SQLException {
        ResultSet resultSet = CrudUtil.execute("SELECT * FROM item WHERE code = ?",code);
        resultSet.next();
        return new Item(resultSet.getString(1),resultSet.getString(2),resultSet.getInt(3),resultSet.getDouble(4));
    }

    @Override
    public boolean update(Item item) throws SQLException {
        return CrudUtil.execute("UPDATE item SET description = ?,qtyOnHand = ?,unitPrice = ? WHERE code = ?",item.getDescription(),item.getQty(),item.getUnitPrice(),item.getCode());
    }


    @Override
    public boolean updateStock(ArrayList<OrderDetails> orderDetails) throws SQLException {
        for (OrderDetails orderDetail : orderDetails) {
            boolean isUpdateStock = updateStock(orderDetail);
            if (isUpdateStock){
                return true;
            }
        }
        return false;
    }

    public boolean updateStock(OrderDetails orderDetails) throws SQLException {
        return CrudUtil.execute("UPDATE item set qtyOnHand = qtyOnHand = ? WHERE code = ?",
                orderDetails.getQty(),
                orderDetails.getItemCode()
        );
    }
}
