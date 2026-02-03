package com.fsy.security.config;

import com.fsy.security.dao.MenuMapper;
import com.fsy.security.filter.JwtAuthenticationTokenFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.annotation.Resource;

/**
 * @Description Security 配置类
 * @Author fsy
 * @Date 2024/6/26 17:26
 */

@Configuration
public class SecurityConfig extends WebSecurityConfigurerAdapter {

      @Resource
      private JwtAuthenticationTokenFilter jwtAuthenticationTokenFilter;

      @Resource
      private AuthenticationEntryPoint authenticationEntryPoint;

      @Resource
      private AccessDeniedHandler accessDeniedHandler;

      @Bean
      public PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
      }

      @Bean
      @Override
      public AuthenticationManager authenticationManagerBean() throws Exception {
            return super.authenticationManagerBean();
      }

      @Override
      protected void configure(HttpSecurity http) throws Exception {
            http
                    // 关闭csrf
                    .csrf().disable()
                    // 不通过Session获取SecurityContext
                    .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                    .and()
                    .authorizeRequests()
                    .antMatchers("/user/get-user/**").permitAll()
                    // 对于登录接口 允许匿名访问（未登录状态也可以访问）
                    .antMatchers("/system/login").anonymous()
                    // 除上面外的所有请求全部需要鉴权认证
                    .anyRequest().authenticated();

            // 配置过滤器
            http.addFilterBefore(jwtAuthenticationTokenFilter, UsernamePasswordAuthenticationFilter.class);

            //配置异常处理器
            http.exceptionHandling()
                    //配置认证失败处理器
                    .authenticationEntryPoint(authenticationEntryPoint)
                    .accessDeniedHandler(accessDeniedHandler);
      }
}
