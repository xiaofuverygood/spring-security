package com.fsy.security;

import com.fsy.security.dao.MenuMapper;
import com.fsy.security.dao.UserMapper;
import com.fsy.security.pojo.entity.User;
import com.fsy.security.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import lombok.SneakyThrows;
import net.sf.jsqlparser.expression.LongValue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

/**
 * @Description 测试类
 * @Author fsy
 * @Date 2024/6/27 13:29
 */
@SpringBootTest
public class SecurityTest {

      @Autowired
      private UserMapper userMapper;

      @Autowired
      private MenuMapper menuMapper;

      @Autowired
      private PasswordEncoder passwordEncoder;

      @Test
      public void testUserMapper() {
            List<User> users = userMapper.selectList(null);
            users.forEach(s -> System.out.println(s.toString()));
      }

      @Test
      public void testPasswordEncoder() {
            String encode = passwordEncoder.encode("123");
            System.out.println(encode);
            // String encode1 = passwordEncoder.encode("1234");

            // $2a$10$CyMIZ6QViiF/VHQJ8fF8AecEI.8YHjWBNr3yWUlOP9qskmQ.U55gu
            // $2a$10$Al422z/z7vv20KYdoLGAK.M7EfTX8ESCgnSg8RdoT3tsCJx6QVs4y
            // boolean matches = passwordEncoder.matches("1234", "$2a$10$CyMIZ6QViiF/VHQJ8fF8AecEI.8YHjWBNr3yWUlOP9qskmQ.U55gu");
            // boolean matches1 = passwordEncoder.matches("1234", "$2a$10$Al422z/z7vv20KYdoLGAK.M7EfTX8ESCgnSg8RdoT3tsCJx6QVs4y");
            // System.out.println(matches1 + "-" + matches);
      }

      @Test
      @SneakyThrows
      public void testJwt() {
            String jwt = JwtUtil.createJWT("123");
            Claims claims = JwtUtil.parseJWT(jwt);
            String subject = claims.getSubject();

            System.out.println(jwt);
            System.out.println(subject);
      }

      @Test
      public void testGetMenu() {
            List<String> strings = menuMapper.selectPermsByUserId(1L);

            System.out.println();
      }
}
