package com.xk.example.consumer;

import com.xk.common.module.User;
import com.xk.common.service.UserService;
import com.xk.xkrpc.proxy.ServiceProxyFactory;

/**
 * 简易服务消费者示例
 */
public class EasyConsumerExample {
    public static void main(String[] args) {
        // 静态代理
//        UserService userService = new UserServiceProxy();
        // 通过rpc得到支持远程调用服务提供者的代理对象
        // 动态代理
        UserService userService = ServiceProxyFactory.getProxy(UserService.class);

        User user = new User();
        user.setName("xk");
        User newUser = userService.getUser(user);
        if (newUser != null) {
            System.out.println(newUser.getName());
        } else {
            System.out.println("获取用户失败,用户为空");
        }
    }
}
