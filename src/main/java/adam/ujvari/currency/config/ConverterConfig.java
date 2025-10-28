package adam.ujvari.currency.config;

import adam.ujvari.currency.provider.CachingRateProvider;
import adam.ujvari.currency.provider.ExchangeRateProvider;
import adam.ujvari.currency.provider.FallbackRateProvider;
import adam.ujvari.currency.provider.InMemoryRateProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.List;

@Configuration
public class ConverterConfig {

    @Bean
    public ExchangeRateProvider exchangeRateProvider() {
        InMemoryRateProvider inMemoryRateProvider = new InMemoryRateProvider();

        return new CachingRateProvider(
                new FallbackRateProvider(List.of(inMemoryRateProvider)),
                Duration.ofSeconds(5L)
        );
    }

}
