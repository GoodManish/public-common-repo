package com.socgen.gtba.marketdatasynctool.client;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;

public interface MarketDataApiClient {
    JsonNode get(String path, Map<String, String> queryParameters);
}
