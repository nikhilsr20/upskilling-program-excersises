import java.lang.reflect.Method;

class GreetingService {
    public void sayHello(String name) {
        System.out.println("Hello, " + name);
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Class<?> clazz = Class.forName("GreetingService");
        Object instance = clazz.getDeclaredConstructor().newInstance();

        for (Method method : clazz.getDeclaredMethods()) {
            System.out.println("Method: " + method.getName());
            System.out.println("Parameter count: " + method.getParameterCount());
        }

        Method sayHello = clazz.getDeclaredMethod("sayHello", String.class);
        sayHello.invoke(instance, "Reflection");
    }
}
