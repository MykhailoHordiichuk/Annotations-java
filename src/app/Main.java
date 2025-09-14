package app;

import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) {
        int[] data = {1, 5, 2, 9};

        System.out.println("sum: " + ArrayUtils.sum(data));
        System.out.println("max: " + ArrayUtils.max(data));

        System.out.println("\n=== Methods annotations info ===");
        for (Method m : ArrayUtils.class.getDeclaredMethods()) {
            if (m.isAnnotationPresent(MethodInfo.class)) {
                MethodInfo mi = m.getAnnotation(MethodInfo.class);
                System.out.println("MethodInfo -> name: " + mi.name()
                        + ", returnType: " + mi.returnType()
                        + ", description: " + mi.description());
            }
            if (m.isAnnotationPresent(Author.class)) {
                Author au = m.getAnnotation(Author.class);
                System.out.println("Author     -> " + au.firstName() + " " + au.lastName());
            }
        }
    }
}