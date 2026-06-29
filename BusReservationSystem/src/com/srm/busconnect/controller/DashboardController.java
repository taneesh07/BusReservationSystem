package com.srm.busconnect.controller;

import com.srm.busconnect.Main;
import com.srm.busconnect.model.Bus;
import com.srm.busconnect.service.BusService;
import com.srm.busconnect.util.AlertHelper;
import com.srm.busconnect.util.SearchContext;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import java.time.LocalDate;
import java.util.List;

public class DashboardController {

    @FXML
    private ComboBox<String> fromCityCombo;
    @FXML
    private ComboBox<String> toCityCombo;
    @FXML
    private DatePicker journeyDate;

    private BusService busService = new BusService();

    @FXML
    public void initialize() {
        List<String> cities = busService.getAllCities();
        fromCityCombo.setItems(FXCollections.observableArrayList(cities));
        toCityCombo.setItems(FXCollections.observableArrayList(cities));
        journeyDate.setValue(LocalDate.now().plusDays(1));
    }

    @FXML
    public void handleSearch() {
        if (fromCityCombo.getValue() == null || toCityCombo.getValue() == null || journeyDate.getValue() == null) {
            AlertHelper.showAlert(Alert.AlertType.ERROR, fromCityCombo.getScene().getWindow(), "Error",
                    "Please fill all fields.");
            return;
        }

        List<Bus> results = busService.searchBuses(fromCityCombo.getValue(), toCityCombo.getValue(),
                journeyDate.getValue());

        SearchContext.getInstance().setSearchCriteria(fromCityCombo.getValue(), toCityCombo.getValue(),
                journeyDate.getValue());
        SearchContext.getInstance().setSearchResults(results);

        Main.setRoot("BusResultView");
    }
}
