package de.iu.ipwa02;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

// Entität zur Speicherung der CO2-Emissionsdaten von einem Land nach Jahr

@Entity
@Table(name = "EMISSION_RECORD")
public class Co2EmissionRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "country_name", nullable = false, length = 100)
    private String countryName;

    @Column(name = "country_code", length = 3)
    private String countryCode;

    @Column(name = "record_year", nullable = false)
    private Integer year;

    @Column(name = "emissions_kt", nullable = false)
    private Double emissionsKt;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at")
    private Date createdAt;

    public Co2EmissionRecord() {
        this.createdAt = new Date();
    }

    public Co2EmissionRecord(String countryName, String countryCode, Integer year, Double emissionsKt) {
        this.countryName = countryName;
        this.countryCode = countryCode;
        this.year = year;
        this.emissionsKt = emissionsKt;
        this.createdAt = new Date();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Double getEmissionsKt() {
        return emissionsKt;
    }

    public void setEmissionsKt(Double emissionsKt) {
        this.emissionsKt = emissionsKt;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}