package com.srm.busconnect.util;

import com.srm.busconnect.model.Bus;
import java.time.LocalDate;
import java.util.List;

public class SearchContext {
    private static SearchContext instance;

    private String fromCity;
    private String toCity;
    private LocalDate date;
    private List<Bus> searchResults;
    private Bus selectedBus;

    private SearchContext() {
    }

    public static synchronized SearchContext getInstance() {
        if (instance == null) {
            instance = new SearchContext();
        }
        return instance;
    }

    public void setSearchCriteria(String from, String to, LocalDate date) {
        this.fromCity = from;
        this.toCity = to;
        this.date = date;
    }

    public String getFromCity() {
        return fromCity;
    }

    public String getToCity() {
        return toCity;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<Bus> getSearchResults() {
        return searchResults;
    }

    public void setSearchResults(List<Bus> results) {
        this.searchResults = results;
    }

    public Bus getSelectedBus() {
        return selectedBus;
    }

    public void setSelectedBus(Bus bus) {
        this.selectedBus = bus;
    }

    private List<Integer> selectedSeatNumbers;

    public List<Integer> getSelectedSeatNumbers() {
        return selectedSeatNumbers;
    }

    public void setSelectedSeatNumbers(List<Integer> selectedSeatNumbers) {
        this.selectedSeatNumbers = selectedSeatNumbers;
    }

    public void clear() {
        fromCity = null;
        toCity = null;
        date = null;
        searchResults = null;
        selectedBus = null;
        selectedSeatNumbers = null;
    }
}
