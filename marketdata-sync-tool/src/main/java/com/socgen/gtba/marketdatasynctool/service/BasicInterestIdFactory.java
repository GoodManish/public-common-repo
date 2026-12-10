package com.socgen.gtba.marketdatasynctool.service;

import com.socgen.gtba.marketdatasynctool.config.TransactProperties;
import com.socgen.gtba.marketdatasynctool.model.MarketRate;
import java.time.format.DateTimeFormatter;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class BasicInterestIdFactory {
    private final TransactProperties properties;
    public BasicInterestIdFactory(TransactProperties properties) { this.properties = properties; }

    public String create(MarketRate rate) {
        if (!StringUtils.hasText(rate.getTransactRateIndex()))
            throw new IllegalArgumentException("transactRateIndex must be explicitly configured for " + rate.getType()
                    + "/" + rate.getRateName());
        return rate.getTransactRateIndex() + rate.getCurrency()
                + rate.getRateDate().format(DateTimeFormatter.ofPattern(properties.getIdDateFormat()));
    }
}
