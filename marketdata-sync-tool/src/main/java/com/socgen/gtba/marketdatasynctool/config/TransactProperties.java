package com.socgen.gtba.marketdatasynctool.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "transact.api")
public class TransactProperties {
    private String baseUrl;
    private String updateBasicInterestPath;
    private String username;
    private String password;
    private int timeoutSeconds = 30;
    private String idDateFormat = "yyyyMMdd";
    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String v) { baseUrl = v; }
    public String getUpdateBasicInterestPath() { return updateBasicInterestPath; }
    public void setUpdateBasicInterestPath(String v) { updateBasicInterestPath = v; }
    public String getUsername() { return username; }
    public void setUsername(String v) { username = v; }
    public String getPassword() { return password; }
    public void setPassword(String v) { password = v; }
    public int getTimeoutSeconds() { return timeoutSeconds; }
    public void setTimeoutSeconds(int v) { timeoutSeconds = v; }
    public String getIdDateFormat() { return idDateFormat; }
    public void setIdDateFormat(String v) { idDateFormat = v; }
}
