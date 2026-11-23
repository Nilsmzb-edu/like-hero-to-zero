-- Erstelle Testdaten für die H2-Datenbank

-- Account für den Wissenschaftler-Login
INSERT INTO SCIENTIST_USER (username, password, first_name, last_name)
VALUES ('admin', 'admin', 'Nils', 'mzb');

-- Emissions Daten
INSERT INTO EMISSION_RECORD (country_name, country_code, record_year, emissions_kt, created_at) 
VALUES ('Deutschland', 'DEU', 2020, 674990.5, CURRENT_TIMESTAMP);

INSERT INTO EMISSION_RECORD (country_name, country_code, record_year, emissions_kt, created_at) 
VALUES ('Frankreich', 'FRA', 2020, 301200.0, CURRENT_TIMESTAMP);

INSERT INTO EMISSION_RECORD (country_name, country_code, record_year, emissions_kt, created_at) 
VALUES ('Vereinigte Staaten', 'USA', 2020, 4535380.0, CURRENT_TIMESTAMP);

INSERT INTO EMISSION_RECORD (country_name, country_code, record_year, emissions_kt, created_at) 
VALUES ('China', 'CHN', 2020, 10944686.0, CURRENT_TIMESTAMP);

INSERT INTO EMISSION_RECORD (country_name, country_code, record_year, emissions_kt, created_at) 
VALUES ('Brasilien', 'BRA', 2020, 467380.0, CURRENT_TIMESTAMP);