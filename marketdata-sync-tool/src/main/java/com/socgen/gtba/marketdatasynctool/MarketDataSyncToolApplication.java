package com.socgen.gtba.marketdatasynctool;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;
import com.socgen.gtba.marketdatasynctool.config.MarketDataProperties;
import com.socgen.gtba.marketdatasynctool.config.TransactProperties;

@SpringBootApplication
@EnableScheduling
@EnableConfigurationProperties({MarketDataProperties.class, TransactProperties.class})
public class MarketDataSyncToolApplication {
    public static void main(String[] args) {
        SpringApplication.run(MarketDataSyncToolApplication.class, args);
    }
}
