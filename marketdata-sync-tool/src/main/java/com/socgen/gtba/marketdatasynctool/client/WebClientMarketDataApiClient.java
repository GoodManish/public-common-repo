package com.socgen.gtba.marketdatasynctool.client;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class WebClientMarketDataApiClient implements MarketDataApiClient {
    private final WebClient client;
    public WebClientMarketDataApiClient(@Qualifier("marketDataWebClient") WebClient client) { this.client = client; }

    @Override
    public JsonNode get(String path, Map<String, String> queryParameters) {
        return client.get().uri(uri -> {
            uri.path(path);
            queryParameters.forEach(uri::queryParam);
            return uri.build();
        }).retrieve().bodyToMono(JsonNode.class).block();
    }
}
