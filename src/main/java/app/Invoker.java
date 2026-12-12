package app;

import java.lang.reflect.Method;

public class Invoker {
    public static void invoke(Object obj) throws Exception {
        Class<?> clazz = obj.getClass();
        System.out.println("Класс: " + clazz.getSimpleName());
        System.out.println("Аннотированные защищённые и приватные методы:");

        for (Method method : clazz.getDeclaredMethods()) {
            // Только protected и private
            int mods = method.getModifiers();
            boolean isProtected = java.lang.reflect.Modifier.isProtected(mods);
            boolean isPrivate = java.lang.reflect.Modifier.isPrivate(mods);
            if (!isProtected && !isPrivate) continue;

            // Только с аннотацией @Repeat
            if (!method.isAnnotationPresent(Repeat.class)) continue;

            Repeat repeat = method.getAnnotation(Repeat.class);
            int times = repeat.times();

            method.setAccessible(true); // разрешаем вызов protected/private

            System.out.println("\nВызов " + method.getName() + " (" + times + " раз):");

            // Подбираем аргументы по типам параметров
            Class<?>[] paramTypes = method.getParameterTypes();
            Object[] args = buildArgs(paramTypes);

            for (int i = 0; i < times; i++) {
                method.invoke(obj, args);
            }
        }
    }

    private static Object[] buildArgs(Class<?>[] paramTypes) {
        Object[] args = new Object[paramTypes.length];
        for (int i = 0; i < paramTypes.length; i++) {
            Class<?> type = paramTypes[i];
            if (type == int.class || type == Integer.class) args[i] = 42;
            else if (type == double.class || type == Double.class) args[i] = 3.14;
            else if (type == String.class) args[i] = "arg" + (i + 1);
            else if (type == boolean.class || type == Boolean.class) args[i] = true;
            else if (type == long.class || type == Long.class) args[i] = 100L;
            else args[i] = null;
        }
        return args;
    }
}