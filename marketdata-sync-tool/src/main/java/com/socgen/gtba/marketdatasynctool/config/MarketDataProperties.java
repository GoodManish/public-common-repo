package com.socgen.gtba.marketdatasynctool.config;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "marketdata")
public class MarketDataProperties {
    private String baseUrl;
    private String fixingPath;
    private String fundingPath;
    private int timeoutSeconds = 30;
    private String responseArrayPointer = ""; // RFC-6901 JSON pointer; empty means response root
    private String rateValuePointer = "/rate";
    private String rateDatePointer = "/date";
    private String rateDateFormat = "yyyy-MM-dd";
    // Separate response contracts allow fixing and funding payloads to evolve independently.
    private String fixingResponseArrayPointer = "";
    private String fixingRateValuePointer = "/rate";
    private String fixingRateDatePointer = "/date";
    private String fixingRateDateFormat = "yyyy-MM-dd";
    private String fundingResponseArrayPointer = "";
    private String fundingRateValuePointer = "/rate";
    private String fundingRateDatePointer = "/date";
    private String fundingRateDateFormat = "yyyy-MM-dd";
    private Map<String, Entity> entities = new LinkedHashMap<>();

    public static class Entity {
        private String companyId;
        private Map<String, Fixing> fixingRates = new LinkedHashMap<>();
        private Map<String, Funding> fundingRates = new LinkedHashMap<>();
        public String getCompanyId() { return companyId; }
        public void setCompanyId(String v) { companyId = v; }
        public Map<String, Fixing> getFixingRates() { return fixingRates; }
        public void setFixingRates(Map<String, Fixing> v) { fixingRates = v; }
        public Map<String, Funding> getFundingRates() { return fundingRates; }
        public void setFundingRates(Map<String, Funding> v) { fundingRates = v; }
    }
    public static class CommonRate {
        private String currency;
        private String refset;
        private String transactRateIndex; // prefix in BASIC.INTEREST ID; do not infer from curveId
        private Map<String, String> requestParameters = new LinkedHashMap<>();
        public String getCurrency() { return currency; }
        public void setCurrency(String v) { currency = v; }
        public String getRefset() { return refset; }
        public void setRefset(String v) { refset = v; }
        public String getTransactRateIndex() { return transactRateIndex; }
        public void setTransactRateIndex(String v) { transactRateIndex = v; }
        public Map<String, String> getRequestParameters() { return requestParameters; }
        public void setRequestParameters(Map<String, String> v) { requestParameters = v; }
    }
    public static class Fixing extends CommonRate {
        private String index;
        private Map<String, Integer> tenorMappings = new LinkedHashMap<>();
        public String getIndex() { return index; }
        public void setIndex(String v) { index = v; }
        public Map<String, Integer> getTenorMappings() { return tenorMappings; }
        public void setTenorMappings(Map<String, Integer> v) { tenorMappings = v; }
    }
    public static class Funding extends CommonRate {
        private Integer curveId;
        private String mnemonic;
        public Integer getCurveId() { return curveId; }
        public void setCurveId(Integer v) { curveId = v; }
        public String getMnemonic() { return mnemonic; }
        public void setMnemonic(String v) { mnemonic = v; }
    }

    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String v) { baseUrl = v; }
    public String getFixingPath() { return fixingPath; }
    public void setFixingPath(String v) { fixingPath = v; }
    public String getFundingPath() { return fundingPath; }
    public void setFundingPath(String v) { fundingPath = v; }
    public int getTimeoutSeconds() { return timeoutSeconds; }
    public void setTimeoutSeconds(int v) { timeoutSeconds = v; }
    public String getResponseArrayPointer() { return responseArrayPointer; }
    public void setResponseArrayPointer(String v) { responseArrayPointer = v; }
    public String getRateValuePointer() { return rateValuePointer; }
    public void setRateValuePointer(String v) { rateValuePointer = v; }
    public String getRateDatePointer() { return rateDatePointer; }
    public void setRateDatePointer(String v) { rateDatePointer = v; }
    public String getRateDateFormat() { return rateDateFormat; }
    public void setRateDateFormat(String v) { rateDateFormat = v; }
    public String getFixingResponseArrayPointer() { return fixingResponseArrayPointer; }
    public void setFixingResponseArrayPointer(String v) { fixingResponseArrayPointer = v; }
    public String getFixingRateValuePointer() { return fixingRateValuePointer; }
    public void setFixingRateValuePointer(String v) { fixingRateValuePointer = v; }
    public String getFixingRateDatePointer() { return fixingRateDatePointer; }
    public void setFixingRateDatePointer(String v) { fixingRateDatePointer = v; }
    public String getFixingRateDateFormat() { return fixingRateDateFormat; }
    public void setFixingRateDateFormat(String v) { fixingRateDateFormat = v; }
    public String getFundingResponseArrayPointer() { return fundingResponseArrayPointer; }
    public void setFundingResponseArrayPointer(String v) { fundingResponseArrayPointer = v; }
    public String getFundingRateValuePointer() { return fundingRateValuePointer; }
    public void setFundingRateValuePointer(String v) { fundingRateValuePointer = v; }
    public String getFundingRateDatePointer() { return fundingRateDatePointer; }
    public void setFundingRateDatePointer(String v) { fundingRateDatePointer = v; }
    public String getFundingRateDateFormat() { return fundingRateDateFormat; }
    public void setFundingRateDateFormat(String v) { fundingRateDateFormat = v; }
    public Map<String, Entity> getEntities() { return entities; }
    public void setEntities(Map<String, Entity> v) { entities = v; }
}
