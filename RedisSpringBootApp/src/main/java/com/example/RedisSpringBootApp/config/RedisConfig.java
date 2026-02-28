package com.example.RedisSpringBootApp.config;


import com.example.RedisSpringBootApp.model.Country;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.jedis.JedisConnection;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;

@Configuration
public class RedisConfig {

    //JedisConnectionFactory

    @Bean
    public JedisConnectionFactory jedisConnection(){

        JedisConnectionFactory jedis=new JedisConnectionFactory();

        //redis server config
        //jedis.setPort(452344);
        return jedis;

    }

    @Bean
    public RedisTemplate<String, Country>redisTemplate(){
        RedisTemplate <String ,Country>redisTemplate=new RedisTemplate<>();
        redisTemplate.setConnectionFactory(jedisConnection());
        return  redisTemplate;

    }



}
