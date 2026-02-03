package com.fsy.security.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fsy.security.pojo.entity.Menu;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface MenuMapper extends BaseMapper<Menu> {

    @Select("SELECT DISTINCT\n" +
            "\tm.`perms` \n" +
            "FROM\n" +
            "\tsys_user_role ur\n" +
            "\tLEFT JOIN `sys_role` r ON ur.`role_id` = r.`id`\n" +
            "\tLEFT JOIN `sys_role_menu` rm ON ur.`role_id` = rm.`role_id`\n" +
            "\tLEFT JOIN `sys_menu` m ON m.`id` = rm.`menu_id` \n" +
            "WHERE\n" +
            "\tuser_id = #{userid} \n" +
            "\tAND r.`status` = 0 \n" +
            "\tAND m.`status` = 0")
    List<String> selectPermsByUserId(Long userid);
}
