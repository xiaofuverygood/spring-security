package com.fsy.security.service.impl;

import com.fsy.security.component.RedisCache;
import com.fsy.security.pojo.LoginUser;
import com.fsy.security.pojo.entity.User;
import com.fsy.security.service.LoginService;
import com.fsy.security.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @Description TODO
 * @Author fsy
 * @Date 2024/6/27 15:11
 */

@Service
@RequiredArgsConstructor
public class loginServiceImpl implements LoginService {

      private final AuthenticationManager authenticationManager;

      private final RedisCache redisCache;

      @Override
      public Map<String, String> login(User user) {
            // 权限认证
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword());
            Authentication authenticate = authenticationManager.authenticate(authenticationToken);

            // 认证未通过
            if (Objects.isNull(authenticate)) {
                  throw new RuntimeException("登录失败");
            }

            // 认证通过
            LoginUser loginUser = (LoginUser) authenticate.getPrincipal();
            String userId = loginUser.getUser().getId().toString();

            // 将用户信息存入Redis
            redisCache.setCacheObject("login:" + userId, loginUser);

            return new HashMap<String, String>() {{
                  put("token", JwtUtil.createJWT(userId));
            }};
      }

      @Override
      public boolean logout() {
            //获取SecurityContextHolder中的用户id
            UsernamePasswordAuthenticationToken authentication = (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
            LoginUser loginUser = (LoginUser) authentication.getPrincipal();
            String userId = loginUser.getUser().getId().toString();

            // 删除Redis中的值
            return redisCache.deleteObject("login:" + userId);
      }
}
