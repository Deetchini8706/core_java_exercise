import java.lang.reflect.*;

class Calculator {
    private int memory;

    public Calculator() {
        this.memory = 0;
    }

    public int add(int a, int b)      { return a + b; }
    public int subtract(int a, int b) { return a - b; }
    public int multiply(int a, int b) { return a * b; }

    @SuppressWarnings("unused")
    private void storeMemory(int value) { memory = value; }
    public  int  recallMemory()         { return memory; }
}

public class exercise_39 {
    public static void main(String[] args) throws Exception {
        Class<?> clazz = Class.forName("Calculator");
        System.out.println("Class: " + clazz.getName());

        System.out.println("\nAll Declared Methods:");
        for (Method m : clazz.getDeclaredMethods()) {
            System.out.println("  " + m.getName()
                    + " | Params: " + m.getParameterCount()
                    + " | Return: " + m.getReturnType().getSimpleName());
        }

        Object obj = clazz.getDeclaredConstructor().newInstance();

        Method addMethod = clazz.getMethod("add", int.class, int.class);
        int result = (int) addMethod.invoke(obj, 10, 25);
        System.out.println("\nResult of add(10, 25) via Reflection: " + result);

        Method privateMethod = clazz.getDeclaredMethod("storeMemory", int.class);
        privateMethod.setAccessible(true);
        privateMethod.invoke(obj, 99);

        Method recallMethod = clazz.getMethod("recallMemory");
        int mem = (int) recallMethod.invoke(obj);
        System.out.println("Memory recalled after private invoke: " + mem);

        Field field = clazz.getDeclaredField("memory");
        field.setAccessible(true);
        System.out.println("Direct field access — memory: " + field.get(obj));
    }
}