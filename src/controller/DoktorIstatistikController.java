package controller;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.DoktorIstatistikModel;
import utils.DBUtil;
public class DoktorIstatistikController {
    @FXML private TableView<DoktorIstatistikModel> tblIstatistik;
    @FXML private TableColumn<DoktorIstatistikModel, String> colAd;
    @FXML private TableColumn<DoktorIstatistikModel, String> colSoyad;
    @FXML private TableColumn<DoktorIstatistikModel, Integer> colReceteSayisi;

    @FXML
    public void initialize(){
        //Tablo sütunları modele bağla
        colAd.setCellValueFactory(new PropertyValueFactory<>("ad"));
        colSoyad.setCellValueFactory(new PropertyValueFactory<>("soyad"));
        colReceteSayisi.setCellValueFactory(new PropertyValueFactory<>("receteSayisi"));

        //DB'den verileri çekip modele bağla
        tblIstatistik.getItems().addAll(DBUtil.getDoktorIstatistikleri());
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
