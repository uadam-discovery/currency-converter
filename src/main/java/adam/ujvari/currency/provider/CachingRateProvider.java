package adam.ujvari.currency.provider;

import adam.ujvari.currency.domain.CurrencyPair;
import adam.ujvari.currency.domain.ExchangeRate;
import lombok.Value;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Value
public class CachingRateProvider implements ExchangeRateProvider {

    ExchangeRateProvider delegate;
    Duration ttl;
    Map<CurrencyPair, ExchangeRate> cache = new ConcurrentHashMap<>();

    @Override
    public Optional<ExchangeRate> getExchangeRate(CurrencyPair pair) {
        ExchangeRate cached = cache.get(pair);
        if (cached != null && cached.asOf().isAfter(Instant.now().minus(ttl))) {
            return Optional.of(cached);
        }
        Optional<ExchangeRate> fresh = delegate.getExchangeRate(pair);
        fresh.ifPresent(r -> cache.put(pair, r));
        return fresh;
    }

}
