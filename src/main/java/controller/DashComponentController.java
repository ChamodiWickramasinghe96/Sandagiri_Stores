package controller;

import db.DBConnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;

import java.io.IOException;
import java.sql.SQLException;


public class DashComponentController {
       public Rectangle dashComponentContext;

    public void btnBacktoHomeOnAction(ActionEvent actionEvent) throws IOException {
        Stage stage = (Stage) dashComponentContext .getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("../view/dashRoot.fxml"))));
        stage.centerOnScreen();
    }


    public void btnCustomerReportOnAction(ActionEvent actionEvent) throws JRException {

        try {
        JasperDesign jasperDesign = JRXmlLoader.load("src/main/resources/reports/all_customers.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, DBConnection.getInstance().getConnection());
        JasperExportManager.exportReportToPdfFile(jasperPrint,"customer_report_2025.pdf");
        JasperViewer.viewReport(jasperPrint,false);

        } catch ( JRException| SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void btnItemReportOnAction(ActionEvent actionEvent) throws JRException {
        try {
        JasperDesign jasperDesign = JRXmlLoader.load("src/main/resources/reports/all_items.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, DBConnection.getInstance().getConnection());
        JasperExportManager.exportReportToPdfFile(jasperPrint,"item_report_2025.pdf");
        JasperViewer.viewReport(jasperPrint,false);
        } catch ( JRException |SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void btnOrderReportOnAction(ActionEvent actionEvent) {
        try {
            JasperDesign jasperDesign = JRXmlLoader.load("src/main/resources/reports/order_details.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, DBConnection.getInstance().getConnection());
            JasperExportManager.exportReportToPdfFile(jasperPrint,"order_report_2025.pdf");
            JasperViewer.viewReport(jasperPrint,false);
        } catch ( JRException |SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void btnOrderDetailReportOnAction(ActionEvent actionEvent) {
        try {
            JasperDesign jasperDesign = JRXmlLoader.load("src/main/resources/reports/order_details.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, DBConnection.getInstance().getConnection());
            JasperExportManager.exportReportToPdfFile(jasperPrint,"order_report_2025.pdf");
            JasperViewer.viewReport(jasperPrint,false);
        } catch ( JRException |SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
