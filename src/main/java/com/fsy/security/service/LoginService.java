package com.fsy.security.service;

import com.fsy.security.pojo.entity.User;

import java.util.Map;

/**
 * @Description TODO
 * @Author fsy
 * @Date 2024/6/27 15:11
 */

public interface LoginService {

      /**
       * 登录接口
       * @param user
       */
      Map<String, String> login(User user);

      /**
       * 注销接口
       * @return
       */
      boolean logout();
}
