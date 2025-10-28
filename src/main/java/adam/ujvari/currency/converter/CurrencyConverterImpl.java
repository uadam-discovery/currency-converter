package adam.ujvari.currency.converter;

import adam.ujvari.currency.domain.CurrencyPair;
import adam.ujvari.currency.domain.ExchangeRate;
import adam.ujvari.currency.domain.Money;
import adam.ujvari.currency.policy.RoundingPolicy;
import adam.ujvari.currency.provider.ExchangeRateProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public final class CurrencyConverterImpl implements CurrencyConverter {

    private final ExchangeRateProvider rateProvider;
    private final RoundingPolicy roundingPolicy;

    @Override
    public Money convert(Money source, Currency targetCurrency) {
        if (source.currency().equals(targetCurrency)) return source;
        CurrencyPair pair = CurrencyPair.of(source.currency(), targetCurrency);

        Optional<ExchangeRate> maybe = rateProvider.getExchangeRate(pair);
        ExchangeRate rate = maybe.orElseThrow(() ->
                new RateNotFoundException("No rate for " + pair));

        BigDecimal raw = source.amount().multiply(rate.rate());
        BigDecimal rounded = roundingPolicy.round(raw, targetCurrency);
        return new Money(rounded, targetCurrency);
    }
}
