package org.example;

import java.lang.reflect.InvocationTargetException;

public class ServiceFactory {
    PaymentService create(String className) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
            try {
                String fullName = "org.example." + className;
                Class<?> clazz = Class.forName(fullName);

                return (PaymentService) clazz.getConstructor().newInstance();
            } catch (ClassNotFoundException e) {
                System.err.println("Клас не знайдено: " + e.getMessage());
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }
    }


