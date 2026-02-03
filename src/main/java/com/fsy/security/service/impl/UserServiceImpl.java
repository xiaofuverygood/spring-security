package com.fsy.security.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fsy.security.dao.MenuMapper;
import com.fsy.security.dao.UserMapper;
import com.fsy.security.pojo.entity.User;
import com.fsy.security.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Description TODO
 * @Author fsy
 * @Date 2024/6/26 15:03
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

      private final UserMapper userMapper;

      @Override
      public User getUserById(Integer id) {

            return userMapper.selectById(id);
      }
}