package com.socgen.gtba.marketdatasynctool.config;

import java.time.Duration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;\nimport org.springframework.security.oauth2.client.registration.ClientRegistration;\nimport org.springframework.security.oauth2.client.registration.InMemoryReactiveClientRegistrationRepository;\nimport org.springframework.security.oauth2.client.InMemoryReactiveOAuth2AuthorizedClientService;\nimport org.springframework.security.oauth2.client.ReactiveOAuth2AuthorizedClientManager;\nimport org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;\nimport org.springframework.security.oauth2.client.AuthorizedClientServiceReactiveOAuth2AuthorizedClientManager;\nimport org.springframework.security.oauth2.client.web.reactive.function.client.ServerOAuth2AuthorizedClientExchangeFilterFunction;\nimport org.springframework.security.oauth2.core.AuthorizationGrantType;\nimport org.springframework.security.oauth2.core.ClientAuthenticationMethod;\nimport org.springframework.core.env.Environment;\nimport java.util.HashSet;
import reactor.netty.http.client.HttpClient;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;

@Configuration
public class HttpClientConfiguration {
    @Bean("marketDataWebClient")
    public WebClient marketDataWebClient(WebClient.Builder builder, MarketDataProperties p) {
        HttpClient http = HttpClient.create().responseTimeout(Duration.ofSeconds(p.getTimeoutSeconds()));
        return builder.baseUrl(p.getBaseUrl()).defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .clientConnector(new ReactorClientHttpConnector(http)).build();
    }

    @Bean("transactWebClient")
    public WebClient transactWebClient(WebClient.Builder builder, TransactProperties p) {
        HttpClient http = HttpClient.create().responseTimeout(Duration.ofSeconds(p.getTimeoutSeconds()));
        String credentials = p.getUsername() + "/" + p.getPassword();
        return builder.baseUrl(p.getBaseUrl())
                .defaultHeader("credentials", credentials)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .clientConnector(new ReactorClientHttpConnector(http)).build();
    }
}
