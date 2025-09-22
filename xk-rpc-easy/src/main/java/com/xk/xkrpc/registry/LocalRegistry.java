package com.xk.xkrpc.registry;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 本地服务注册器
 */
public class LocalRegistry {

    /**
     * 本地服务存储容器
     */
    private static final Map<String, Class<?>> serviceMap = new ConcurrentHashMap<>();

    /**
     * 注册服务
     * @param serviceName
     * @param serviceClass
     */
    public static void register(String serviceName, Class<?> serviceClass) {
        serviceMap.put(serviceName, serviceClass);
    }

    /**
     * 删除服务
     * @param serviceName
     */
    public static void delete(String serviceName) {
        serviceMap.remove(serviceName);
    }

    /**
     * 获取服务
     * @param serviceName
     * @return
     */
    public static Class<?> getService(String serviceName) {
        return serviceMap.get(serviceName);
    }
}
