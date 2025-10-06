package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import model.HastaModel;
import model.DoktorModel;
import utils.DBUtil;

import java.sql.SQLException;
import java.time.LocalDate;

public class RandevuAlController  {
    @FXML private ComboBox<HastaModel> cmbHasta;
    @FXML private ComboBox<DoktorModel> cmbDoktor;
    @FXML private DatePicker datePicker;
    @FXML private ComboBox<String> cmbSaat;
    public void initialize() {
        // Hastalar ve doktorları getir
        cmbHasta.getItems().addAll(DBUtil.getAllHastalar());
        cmbDoktor.getItems().addAll(DBUtil.getAllDoktorlar());

        // Tarih seçiminde sadece bugünden sonrası aktif olsun (tek sefer ayarla!)
        datePicker.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (date.isBefore(LocalDate.now())) {
                    setDisable(true);
                    setStyle("-fx-background-color: #ddd;");
                }
            }
        });

        // Seçim yapıldığında saatleri güncelle
        datePicker.valueProperty().addListener((obs, oldVal, newVal) -> updateSaatler());
        cmbDoktor.valueProperty().addListener((obs, oldVal, newVal) -> updateSaatler());

        // ✅ ComboBox seçimden sonra otomatik kapanması için
        cmbHasta.setOnAction(e -> cmbHasta.hide());
        cmbDoktor.setOnAction(e -> cmbDoktor.hide());
        cmbSaat.setOnAction(e -> cmbSaat.hide());
    }

    private void updateSaatler(){
        cmbSaat.getItems().clear();

        DoktorModel doktor = cmbDoktor.getValue();
        LocalDate tarih = datePicker.getValue();

        if (doktor == null || tarih == null) {
            return;
        }

        // Saatleri ekle
        String[] saatler = {"09:00","09:30","10:00","10:30","11:00",
                "11:30","13:00","13:30","14:00","14:30",
                "15:00","15:30","16:00","16:30"};

        for (String saat : saatler){
            boolean dolu = DBUtil.isRandevuDolu(doktor.getId(), tarih.toString(), saat);
            if (dolu){
                cmbSaat.getItems().add(saat + " (DOLU)");
            } else {
                cmbSaat.getItems().add(saat + " (BOŞ)");
            }
        }
    }

    public void handleKaydet() throws SQLException {
        HastaModel hasta = cmbHasta.getValue();
        DoktorModel doktor = cmbDoktor.getValue();
        LocalDate tarih = datePicker.getValue();
        String saatSecim = cmbSaat.getValue();

        if (hasta == null || doktor == null || tarih == null || saatSecim == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Eksik bilgi");
            alert.setHeaderText("Tüm alanları doldurmalısınız!");
            alert.showAndWait();
            return;
        }

        if (saatSecim.contains("DOLU")){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Hatalı seçim");
            alert.setHeaderText("Dolu bir saati seçemezsiniz!");
            alert.showAndWait();
            return;
        }

        String saat = saatSecim.replace(" (BOŞ)", "");

        try {
            // ✅ Kaydet (artık ID gönderiyoruz)
            DBUtil.insertRandevu(
                    hasta.getId(),
                    doktor.getId(),
                    tarih.toString(),
                    saat
            );

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Başarılı");
            alert.setHeaderText("Randevu kaydedildi");
            alert.showAndWait();
        } catch (SQLException e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Hata");
            alert.setHeaderText(e.getMessage());
            alert.showAndWait();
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
