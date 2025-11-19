package service.custom;

import model.Order;
import service.SuperService;

import java.sql.SQLException;

public interface OrderService extends SuperService {
    boolean addVouchers(String cusId,double netTotal,String orderId);
    String generateOrderId() throws SQLException;

    boolean placeOrder(Order order) throws SQLException;
    
    void commitOrder() throws SQLException;
    
    void rollbackOrder() throws SQLException;
}
