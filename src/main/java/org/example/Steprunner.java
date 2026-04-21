package org.example;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;

public class Steprunner {
    public static void run(Object target) {
        if (target == null) return;
        Method[] methods = target.getClass().getDeclaredMethods();

        Arrays.stream(methods)
                .filter(method -> method.isAnnotationPresent(Step.class))
                .sorted(Comparator.comparingInt(m -> m.getAnnotation(Step.class).order()))
                .forEach(method -> executeStep(target, method));
    }

    private static void executeStep(Object target, Method method) {
        if (method.getReturnType() != void.class || method.getParameterCount() != 0) {
            throw new StepException("Метод '" + method.getName() +
                    "не void або має аргументи");
        }
        method.setAccessible(true);
        try {
            method.invoke(target);
        } catch (IllegalAccessException e) {
            throw new StepException("Не вдалося отримати доступ до методу: " + method.getName(), e);
        } catch (InvocationTargetException e) {
            throw new StepException("Помилка під час виконання кроку: " + method.getName(), e.getCause());
        }
    }

}
