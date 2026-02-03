package com.fsy.security.utils;

import lombok.SneakyThrows;

import javax.servlet.http.HttpServletResponse;

/**
 * @Description Web 工具类
 * @Author fsy
 * @Date 2024/6/26 9:58
 */

public class WebUtil {
      /**
       * 将字符串渲染到客户端
       *
       * @param response 渲染对象
       * @param string 待渲染的字符串
       */
      @SneakyThrows
      public static void renderString(HttpServletResponse response, String string) {
            response.setStatus(200);
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            response.getWriter().print(string);
      }
}