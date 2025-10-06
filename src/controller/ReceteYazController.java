package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.HastaModel;
import model.DoktorModel;
import model.IlacModel;
import utils.DBUtil;

import java.util.List;

public class ReceteYazController {
    @FXML private  ComboBox<HastaModel> cmbHasta;
    @FXML private  ComboBox<DoktorModel> cmbDoktor;
    @FXML private ListView<IlacModel> lstIlaclar;

    public void initialize(){
        //Hastaları ve doktorları doldur
        cmbHasta.getItems().addAll(DBUtil.getAllHastalar());
        cmbDoktor.getItems().addAll(DBUtil.getAllDoktorlar());

        //İlaçları doldur
        lstIlaclar.getItems().addAll(DBUtil.getAllIlaclar());
        lstIlaclar.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    }

    @FXML
    private void handleReceteYaz(){
        HastaModel hasta = cmbHasta.getValue();
        DoktorModel doktor = cmbDoktor.getValue();
        List<IlacModel> secilenIlaclar = lstIlaclar.getSelectionModel().getSelectedItems();

        if (hasta == null || doktor == null || secilenIlaclar.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Eksik Bilgi");
            alert.setHeaderText("Lütfen Eksik alanları doldurunuz");
            alert.showAndWait();
            return;
        }
        //Reçete ekle
        int receteId = DBUtil.insertRecete(hasta.getId(), doktor.getId());

        //2. İlaçları reçeteye ekle
        for (IlacModel ilac : secilenIlaclar){
            DBUtil.insertReceteDetay(receteId, ilac.getId());
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Başarılı");
        alert.setHeaderText("Reçete başarıyla kaydedildi");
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
