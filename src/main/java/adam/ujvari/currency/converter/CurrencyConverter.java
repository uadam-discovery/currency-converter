package adam.ujvari.currency.converter;


import adam.ujvari.currency.domain.Money;

import java.util.Currency;

public interface CurrencyConverter {

    Money convert(Money money, Currency targetCurrency);
}
