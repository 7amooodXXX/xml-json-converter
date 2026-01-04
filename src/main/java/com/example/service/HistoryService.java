package com.example.service;

import com.example.model.ConversionHistory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class HistoryService {

    private static final ObservableList<ConversionHistory> history =
            FXCollections.observableArrayList();

    public static void add(ConversionHistory entry) {
        history.add(entry);
    }

    public static ObservableList<ConversionHistory> getAll() {
        return history;
    }
}
