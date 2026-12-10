package com.socgen.gtba.marketdatasynctool.job;

import com.socgen.gtba.marketdatasynctool.service.FixingRateService;
import com.socgen.gtba.marketdatasynctool.service.FundingRateService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MarketDataSyncJob {
    private static final Logger log = LoggerFactory.getLogger(MarketDataSyncJob.class);
    private final FixingRateService fixingRateService;
    private final FundingRateService fundingRateService;

    public MarketDataSyncJob(FixingRateService fixingRateService, FundingRateService fundingRateService) {
        this.fixingRateService = fixingRateService;
        this.fundingRateService = fundingRateService;
    }

    @Scheduled(cron = "${marketdata.job.cron:-}", zone = "${marketdata.job.zone:UTC}")
    public void run() {
        log.info("Starting market-data synchronization job");
        runIndependently("FIXING", fixingRateService::synchronize);
        runIndependently("FUNDING", fundingRateService::synchronize);
        log.info("Market-data synchronization job finished");
    }

    private void runIndependently(String flow, Runnable action) {
        try {
            action.run();
            log.info("{} rate synchronization completed", flow);
        } catch (Exception ex) {
            log.error("{} rate synchronization failed; the other flow will still run", flow, ex);
        }
    }
}
