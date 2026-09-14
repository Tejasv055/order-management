package com.warehouse.product.config;

import com.warehouse.product.dto.ProductResponse;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;

@Configuration
@EnableCaching
public class RedisConfig {

    @Bean
    public RedisCacheManager cacheManager(
        final RedisConnectionFactory connectionFactory) {

        final var productSerializer =
            new JacksonJsonRedisSerializer<>(ProductResponse.class);

        final var cacheConfiguration =
            RedisCacheConfiguration.defaultCacheConfig()
                                   .serializeValuesWith(
                                       RedisSerializationContext.SerializationPair
                                           .fromSerializer(productSerializer)
                                                       );

        return RedisCacheManager.builder(connectionFactory)
                                .cacheDefaults(cacheConfiguration)
                                .build();
    }
}
