package com.example.web;

import java.util.Arrays;

public class ModuleTest {
    public static void main(String[] args) {

        Module module = WebController.class.getModule();
        System.out.println(module.getName());
    }
}
