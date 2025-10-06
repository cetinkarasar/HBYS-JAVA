package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AnaMenuController {

    private void changeScene(ActionEvent event, String fxmlFile, String title) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/" + fxmlFile));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(new Scene(root, 600, 400));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void goHasta(ActionEvent event) {
        changeScene(event, "HastaView.fxml", "Hasta Yönetimi");
    }
    public void goDoktor(ActionEvent event) {
        changeScene(event, "DoktorEkle.fxml", "Doktor Yönetimi");
    }
    public void goRandevu(ActionEvent event) {
        changeScene(event, "RandevuView.fxml", "Randevu Yönetimi");
    }
    public void goRandevuA(ActionEvent event) {
        changeScene(event, "RandevuAl.fxml", "Randevu Yönetimi");
    }
    @FXML
    private void goDoktorProgram(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/DoktorProgramView.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("HBYS - Doktor Programı");
            stage.setScene(new Scene(root, 600, 400));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void goReceteYaz(ActionEvent event){
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/ReceteYaz.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("HBYS- Reçete Yazma Ekranı");
            stage.setScene(new Scene(root, 600, 400));
            stage.show();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    private void goReceteGoster(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/ReceteGoster.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("HBYS - Reçete Görüntüle");
            stage.setScene(new Scene(root, 400, 300));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void goReceteSil(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/ReceteSil.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("HBYS - Reçete Sil");
            stage.setScene(new Scene(root, 400, 200));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void goDoktorIstatistik(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/DoktorIstatistik.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("HBYS - Doktor İstatistikleri");
            stage.setScene(new Scene(root, 500, 400));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }




}
