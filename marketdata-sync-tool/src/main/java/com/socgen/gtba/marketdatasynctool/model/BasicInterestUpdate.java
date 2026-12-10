package com.socgen.gtba.marketdatasynctool.model;

import java.math.BigDecimal;

public class BasicInterestUpdate {
    private final BigDecimal interestRate;
    public BasicInterestUpdate(BigDecimal interestRate) { this.interestRate = interestRate; }
    public BigDecimal getInterestRate() { return interestRate; }
}
