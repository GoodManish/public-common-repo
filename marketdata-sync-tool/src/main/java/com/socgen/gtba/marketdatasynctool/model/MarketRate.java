package com.socgen.gtba.marketdatasynctool.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class MarketRate {
    private final RateType type;
    private final String businessEntity;
    private final String rateName;
    private final String currency;
    private final String transactRateIndex;
    private final LocalDate rateDate;
    private final BigDecimal rate;
    private final String sourceIdentifier;

    public MarketRate(RateType type, String businessEntity, String rateName, String currency,
                      String transactRateIndex, LocalDate rateDate, BigDecimal rate, String sourceIdentifier) {
        this.type = type; this.businessEntity = businessEntity; this.rateName = rateName;
        this.currency = currency; this.transactRateIndex = transactRateIndex;
        this.rateDate = rateDate; this.rate = rate; this.sourceIdentifier = sourceIdentifier;
    }
    public RateType getType() { return type; }
    public String getBusinessEntity() { return businessEntity; }
    public String getRateName() { return rateName; }
    public String getCurrency() { return currency; }
    public String getTransactRateIndex() { return transactRateIndex; }
    public LocalDate getRateDate() { return rateDate; }
    public BigDecimal getRate() { return rate; }
    public String getSourceIdentifier() { return sourceIdentifier; }
}
