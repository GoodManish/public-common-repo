package com.socgen.gtba.marketdatasynctool.service;

import com.socgen.gtba.marketdatasynctool.client.TransactApiClient;
import com.socgen.gtba.marketdatasynctool.model.BasicInterestUpdate;
import com.socgen.gtba.marketdatasynctool.model.MarketRate;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class TransactRateUpdateService {
    private static final Logger log = LoggerFactory.getLogger(TransactRateUpdateService.class);
    private final TransactApiClient transactClient;
    private final BasicInterestIdFactory idFactory;

    public TransactRateUpdateService(TransactApiClient transactClient, BasicInterestIdFactory idFactory) {
        this.transactClient = transactClient; this.idFactory = idFactory;
    }

    public void update(List<MarketRate> rates) {
        for (MarketRate rate : rates) {
            String id = idFactory.create(rate);
            transactClient.updateBasicInterest(id, new BasicInterestUpdate(rate.getRate()));
            log.info("Updated Transact BASIC.INTEREST: type={}, entity={}, rateName={}, id={}, rate={}, date={}",
                    rate.getType(), rate.getBusinessEntity(), rate.getRateName(), id, rate.getRate(), rate.getRateDate());
        }
    }
}
