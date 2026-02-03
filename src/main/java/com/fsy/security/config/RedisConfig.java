package com.fsy.security.config;

import com.fsy.security.serializer.FastJsonRedisSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

/**
 * @Description Redis 配置类
 * @Author fsy
 * @Date 2024/6/26 17:26
 */

@Configuration
public class RedisConfig {

      @Bean
      @SuppressWarnings(value = {"unchecked", "rawtypes"})
      public RedisTemplate<Object, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
            RedisTemplate<Object, Object> redisTemplate = new RedisTemplate<>();
            redisTemplate.setConnectionFactory(connectionFactory);

            FastJsonRedisSerializer serializer = new FastJsonRedisSerializer(Object.class);
            // 使用StringRedisSerializer来序列化和反序列化redis的key值
            redisTemplate.setKeySerializer(new StringRedisSerializer());
            redisTemplate.setValueSerializer(serializer);

            // Hash的key也采用StringRedisSerializer的序列化方式
            redisTemplate.setHashKeySerializer(new StringRedisSerializer());
            redisTemplate.setHashValueSerializer(serializer);

            redisTemplate.afterPropertiesSet();

            return redisTemplate;
      }
}