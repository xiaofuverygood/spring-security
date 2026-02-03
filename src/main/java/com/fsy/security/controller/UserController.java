package com.fsy.security.controller;

import com.fsy.security.pojo.result.ResponseResult;
import com.fsy.security.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Description Spring security demo
 * @Author fsy
 * @Date 2024/6/25 10:15
 */

@RequestMapping("/user")
@RequiredArgsConstructor
@RestController
@Slf4j
public class UserController {

      private final UserService userService;

      @PreAuthorize("hasAuthority('system:user:get-user')")
      @GetMapping("/get-user/{id}")
      public ResponseResult getUserById(@PathVariable("id") Integer id) {
            return new ResponseResult(200, "成功", userService.getUserById(id));
      }
}