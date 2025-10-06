package controller;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import utils.DBUtil;
import java.sql.*;


public class HastaController {

    @FXML private TextField adField;
    @FXML private TextField soyadField;
    @FXML private TextField tcField;
    @FXML private TextField dogumField;
    @FXML private ComboBox<String> cmbCinsiyet;
    @FXML private TableView<ObservableList<String>> hastaTable;
    @FXML private TableColumn<ObservableList<String>, String> idCol;
    @FXML private TableColumn<ObservableList<String>, String> adCol;
    @FXML private TableColumn<ObservableList<String>, String> soyadCol;
    @FXML private TableColumn<ObservableList<String>, String> tcCol;
    @FXML private TableColumn<ObservableList<String>, String> dogumCol;
    @FXML private TableColumn<ObservableList<String>, String> cinsiyetCol;

    @FXML
    public void initialize() {
        cmbCinsiyet.getItems().addAll("Erkek", "Kadın");

        loadHastalar();
    }

    @FXML
    private void ekleHasta() {
        String tc = tcField.getText();
        //tc_no uzunluk kontrolü
        if (tc.length() != 11 || !tc.matches("\\d+")){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Hata");
            alert.setHeaderText("Geçersiz TC kimlik numarası");
            alert.setContentText("TC kimlik numarası 11 haneli olmalıdır");
            alert.showAndWait();
            return; //kayıt işlemini durdur
        }
        if (cmbCinsiyet.getValue() == null){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Eksik bilgi");
            alert.setHeaderText("Cinsiyet seçilmedi");
            alert.setContentText("Lütfen seçiniz!");
            alert.showAndWait();
            return;
        }

        DBUtil.insertHasta(
                adField.getText(),
                soyadField.getText(),
                tcField.getText(),
                dogumField.getText(),
                cmbCinsiyet.getValue());
        loadHastalar();
    }

    private void loadHastalar() {
        ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();

        try (Connection conn = DBUtil.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM hastalar")) {

            while (rs.next()) {
                ObservableList<String> row = FXCollections.observableArrayList();
                row.add(rs.getString("hasta_id"));
                row.add(rs.getString("ad"));
                row.add(rs.getString("soyad"));
                row.add(rs.getString("tc_no"));
                row.add(rs.getString("dogum_tarihi"));
                row.add(rs.getString("cinsiyet"));
                data.add(row);
            }
            hastaTable.setItems(data);

        } catch (Exception e) {
            System.out.println("❌ Listeleme hatası: " + e.getMessage());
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

