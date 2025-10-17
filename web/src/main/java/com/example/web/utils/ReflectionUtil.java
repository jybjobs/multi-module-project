package com.example.web.utils;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ServiceLoader;

public class ReflectionUtil {
    
    /**
     * 通过SPI获取实现类的实例
     */
    public static Object initInstance(Class clazz){
        // 使用 ServiceLoader 查找实现
        ServiceLoader<?> loader = ServiceLoader.load(clazz);
        if (loader.iterator().hasNext()) {
            return loader.iterator().next();
        }
        return null;
    }

    /**
     * 通过反射获取实现类的实例
     */
    public static Object initInstance(String clazzName) throws Exception {
        Class<?> clazz = Class.forName(clazzName);
        return clazz.getDeclaredConstructor().newInstance();
    }
    
    /**
     * 通过反射调用 UserService 的方法
     */
    public static String invokeMethod(Object o, String name, Class<?>... parameterTypes) throws Exception {
        Method method = o.getClass().getMethod(name, parameterTypes);
        return (String) method.invoke(o, name);
    }

    /**
     * 通过反射调用 UserService 私有属性
     * 注意：只有opens 情况下才允许深反射访问，exports 下也不允许深反射
     */
    public static String getField(Object o, String name) throws Exception {
        Field field =  o.getClass().getDeclaredField(name);
        field.setAccessible(true); // 深反射（deep reflection）
        return (String) field.get(o);
    }



    public static String getField(Object o, String name, Class<?> type) throws Throwable {
        // 获取具有私有访问权限的 Lookup 对象
        MethodHandles.Lookup lookup = MethodHandles.privateLookupIn(o.getClass(), MethodHandles.lookup());

        // 查找指定名称的私有字段，并创建其 getter 方法句柄
//        Field field = o.getClass().getDeclaredField(name);

        MethodHandle getter = lookup.findGetter(o.getClass(), name, type);

        // 调用 getter 并返回结果
        return (String) getter.invokeExact(o);
    }

}
