package repository.custom.impl;

import db.DBConnection;
import model.OrderDetails;
import util.CrudUtil;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class OrederDetailsReopsitory {
    private static OrederDetailsReopsitory instance;
    private OrederDetailsReopsitory(){}

    public boolean saveOrderDetail(List<OrderDetails> orderDetailsList) throws SQLException {
        for (OrderDetails orderDetails : orderDetailsList) {
            boolean isSave = saveOrderDetails(orderDetails);
            if (!isSave){
                return false;
            }
        }
        return true;
    }

    public boolean saveOrderDetails (OrderDetails orderDetail) throws SQLException {
        return CrudUtil.execute("INSERT INTO orderDetail VALUES(?,?,?,?)",
                orderDetail.getOrderId(),
                orderDetail.getItemCode(),
                orderDetail.getQty(),
                orderDetail.getUnitPrice()
        );
    }

    public static OrederDetailsReopsitory getInstance(){
        return instance==null?instance=new OrederDetailsReopsitory():instance;
    }


}
