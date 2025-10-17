package com.example.web;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ReflectionTest {

    public static void main(String[] args) throws Throwable {

        // --- Reflection ---
        Method m = String.class.getMethod("substring", int.class, int.class);
        String s = (String) m.invoke("abcdef", 1, 3);
        System.out.println(s);  // "bc"

       // --- MethodHandle ---
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        MethodHandle mh = lookup.findVirtual(String.class, "substring",
                MethodType.methodType(String.class, int.class, int.class));
        String s2 = (String) mh.invokeExact("abcdef", 1, 3);
        System.out.println(s2);  // "bc"


    }
}
