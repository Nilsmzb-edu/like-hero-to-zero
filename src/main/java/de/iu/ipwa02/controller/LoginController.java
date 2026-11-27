package de.iu.ipwa02.controller;

import de.iu.ipwa02.ScientistUser;
import de.iu.ipwa02.dao.ScientistUserDAO;

import javax.enterprise.context.SessionScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Named;
import java.io.Serializable;

@Named
@SessionScoped
public class LoginController implements Serializable {

    private static final long serialVersionUID = 1L;

    private final ScientistUserDAO userDAO = new ScientistUserDAO();

    private String username;
    private String password;
    private ScientistUser currentUser;

    // prüfe zugangsdaten und starte session
    public String login() {
        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty()) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Fehler", "Bitte Benutzername und Passwort eingeben."));
            return null;
        }

        ScientistUser user = userDAO.findByUsername(username.trim());
        if (user != null && user.getPassword().equals(password)) {
            this.currentUser = user;
            this.password = null;
            return "entry.xhtml?faces-redirect=true";
        }

        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Login fehlgeschlagen", "Benutzername oder Passwort ist falsch."));
        return null;
    }

    // beende session und leite zur startseite zurück
    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "index.xhtml?faces-redirect=true";
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public ScientistUser getCurrentUser() {
        return currentUser;
    }
}
