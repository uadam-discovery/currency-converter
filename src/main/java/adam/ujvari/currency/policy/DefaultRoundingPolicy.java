package adam.ujvari.currency.policy;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;

@Component
@ConditionalOnMissingBean(RoundingPolicy.class)
public final class DefaultRoundingPolicy implements RoundingPolicy {

    private final RoundingMode mode;

    public DefaultRoundingPolicy() {
        this(RoundingMode.HALF_EVEN);
    }

    public DefaultRoundingPolicy(RoundingMode mode) {
        this.mode = mode;
    }

    @Override
    public BigDecimal round(BigDecimal amount, Currency currency) {
        int scale = Math.max(0, currency.getDefaultFractionDigits());
        return amount.setScale(scale, mode);
    }
}
