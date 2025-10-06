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


public class ReceteSilController {
    @FXML private TextField txtKod;
    @FXML private void handleSil(){
        String kod = txtKod.getText().trim();

        if (kod.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Eksik Bilgi");
            alert.setHeaderText("Lütfen reçete kodunu giriniz!");
            alert.showAndWait();
            return;
        }
        boolean silindi = DBUtil.receteSil(kod);

        Alert alert;
        if (silindi){
            alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Başarılı");
            alert.setHeaderText("Reçete Silindi:" + kod);
        }
        else {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Hata");
            alert.setHeaderText("Reçete bulunamadı");
        }
        alert.showAndWait();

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
