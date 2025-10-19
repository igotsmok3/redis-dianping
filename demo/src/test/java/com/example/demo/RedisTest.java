package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;

@SpringBootTest
public class RedisTest {
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Test
    void testString() {
        redisTemplate.opsForValue().set("name", "mamba");
        Object name = redisTemplate.opsForValue().get("name");
        System.out.println(name);
    }

    @Test
    void testsecString() {
        // 看看连的是哪个 host/port/db
        LettuceConnectionFactory cf = (LettuceConnectionFactory) redisTemplate.getConnectionFactory();
        System.out.println("Redis -> " + cf.getHostName() + ":" + cf.getPort() + ", db=" + cf.getDatabase());
        System.out.println("PING -> " + redisTemplate.getConnectionFactory().getConnection().ping());

        redisTemplate.opsForValue().set("name", "mamba");
        Object name = redisTemplate.opsForValue().get("name");
        System.out.println("READ -> " + name);
    }
}
