package com.xk.example.provider;

import com.xk.common.module.User;
import com.xk.common.service.UserService;

/**
 * 用户接口实现类
 */
public class UserServiceImpl implements UserService {

    /**
     * 获取用户
     *
     * @param user
     * @return
     */
    @Override
    public User getUser(User user) {
        System.out.println("用户的姓名：" + user.getName());
        return user;
    }
}
