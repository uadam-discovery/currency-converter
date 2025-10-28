package adam.ujvari.currency.provider;

import adam.ujvari.currency.domain.CurrencyPair;
import adam.ujvari.currency.domain.ExchangeRate;

import java.util.Optional;

public interface ExchangeRateProvider {

    Optional<ExchangeRate> getExchangeRate(CurrencyPair pair);
}
