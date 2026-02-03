package com.fsy.security.controller;

import com.fsy.security.pojo.entity.User;
import com.fsy.security.pojo.result.ResponseResult;
import com.fsy.security.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Description 登录
 * @Author fsy
 * @Date 2024/6/27 15:10
 */

@RequestMapping("/system")
@RestController
@RequiredArgsConstructor
public class LoginController {

      private final LoginService loginService;

      @PostMapping("/login")
      public ResponseResult login(@RequestBody User user) {

            return new ResponseResult(200, "登录成功", loginService.login(user));
      }

      @PostMapping("/logout")
      public ResponseResult logout() {
            return loginService.logout() ? new ResponseResult(200, "注销成功") : new ResponseResult(200, "注销失败");
      }
}