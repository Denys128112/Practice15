package org.example;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ClassInfoPrinter {
    public void print(Class<?> clazz){
        String name= clazz.getName();
        Class<?> supername=clazz.getSuperclass();
        Class<?>[] interfaces=clazz.getInterfaces();
        Field[] fields=clazz.getDeclaredFields();
        Method[] methods=clazz.getDeclaredMethods();
        System.out.println(name+supername.getName()+interfaces+fields+methods);
    }
}
