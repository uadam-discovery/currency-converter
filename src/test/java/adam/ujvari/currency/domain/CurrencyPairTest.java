package adam.ujvari.currency.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Currency;
import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CurrencyPairTest {

    private static final Currency EUR = Currency.getInstance("EUR");
    private static final Currency USD = Currency.getInstance("USD");
    private static final Currency HUF = Currency.getInstance("HUF");

    @Test
    @DisplayName("Constructs with distinct non-null currencies")
    void constructsWithValidCurrencies() {
        // Given
        CurrencyPair pair = new CurrencyPair(EUR, USD);

        // When & Then
        assertThat(pair)
                .isNotNull()
                .extracting(CurrencyPair::from, CurrencyPair::to)
                .containsExactly(EUR, USD);
    }

    @Test
    @DisplayName("Factory method of() creates equivalent pair")
    void factoryCreatesEquivalentPair() {
        // Given
        CurrencyPair p1 = new CurrencyPair(EUR, USD);

        // When
        CurrencyPair p2 = CurrencyPair.of(EUR, USD);

        // Then
        assertThat(p1).isEqualTo(p2);
    }

    @Test
    @DisplayName("Rejects same from and to")
    void rejectsSameCurrency() {
        // Given, When & Then
        assertThatThrownBy(() -> new CurrencyPair(HUF, HUF))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("from == to");
    }

    @Test
    @DisplayName("Null from is rejected")
    void nullFromRejected() {
        // Given, When & Then
        assertThatThrownBy(() -> new CurrencyPair(null, HUF))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("from");
    }

    @Test
    @DisplayName("Null to is rejected")
    void nullToRejected() {
        // Given, When & Then
        assertThatThrownBy(() -> new CurrencyPair(HUF, null))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("to");
    }

    @Test
    @DisplayName("inverse() swaps from and to; double inverse returns original")
    void inverseSwapsAndIsInvolutive() {
        // Given
        CurrencyPair original = new CurrencyPair(USD, EUR);

        // When
        CurrencyPair inverse = original.inverse();
        CurrencyPair inverseOfInverse = inverse.inverse();

        // Then
        assertThat(inverse)
                .isNotNull()
                .extracting(CurrencyPair::from, CurrencyPair::to)
                .containsExactly(EUR, USD);
        assertThat(inverseOfInverse)
                .isNotNull()
                .extracting(CurrencyPair::from, CurrencyPair::to)
                .containsExactly(USD, EUR);
    }

    @Test
    @DisplayName("Equals and hashCode respect order and value")
    void equalsAndHashCode() {
        CurrencyPair eurUsd1 = new CurrencyPair(EUR, USD);
        CurrencyPair eurUsd2 = new CurrencyPair(EUR, USD);
        CurrencyPair usdEur = new CurrencyPair(USD, EUR);
        CurrencyPair eurHuf = new CurrencyPair(EUR, HUF);

        // same pair equals/hash
        assertThat(eurUsd1)
                .isEqualTo(eurUsd2)
                .extracting(Objects::hashCode)
                .isEqualTo(eurUsd2.hashCode());

        // different order is NOT equal
        assertThat(eurUsd1)
                .isNotEqualTo(usdEur);

        // different to is NOT equal
        assertThat(eurUsd1)
                .isNotEqualTo(eurHuf);

        // equals is reflexive, symmetric, transitive
        assertThat(eurUsd1)
                .isEqualTo(eurUsd1); // reflexive
        assertThat(eurUsd1.equals(eurUsd2) && eurUsd2.equals(eurUsd1))
                .isTrue(); // symmetric

        // transitive
        CurrencyPair eurUsd3 = CurrencyPair.of(EUR, USD);
        assertThat(eurUsd1.equals(eurUsd2) && eurUsd2.equals(eurUsd3) && eurUsd1.equals(eurUsd3))
                .isTrue();
    }
}