package com.socgen.gtba.marketdatasynctool.retrieval;

import com.socgen.gtba.marketdatasynctool.model.MarketRate;
import java.util.List;

/** Retrieves funding rates only. Independent of the fixing retrieval contract. */
public interface FundingRateRetriever {
    List<MarketRate> retrieve();
}
