package adam.ujvari.currency.policy;

import java.math.BigDecimal;
import java.util.Currency;

public interface RoundingPolicy {

    BigDecimal round(BigDecimal amount, Currency currency);
}
