package adam.ujvari.currency.domain;

import java.util.Currency;
import java.util.Objects;

/**
 * @param from e.g., EUR in EUR/USD
 * @param to   e.g., USD in EUR/USD
 */
public record CurrencyPair(Currency from, Currency to) {
    public CurrencyPair(Currency from, Currency to) {
        this.from = Objects.requireNonNull(from, "from");
        this.to = Objects.requireNonNull(to, "to");
        if (from.equals(to)) throw new IllegalArgumentException("from == to");
    }

    public static CurrencyPair of(Currency from, Currency to) {
        return new CurrencyPair(from, to);
    }

    public CurrencyPair inverse() {
        return new CurrencyPair(to, from);
    }

    @Override
    public String toString() {
        return from.getCurrencyCode() + "/" + to.getCurrencyCode();
    }

}
