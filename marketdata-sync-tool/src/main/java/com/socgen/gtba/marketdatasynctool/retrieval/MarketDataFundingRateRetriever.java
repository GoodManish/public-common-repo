package com.socgen.gtba.marketdatasynctool.retrieval;

import com.fasterxml.jackson.databind.JsonNode;
import com.socgen.gtba.marketdatasynctool.client.MarketDataApiClient;
import com.socgen.gtba.marketdatasynctool.config.MarketDataProperties;
import com.socgen.gtba.marketdatasynctool.mapper.FundingRateResponseMapper;
import com.socgen.gtba.marketdatasynctool.model.MarketRate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class MarketDataFundingRateRetriever implements FundingRateRetriever {
    private final MarketDataApiClient client;
    private final MarketDataProperties properties;
    private final FundingRateResponseMapper mapper;

    public MarketDataFundingRateRetriever(MarketDataApiClient client, MarketDataProperties properties,
            FundingRateResponseMapper mapper) {
        this.client = client; this.properties = properties; this.mapper = mapper;
    }

    @Override
    public List<MarketRate> retrieve() {
        List<MarketRate> result = new ArrayList<>();
        properties.getEntities().forEach((entityName, entity) ->
            entity.getFundingRates().forEach((name, config) -> {
                Map<String, String> params = new LinkedHashMap<>(config.getRequestParameters());
                params.putIfAbsent("currency", config.getCurrency());
                params.putIfAbsent("refset", config.getRefset());
                if (config.getMnemonic() != null) params.putIfAbsent("mnemonic", config.getMnemonic());
                if (config.getCurveId() != null) params.putIfAbsent("curveId", String.valueOf(config.getCurveId()));
                JsonNode response = client.get(properties.getFundingPath(), params);
                result.addAll(mapper.map(response, entityName, name, config.getCurrency(),
                        config.getTransactRateIndex(), config.getMnemonic()));
            }));
        return result;
    }
}
