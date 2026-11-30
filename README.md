# Like Hero To Zero

## Projekt
Like Hero To Zero ist eine Webanwendung zur Fallstudie IPWA02-01, umgesetzt mit JavaEE Technologien. Es stellt öffentliche Datensätze von Co2 Ausstoß von Ländern übersichtlich in tabellarischer Form dar und bietet eine Ansichtsoberfläche für Besucher mit Suchfunktion. Zudem wird eine Bearbeitungsoberfläche inkl. Login für mitwirkende Wissenschaftler bereitgestellt, mithilfe dessen Daten ergänzt und bearbeitet werden können.

## Funktionen

### Öffentliche Ansicht
Es wird eine Benutzeroberfläche für öffentliche Besucher angeboten, wo alle Einträge von CO2 Werten eingesehen werden können. Bestimmte Einträge (z.B. für ein bestimmtes Land) können anhand der Suchfunktion gefiltert werden. Dafür wird der Name des Landes in beliebiger Groß- und Kleinschreibung eingegeben. Die Datensätze umfassen jeweils: 
- country_name: Name des Landes
- country_code: ISO-3 Code des Landes
- record_year: Erfassungsjahr des Co2 Datenwerts
- emissions_kt: Co2 Emissionen in Kilotonnen

Mithilfe des Zurücksetzen-Buttons kann der Filter wieder entfernt werden um zur Standard-Ansicht zurückzugelangen.
Zudem stellt die Tabelle eine Sortierfunktion für Zahlenwerte durch Klick auf die Pfeile neben dem Spaltennamen bereit. Bei sehr vielen Datensätzen kann die Seitennavigation genutzt werden um weitere Datensätze auf der nächsten Seite zu sehen.

### Wissenschaftlerbereich und Login
Wissenschaftler können auf den Button "Wissenschaftler-Login" klicken um zum Anmeldeformular zu gelangen. Mit den korrekten Anmeldedaten werden sie mit gültiger Session auf den geschützten Bearbeitungsbereich weitergeleitet. Dort können sie Datensätze hinzufügen, indem sie Land, Ländercode, Jahr und Co2 Emissionen eintragen und auf "Datensatz speichern" klicken. 
Zudem wird bei vorhandenen Einträgen ein "Bearbeiten"-Button angezeigt. Beim Anklicken werden die aktuellen Daten des Datensatzes in das Bearbeitungsformular geladen und können dann editiert werden. Wenn der Button "Änderungen speichern" geklickt wird, werden die neuen Daten angewendet.
Im Kopfbereich gibt es die beiden Buttons "Öffentliche Ansicht" und "Abmelden", die der angemeldete Wissenschaftler für die entsprechenden Funktionen nutzen kann.

### Technologien
- Java 11 & Java EE 8 (JSF, CDI, Servlet-Filter)
- PrimeFaces 12.0.0
- JPA / Hibernate 5.6.15.Final
- H2-Datenbank 2.2.224
- Apache TomEE 8.x (getestet mit TomEE 8.0.15)

### Voraussetzungen und Startanleitung
- JDK 11, Maven und Apache TomEE 8.x
- Das Projekt in IntelliJ als war exploded-Artefakt bauen
- Das Artefakt auf Apache TomEE 8 deployen und den Server starten
- Aufruf im Browser unter localhost:8080/index.xhtml

Beim ersten Start legt Hibernate die Tabellen automatisch an und lädt die Startdaten aus src/main/resources/import.sql.

### Admin Test Zugangsdaten
User: admin
Passwort: admin