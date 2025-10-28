package adam.ujvari.currency.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

public record ExchangeRate(CurrencyPair pair, BigDecimal rate, Instant asOf) {

    public ExchangeRate(CurrencyPair pair, BigDecimal rate, Instant asOf) {
        this.pair = Objects.requireNonNull(pair, "pair");
        this.rate = Objects.requireNonNull(rate, "rate");
        this.asOf = Objects.requireNonNull(asOf, "asOf");
        if (rate.signum() <= 0) throw new IllegalArgumentException("rate must be > 0");
    }
}
