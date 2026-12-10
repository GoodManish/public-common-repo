package com.socgen.gtba.marketdatasynctool.mapper;

import com.fasterxml.jackson.databind.JsonNode;
import com.socgen.gtba.marketdatasynctool.config.MarketDataProperties;
import com.socgen.gtba.marketdatasynctool.model.MarketRate;
import com.socgen.gtba.marketdatasynctool.model.RateType;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class FundingRateResponseMapper {
    private final MarketDataProperties properties;
    public FundingRateResponseMapper(MarketDataProperties properties) { this.properties = properties; }

    public List<MarketRate> map(JsonNode response, String entity, String rateName, String currency,
            String transactRateIndex, String sourceIdentifier) {
        return RateResponseMapperSupport.map(response, properties.getFundingResponseArrayPointer(),
                properties.getFundingRateValuePointer(), properties.getFundingRateDatePointer(),
                properties.getFundingRateDateFormat(), RateType.FUNDING, entity, rateName, currency,
                transactRateIndex, sourceIdentifier);
    }
}
