package com.example.web;


import java.util.Arrays;

public class Application {

    public static void main(String[] args) {

        System.out.println("Module info : " + Application.class.getModule().getDescriptor()); // 获取类模块信息

        //输出引导层的所有模块
        //ModuleLayer.boot().modules().forEach(System.out::println);

        String result = new WebController().handleRequest("Mr.Jin");
//        String result = new WebController().handleRequest(null); // java.lang.reflect.InaccessibleObjectException
        System.out.println(result);
    }
}
