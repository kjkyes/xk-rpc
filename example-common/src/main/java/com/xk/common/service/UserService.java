package com.xk.common.service;

import com.xk.common.module.User;

/**
 * 用户服务接口
 */
public interface UserService {
    /**
     * 获取用户
     *
     * @param user
     * @return
     */
    User getUser(User user);
}
