package com.fsy.security.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fsy.security.pojo.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @Description TODO
 * @Author fsy
 * @Date 2024/6/26 15:56
 */

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LoginUser implements UserDetails {

      private User user;

      private List<String> permissions;

      /** 权限信息 */
      @JSONField(serialize = false) // 序列化时忽略
      private List<SimpleGrantedAuthority> authorities;

      public LoginUser(User user, List<String> permissions) {
            this.user = user;
            this.permissions = permissions;
      }

      @Override
      public Collection<? extends GrantedAuthority> getAuthorities() {
            // permissions中的String封装成SimpleGrantedAuthority
            return Optional.ofNullable(authorities)
                    .orElseGet(() -> {
                          authorities = permissions.stream()
                                  .map(SimpleGrantedAuthority::new)
                                  .collect(Collectors.toList());
                          return authorities;
                    });
      }

      /**
       * 获取用户名密码
       * @return
       */
      @Override
      public String getPassword() {
            return user.getPassword();
      }

      /**
       * 获取用户名
       * @return
       */
      @Override
      public String getUsername() {
            return user.getUserName();
      }

      /**
       * 判断是没否过期
       * @return
       */
      @Override
      public boolean isAccountNonExpired() {
            return true;
      }

      @Override
      public boolean isAccountNonLocked() {
            return true;
      }

      /**
       * 是否没有超时
       * @return
       */
      @Override
      public boolean isCredentialsNonExpired() {
            return true;
      }

      /**
       * 是否可用
       * @return
       */
      @Override
      public boolean isEnabled() {
            return true;
      }
}
