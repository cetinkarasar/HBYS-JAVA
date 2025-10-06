package controller;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.DoktorModel;
import model.RandevuModel;
import utils.DBUtil;

import java.time.LocalDate;

public class DoktorProgramControl {
    @FXML private ComboBox<DoktorModel> cmbDoktor;

    @FXML private DatePicker datePicker;
    @FXML private TableView<RandevuModel> tblProgram;
    @FXML private TableColumn<RandevuModel, String> colSaat;
    @FXML private TableColumn<RandevuModel, String> colHasta;

    public void initialize(){
        cmbDoktor.getItems().addAll(DBUtil.getAllDoktorlar());


        colSaat.setCellValueFactory(new PropertyValueFactory<>("saat"));
        colHasta.setCellValueFactory(new PropertyValueFactory<>("hasta"));

        //Tarih seçimini bugünden geriye kapatalım
        datePicker.setDayCellFactory(picker -> new DateCell(){
            @Override
            public void updateItem(LocalDate date, boolean empty){
                super.updateItem(date, empty);
                if (date.isBefore(LocalDate.now())){
                    setDisable(true);
                    setStyle("-fx-background-color: #ddd;");
                }
            }
        });

    }
    @FXML
    private void handleGoster(){
        DoktorModel doktor = cmbDoktor.getValue();
        LocalDate tarih = datePicker.getValue();

        if (doktor == null || tarih == null){
            Alert alert = new Alert(Alert.AlertType.WARNING, "Lütfen doktor ve tarih seçiniz");
            alert.showAndWait();
            return;
        }
        tblProgram.getItems().clear();
        tblProgram.getItems().addAll(DBUtil.getDoktorProgrami(doktor.getId(), tarih.toString()));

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
