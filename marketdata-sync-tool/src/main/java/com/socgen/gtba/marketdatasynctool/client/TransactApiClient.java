package com.socgen.gtba.marketdatasynctool.client;

import com.socgen.gtba.marketdatasynctool.model.BasicInterestUpdate;

public interface TransactApiClient {
    void updateBasicInterest(String id, BasicInterestUpdate update);
}
