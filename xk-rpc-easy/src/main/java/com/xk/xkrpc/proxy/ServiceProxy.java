package com.xk.xkrpc.proxy;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.xk.xkrpc.model.RpcRequest;
import com.xk.xkrpc.model.RpcResponse;
import com.xk.xkrpc.serializer.JdkSerializer;
import com.xk.xkrpc.serializer.MySerializer;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/**
 * 动态代理
 */
public class ServiceProxy implements InvocationHandler {

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        // 指定序列化器
        MySerializer serializer = new JdkSerializer();
        // 构造请求
        RpcRequest rpcRequest = RpcRequest.builder()
                .serviceName(method.getDeclaringClass().getName())
                .methodName(method.getName())
                .parameterTypes(method.getParameterTypes())
                .args(args)
                .build();
        // 序列化
        byte[] bodyBytes = serializer.serialize(rpcRequest);
        try {
            // 发送请求
            HttpResponse response = HttpRequest.post("http://localhost:8080/rpc")
                    .body(bodyBytes)
                    .execute();
            byte[] result = response.bodyBytes();
            // 反序列化
            RpcResponse rpcResponse = serializer.deserialize(result, RpcResponse.class);
            return rpcResponse.getData();
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
