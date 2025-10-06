package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.RandevuModel;
import utils.DBUtil;

public class RandevuController {
    @FXML private TableView<RandevuModel> randevuTable;
    @FXML private TableColumn<RandevuModel, Integer> idCol;
    @FXML private TableColumn<RandevuModel, String> hastaCol;
    @FXML private TableColumn<RandevuModel, String> doktorCol;
    @FXML private TableColumn<RandevuModel, String> tarihCol;
    @FXML private TableColumn<RandevuModel, String> saatCol;

    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        hastaCol.setCellValueFactory(new PropertyValueFactory<>("hasta"));
        doktorCol.setCellValueFactory(new PropertyValueFactory<>("doktor"));
        tarihCol.setCellValueFactory(new PropertyValueFactory<>("tarih"));
        saatCol.setCellValueFactory(new PropertyValueFactory<>("saat"));

        ObservableList<RandevuModel> list = DBUtil.getRandevularList();
        randevuTable.setItems(list);
    }

    @FXML
        private void handleDelete(){
        RandevuModel secilen = randevuTable.getSelectionModel().getSelectedItem();
        if (secilen == null){
            Alert alert = new Alert(Alert.AlertType.WARNING, "Lütfen silmek için bir randevu seçin");
            alert.showAndWait();
            return;
        }
        DBUtil.deleteRandevu(secilen.getId());
        randevuTable.getItems().remove(secilen);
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
