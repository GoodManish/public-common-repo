package com.socgen.gtba.marketdatasynctool.service;

import com.socgen.gtba.marketdatasynctool.model.MarketRate;
import com.socgen.gtba.marketdatasynctool.retrieval.FundingRateRetriever;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FundingRateService {
    private final FundingRateRetriever retriever;
    private final TransactRateUpdateService updater;
    public FundingRateService(FundingRateRetriever retriever, TransactRateUpdateService updater) {
        this.retriever = retriever; this.updater = updater;
    }
    public void synchronize() {
        List<MarketRate> rates = retriever.retrieve();
        updater.update(rates);
    }
}
