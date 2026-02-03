package com.fsy.security.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.fsy.security.dao.MenuMapper;
import com.fsy.security.dao.UserMapper;
import com.fsy.security.pojo.LoginUser;
import com.fsy.security.pojo.entity.User;
import com.fsy.security.utils.WebUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * @Description 实现UserDetailsService接口
 * @Author fsy
 * @Date 2024/6/26 15:49
 */

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

      private final UserMapper userMapper;

      private final MenuMapper menuMapper;

      @Override
      public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {

            // 查询用户信息
            User user = userMapper.selectOne(Wrappers.<User>lambdaQuery().eq(User::getUserName, userName));

            if (Objects.isNull(user)) {
                  throw new RuntimeException("用户名或密码错误");
            }

            // 查询对应的权限信息
            List<String> permissions = menuMapper.selectPermsByUserId(user.getId());

            // 把数据封装成UserDetails返回
            return new LoginUser(user, permissions);
      }
}
