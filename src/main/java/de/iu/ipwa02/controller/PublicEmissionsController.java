
package de.iu.ipwa02.controller;

import de.iu.ipwa02.dao.Co2EmissionRecordDAO;
import de.iu.ipwa02.Co2EmissionRecord;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class PublicEmissionsController implements Serializable {

    private static final long serialVersionUID = 1L;

    private Co2EmissionRecordDAO emissionDAO;
    private List<Co2EmissionRecord> emissions;
    private String filterCountry;

    @PostConstruct
    public void init() {
        emissionDAO = new Co2EmissionRecordDAO();
        loadAllEmissions();
    }

    public void loadAllEmissions() {
        this.emissions = emissionDAO.findAll();
    }

    // suche nach Ländernamen
    public void search() {
        if (filterCountry != null && !filterCountry.trim().isEmpty()) {
            this.emissions = emissionDAO.findByCountry(filterCountry.trim());
        } else {
            loadAllEmissions();
        }
    }

    // setze filter zurück
    public void resetSearch() {
        this.filterCountry = null;
        loadAllEmissions();
    }

    public List<Co2EmissionRecord> getEmissions() {
        return emissions;
    }

    public String getFilterCountry() {
        return filterCountry;
    }

    public void setFilterCountry(String filterCountry) {
        this.filterCountry = filterCountry;
    }
}