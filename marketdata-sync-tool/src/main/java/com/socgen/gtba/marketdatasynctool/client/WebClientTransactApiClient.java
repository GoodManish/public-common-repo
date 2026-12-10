package com.socgen.gtba.marketdatasynctool.client;

import com.socgen.gtba.marketdatasynctool.config.TransactProperties;
import com.socgen.gtba.marketdatasynctool.model.BasicInterestUpdate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class WebClientTransactApiClient implements TransactApiClient {
    private final WebClient client;
    private final TransactProperties properties;
    public WebClientTransactApiClient(@Qualifier("transactWebClient") WebClient client, TransactProperties properties) {
        this.client = client; this.properties = properties;
    }
    @Override
    public void updateBasicInterest(String id, BasicInterestUpdate update) {
        client.put().uri(properties.getUpdateBasicInterestPath(), id)
                .bodyValue(update).retrieve().toBodilessEntity().block();
    }
}
