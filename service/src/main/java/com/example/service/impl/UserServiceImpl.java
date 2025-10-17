package com.example.service.impl;

import com.example.common.CommonUtil;
import com.example.api.UserService;
import com.example.service.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserServiceImpl implements UserService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserServiceImpl.class);

    private String userName = "Admin";

    @Override
    public String getWelcomeMessage(String name) {
        if (StringUtils.isNotNull(name)) {
            LOGGER.info("getWelcomeMessage -> {}", name);
            return "Welcome " + name + " - Service Layer";
        }
        return CommonUtil.getMessage() + " - Service Layer";
    }

}
