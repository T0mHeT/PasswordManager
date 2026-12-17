package ru.vsu.cs.oop26.stepanov_k_a.password_manager_lib;


import java.util.Random;

public class PasswordCard {
    private String id;
    private String siteName;
    private String siteUrl;
    private String login;
    private String password;
    private static final Random random = new Random();

    public PasswordCard(String siteName, String siteUrl, String login, String password) {
        this.id = String.format("%06d", random.nextInt(1000000));
        this.siteName = siteName;
        this.siteUrl = siteUrl;
        this.login = login;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public String getSiteUrl() {
        return siteUrl;
    }

    public void setSiteUrl(String siteUrl) {
        this.siteUrl = siteUrl;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}