
package com.example.controller;

import com.example.service.JsonToXmlService;
import com.example.service.XmlToJsonService;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.nio.file.Files;
import javafx.scene.control.Alert;
import com.example.service.FormatDetector;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import com.example.model.ConversionHistory;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import com.example.service.HistoryService;


public class MainController {

    private boolean imported = false;
    private boolean converted = false;
    private static ObservableList<ConversionHistory> history =
        FXCollections.observableArrayList();


    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

   @FXML
    void autoConvert() {
    String input = inputArea.getText().trim();

    if (input.isEmpty()) {
        showError("Veuillez importer ou saisir un fichier.");
        return;
    }

    FormatDetector.Format format = FormatDetector.detect(input);
    String typeBefore = format.name();
    String typeAfter = "";
    try {
        switch (format) {
            case XML -> {
                String json = XmlToJsonService.convert(input);
                outputArea.setText(json);
                converted = true;
                typeAfter = "JSON";
            }
            case JSON -> {
                String xml = JsonToXmlService.convert(input);
                outputArea.setText(xml);
                converted = true;
                typeAfter = "XML";
            }
            default -> showError("Format inconnu (ni XML ni JSON).");
        }
        DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String formattedDate = LocalDateTime.now().format(formatter);

    HistoryService.add(
    new ConversionHistory(formattedDate, typeBefore, typeAfter, outputArea.getText())
    );


    } catch (IllegalArgumentException e) {
    showError(e.getMessage());
    }
    catch (Exception e) {
    showError("Erreur inattendue lors de la conversion.");
    }

}


    @FXML
    void clear() {
        inputArea.clear();
        outputArea.clear();
        imported = false;
        converted = false;
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
void importFile() {
    FileChooser fileChooser = new FileChooser();
    fileChooser.setTitle("Choisir un fichier XML ou JSON");

    fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Fichiers XML", "*.xml"),
            new FileChooser.ExtensionFilter("Fichiers JSON", "*.json")
    );

    File file = fileChooser.showOpenDialog(inputArea.getScene().getWindow());



    if (file != null) {
        try {
            String content = Files.readString(file.toPath());
            inputArea.setText(content);
            imported = true;
            converted = false;
            outputArea.clear();
        } catch (Exception e) {
            showError("Impossible de lire le fichier.");
        }
    }
}

@FXML
void openHistory() {
    try {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/history_view.fxml")
        );
        Scene scene = new Scene(loader.load());

        Stage stage = new Stage();
        stage.setTitle("Historique des conversions");
        stage.setScene(scene);
        stage.show();

    } catch (Exception e) {
        showError("Impossible d'ouvrir l'historique.");
    }
}



@FXML
void exportFile() {

     if (!converted) {
        showError("Veuillez effectuer une conversion avant l’export.");
        return;
    }
    String output = outputArea.getText();

    if (output == null || output.isEmpty()) {
        showError("Aucun résultat à enregistrer.");
        return;
    }

    FileChooser fileChooser = new FileChooser();
    fileChooser.setTitle("Enregistrer le fichier");

    fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Fichier XML", "*.xml"),
            new FileChooser.ExtensionFilter("Fichier JSON", "*.json")
    );

    File file = fileChooser.showSaveDialog(outputArea.getScene().getWindow());

    if (file != null) {
        try {
            Files.writeString(file.toPath(), output);
        } catch (Exception e) {
            showError("Erreur lors de l'enregistrement.");
        }
    }
}

}
