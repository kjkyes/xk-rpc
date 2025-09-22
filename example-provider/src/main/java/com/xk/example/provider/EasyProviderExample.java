package com.xk.example.provider;

import com.xk.common.service.UserService;
import com.xk.xkrpc.registry.LocalRegistry;
import com.xk.xkrpc.server.HttpServer;
import com.xk.xkrpc.server.VertxHttpServer;

/**
 * 简易服务提供者示例
 */
public class EasyProviderExample {
    public static void main(String[] args) {
        // 注册服务
        LocalRegistry.register(UserService.class.getName(), UserServiceImpl.class);
        
        // 启动服务
        HttpServer server = new VertxHttpServer();
        server.doStart(8080);
    }
}
