package adam.ujvari.currency.provider;

import adam.ujvari.currency.domain.CurrencyPair;
import adam.ujvari.currency.domain.ExchangeRate;

import java.util.List;
import java.util.Optional;

public record FallbackRateProvider(List<ExchangeRateProvider> providers) implements ExchangeRateProvider {

    public FallbackRateProvider(List<ExchangeRateProvider> providers) {
        if (providers == null || providers.isEmpty()) throw new IllegalArgumentException("providers required");
        this.providers = List.copyOf(providers);
    }

    @Override
    public Optional<ExchangeRate> getExchangeRate(CurrencyPair pair) {
        for (ExchangeRateProvider p : providers) {
            Optional<ExchangeRate> r = p.getExchangeRate(pair);
            if (r.isPresent()) return r;
        }
        return Optional.empty();
    }

}
