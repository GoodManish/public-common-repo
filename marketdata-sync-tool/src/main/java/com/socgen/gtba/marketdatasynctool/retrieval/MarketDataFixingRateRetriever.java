package com.socgen.gtba.marketdatasynctool.retrieval;

import com.fasterxml.jackson.databind.JsonNode;
import com.socgen.gtba.marketdatasynctool.client.MarketDataApiClient;
import com.socgen.gtba.marketdatasynctool.config.MarketDataProperties;
import com.socgen.gtba.marketdatasynctool.mapper.FixingRateResponseMapper;
import com.socgen.gtba.marketdatasynctool.model.MarketRate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class MarketDataFixingRateRetriever implements FixingRateRetriever {
    private final MarketDataApiClient client;
    private final MarketDataProperties properties;
    private final FixingRateResponseMapper mapper;

    public MarketDataFixingRateRetriever(MarketDataApiClient client, MarketDataProperties properties,
            FixingRateResponseMapper mapper) {
        this.client = client; this.properties = properties; this.mapper = mapper;
    }

    @Override
    public List<MarketRate> retrieve() {
        List<MarketRate> result = new ArrayList<>();
        properties.getEntities().forEach((entityName, entity) ->
            entity.getFixingRates().forEach((name, config) ->
                config.getTenorMappings().forEach((tenor, curveId) -> {
                    Map<String, String> params = new LinkedHashMap<>(config.getRequestParameters());
                    params.putIfAbsent("currency", config.getCurrency());
                    params.putIfAbsent("index", config.getIndex());
                    params.putIfAbsent("refset", config.getRefset());
                    params.putIfAbsent("tenor", tenor);
                    params.putIfAbsent("curveId", String.valueOf(curveId));
                    JsonNode response = client.get(properties.getFixingPath(), params);
                    result.addAll(mapper.map(response, entityName, name + "_" + tenor,
                            config.getCurrency(), config.getTransactRateIndex(), name + ":" + tenor));
                })));
        return result;
    }
}
