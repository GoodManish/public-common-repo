package com.socgen.gtba.marketdatasynctool.retrieval;

import com.socgen.gtba.marketdatasynctool.model.MarketRate;
import java.util.List;

/** Retrieves fixing rates only. Independent of the funding retrieval contract. */
public interface FixingRateRetriever {
    List<MarketRate> retrieve();
}
