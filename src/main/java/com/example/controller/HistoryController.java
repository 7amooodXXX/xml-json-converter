package com.example.controller;

import com.example.model.ConversionHistory;
import com.example.service.HistoryService;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.stage.FileChooser;
import java.io.File;
import java.nio.file.Files;


public class HistoryController {

    @FXML
    private TableView<ConversionHistory> table;

    @FXML
    private TableColumn<ConversionHistory, String> dateCol;

    @FXML
    private TableColumn<ConversionHistory, String> beforeCol;

    @FXML
    private TableColumn<ConversionHistory, String> afterCol;

    @FXML
    private TableColumn<ConversionHistory, Void> downloadCol;

    @FXML
    void initialize() {
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        beforeCol.setCellValueFactory( new PropertyValueFactory<>("typeBefore"));
        afterCol.setCellValueFactory(new PropertyValueFactory<>("typeAfter"));

        downloadCol.setCellFactory(col -> new TableCell<>() {
            private final Button btn = new Button("⬇");

            {
        btn.setOnAction(e -> {
        ConversionHistory h = getTableView().getItems().get(getIndex());

        FileChooser chooser = new FileChooser();
        chooser.setTitle("Télécharger le fichier");

        if (h.getTypeAfter().equals("JSON")) {
            chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Fichier JSON", "*.json")
            );
        } else {
            chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Fichier XML", "*.xml")
            );
        }

        File file = chooser.showSaveDialog(btn.getScene().getWindow());

        if (file != null) {
            try {
                Files.writeString(file.toPath(), h.getOutputContent());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        });

            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });

        table.setItems(HistoryService.getAll());
    }
}
