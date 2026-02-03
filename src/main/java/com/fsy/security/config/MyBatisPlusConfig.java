package com.fsy.security.config;

import com.baomidou.mybatisplus.extension.plugins.PaginationInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Description Mybatis plus 配置类
 * @Author fsy
 * @Date 2023/6/26 12:55
 */
@Configuration
@MapperScan("com.fsy.**.dao")
public class MyBatisPlusConfig {

        @Bean
        public PaginationInterceptor paginationInterceptor(){
            return new PaginationInterceptor();
        }
}