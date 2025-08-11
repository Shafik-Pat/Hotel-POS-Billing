package org.tronsoftech.Hotel.Billing.Web.App.Model;

import jakarta.persistence.Column;

public class LogInDTO {
    @Column(nullable = false)
    private String userName;

    @Column(nullable = false)
    private String password;

    public LogInDTO() {
    }

    public LogInDTO(String userName, String password) {
        this.userName = userName;
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
