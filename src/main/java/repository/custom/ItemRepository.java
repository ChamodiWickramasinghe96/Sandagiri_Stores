package repository.custom;

import model.Item;
import model.OrderDetails;
import repository.CrudRepository;

import java.sql.SQLException;
import java.util.ArrayList;

public interface ItemRepository extends CrudRepository<Item,String> {
    boolean updateStock(ArrayList<OrderDetails> orderDetails) throws SQLException;
}
