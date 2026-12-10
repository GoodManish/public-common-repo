# Market Data Sync Tool

Java 11 / Spring Boot 2.7 reference implementation for retrieving fixing and funding rates from separate market-data endpoints and updating Temenos Transact `BASIC.INTEREST`.

## Design

* `MarketDataSyncJob` invokes fixing and funding independently. Failure in one does not prevent the other from running.
* `FixingRateService` and `FundingRateService` are separate orchestration services.
* `FixingRateRetriever` / `FundingRateRetriever` are separate interfaces with independent implementations and request-parameter construction.
* `FixingRateResponseMapper` / `FundingRateResponseMapper` are separate response mappers. They currently share only low-level JSON conversion in `RateResponseMapperSupport`.
* Both flows use the same `MarketDataApiClient` and OAuth-enabled WebClient today. Each supplies its own configured path and query parameters. The default fixing and funding paths are currently the same (`/interestrates/fixings`), but can be changed independently using `MARKETDATA_API_FIXING_PATH` and `MARKETDATA_API_FUNDING_PATH`.
* Fixing and funding response JSON pointers and date formats are configured separately, even though their defaults are currently identical.
* `TransactRateUpdateService` and `TransactApiClient` are shared because both flows update the same Transact `BASIC.INTEREST` resource.
* `BasicInterestIdFactory` builds the Transact ID as `<transactRateIndex><currency><yyyyMMdd>`.

This separation means a future funding endpoint, request DTO, authentication scope, response schema or mapping rule can be introduced within the funding package/classes without changing the fixing flow. Shared transport/authentication remains reusable; if the APIs later require different OAuth scopes or credentials, introduce separate WebClient beans while retaining the two flow-specific client/retriever interfaces.

## Important items to confirm before production

1. The screenshots do not include either Market Data API response body or Swagger schema. Therefore response JSON pointers (`response-array-pointer`, `rate-value-pointer`, `rate-date-pointer`) are configurable placeholders. Set them to the real payload structure.
2. For now both endpoint properties default to `/interestrates/fixings`, as requested. They are independently configurable. Confirm the funding path and its required query parameters when that API contract is final; mnemonic, currency, refset and curve ID are currently passed as query parameters.
3. **Do not use the Market Data `curveId` as the first component of the Transact ID unless the business mapping explicitly confirms that they are identical.** Configure `transact-rate-index` separately for every rate definition. This is required because the screenshot's BASIC.INTEREST IDs have a numeric prefix, but the screenshot does not prove that the prefix equals the Market Data curve ID.
4. Confirm Transact's update payload. This example sends `{"interestRate": <value>}` because the screenshot shows an interest-rate field but not the API request schema. Adjust `BasicInterestUpdate` if Transact requires additional fields or a different property name.
5. Confirm whether `BASIC.INTEREST` IDs are unique across business entities. If not, include the entity/refset dimension in the target key only if the Transact API supports it; do not silently overwrite one entity's rate with another.
6. The screenshots show both `/forex-rate-fixings` and `/interestrates/fixings`. This sample defaults both fixing and funding paths to `/interestrates/fixings` per the current assumption. Confirm the actual endpoint contract before production.
7. Add idempotency/audit persistence and operational alerting before production. This sample logs outcomes but does not persist a run ledger.

## Run

Set required environment variables (credentials must come from a secret store, not source control), then run:

```bash
mvn clean package
java -jar target/marketdata-sync-tool-1.0.0.jar
```

Set `MARKETDATA_JOB_CRON` to a valid Spring cron expression, for example `0 0 7 * * MON-FRI`, and `MARKETDATA_JOB_ZONE=Europe/Paris` or `UTC` as required. A blank cron disables scheduling in normal Spring scheduling configuration; if your Spring version rejects a blank cron, set a valid schedule or use a property condition to disable the job in non-job environments.

## Authentication

The Market Data WebClient uses Spring Security's reactive OAuth2 client-credentials flow and attaches the `marketdata` registration's bearer token. It reads the SG Connect token URI, client ID, secret and the first two configured scopes. If your registration has more scopes, extend the small scope-loading block in `HttpClientConfiguration`.

The Transact WebClient sends the `credentials` header as `username/password`, matching the visible pattern in your existing Transact client screenshot. Confirm this is the gateway's required format before production; do not switch it to HTTP Basic unless the Transact API contract requires that.

## Retry

The screenshots show a shared retry/backoff base class. This compact reference project does not duplicate your exact custom retry implementation because the screenshots do not show enough of its complete semantics. Add retry at the HTTP-client boundary for transient network errors, 429 and 5xx only; do not retry 4xx validation/authentication errors. For Transact PUT, confirm the operation is idempotent before enabling retries.
