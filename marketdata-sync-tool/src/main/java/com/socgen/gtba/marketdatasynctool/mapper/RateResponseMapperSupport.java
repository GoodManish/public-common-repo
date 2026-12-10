package com.socgen.gtba.marketdatasynctool.mapper;

import com.fasterxml.jackson.databind.JsonNode;
import com.socgen.gtba.marketdatasynctool.model.MarketRate;
import com.socgen.gtba.marketdatasynctool.model.RateType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/** Shared low-level JSON-to-domain conversion. Flow-specific mappers own the response contract. */
public final class RateResponseMapperSupport {
    private RateResponseMapperSupport() { }

    public static List<MarketRate> map(JsonNode response, String arrayPointer, String ratePointer,
            String datePointer, String dateFormat, RateType type, String entity, String rateName,
            String currency, String transactRateIndex, String sourceIdentifier) {
        JsonNode rows = arrayPointer == null || arrayPointer.isEmpty() ? response : response.at(arrayPointer);
        if (rows == null || rows.isMissingNode() || rows.isNull()) {
            throw new IllegalArgumentException("Response array not found at JSON pointer: " + arrayPointer);
        }
        List<JsonNode> rowList = new ArrayList<>();
        if (rows.isArray()) rows.forEach(rowList::add); else rowList.add(rows);
        List<MarketRate> rates = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateFormat);
        for (JsonNode row : rowList) {
            JsonNode rate = row.at(ratePointer);
            JsonNode date = row.at(datePointer);
            if (rate.isMissingNode() || rate.isNull() || date.isMissingNode() || date.isNull()) {
                throw new IllegalArgumentException("Missing rate/date in response for " + sourceIdentifier);
            }
            rates.add(new MarketRate(type, entity, rateName, currency, transactRateIndex,
                    LocalDate.parse(date.asText(), formatter), new BigDecimal(rate.asText()), sourceIdentifier));
        }
        return rates;
    }
}
