package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import utils.DBUtil;

import java.util.List;

public class ReceteGosterController {
    @FXML private TextField txtKod;
    @FXML private  ListView<String> lstSonuc;

    @FXML
    private void handleGoster(){
        String kod = txtKod.getText().trim();

        if (kod.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Eksik Bilgi");
            alert.setHeaderText("Lütfen reçete kodunu giriniz!");
            alert.showAndWait();
            return;
        }

        List<String> receteDetay = DBUtil.getReceteByKod(kod);
        lstSonuc.getItems().clear();
        if (receteDetay.isEmpty()) {
            lstSonuc.getItems().add("Böyle bir reçete bulunamadı");
        } else {
            lstSonuc.getItems().addAll(receteDetay);
        }
    }
    @FXML
    private void goAnaMenu(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/AnaMenu.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("HBYS - Ana Menü");
            stage.setScene(new Scene(root, 400, 300));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
