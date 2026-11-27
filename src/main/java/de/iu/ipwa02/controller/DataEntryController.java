package de.iu.ipwa02.controller;

import de.iu.ipwa02.Co2EmissionRecord;
import de.iu.ipwa02.dao.Co2EmissionRecordDAO;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class DataEntryController implements Serializable {

    private static final long serialVersionUID = 1L;

    private Co2EmissionRecordDAO emissionDAO;
    private List<Co2EmissionRecord> records;
    private Co2EmissionRecord currentRecord;

    @PostConstruct
    public void init() {
        emissionDAO = new Co2EmissionRecordDAO();
        currentRecord = new Co2EmissionRecord();
        loadRecords();
    }

    public void loadRecords() {
        this.records = emissionDAO.findAll();
    }

    // neuen datensatz anlegen oder bestehenden aktualisieren
    public void save() {
        if (currentRecord.getCountryCode() != null) {
            currentRecord.setCountryCode(currentRecord.getCountryCode().trim().toUpperCase());
        }
        if (currentRecord.getCountryName() != null) {
            currentRecord.setCountryName(currentRecord.getCountryName().trim());
        }

        if (currentRecord.getId() == null) {
            emissionDAO.persist(currentRecord);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Gespeichert", "Neuer CO2-Datensatz wurde erfasst."));
        } else {
            emissionDAO.merge(currentRecord);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Aktualisiert", "CO2-Datensatz wurde korrigiert."));
        }

        currentRecord = new Co2EmissionRecord();
        loadRecords();
    }

    // wähle einen datensatz zur bearbeitung aus
    public void edit(Co2EmissionRecord record) {
        this.currentRecord = record;
    }

    // formular zurücksetzen
    public void resetForm() {
        this.currentRecord = new Co2EmissionRecord();
        loadRecords();
    }

    public boolean isEditMode() {
        return currentRecord != null && currentRecord.getId() != null;
    }

    public List<Co2EmissionRecord> getRecords() {
        return records;
    }

    public Co2EmissionRecord getCurrentRecord() {
        return currentRecord;
    }

    public void setCurrentRecord(Co2EmissionRecord currentRecord) {
        this.currentRecord = currentRecord;
    }
}
