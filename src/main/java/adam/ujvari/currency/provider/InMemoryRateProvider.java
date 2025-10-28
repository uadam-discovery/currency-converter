package adam.ujvari.currency.provider;

import adam.ujvari.currency.domain.CurrencyPair;
import adam.ujvari.currency.domain.ExchangeRate;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryRateProvider implements ExchangeRateProvider {

    private final Map<CurrencyPair, ExchangeRate> store = new ConcurrentHashMap<>();

    public void put(CurrencyPair pair, BigDecimal rate) {
        store.put(pair, new ExchangeRate(pair, rate, Instant.now()));
        store.put(pair.inverse(), new ExchangeRate(pair.inverse(), BigDecimal.ONE.divide(rate, 12, java.math.RoundingMode.HALF_EVEN), Instant.now()));
    }

    @Override
    public Optional<ExchangeRate> getExchangeRate(CurrencyPair pair) {
        return Optional.ofNullable(store.get(pair));
    }
}
