package com.example.web;

import com.example.api.UserService;
import com.example.web.utils.ReflectionUtil;

import java.util.ServiceLoader;

public class WebController {

    private UserService userService ;//= new UserServiceImpl() ;

    public WebController() {
         // SPI 内置支持，取代传统 META-INF/services
//        ServiceLoader<UserService> loader = ServiceLoader.load(UserService.class);
//        userService = loader.findFirst().orElseThrow();
        try {
            userService = (UserService) ReflectionUtil
                    .initInstance("com.example.service.impl.UserServiceImpl");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String handleRequest(String name) {
        if (name == null) {
            try {
//                name = ReflectionUtil.getField(userService, "userName");
                name = ReflectionUtil.getField(userService, "userName", String.class);
               // System.out.println("default userName = " + name);
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
        return userService.getWelcomeMessage(name) + " - Web Layer";
    }
}
