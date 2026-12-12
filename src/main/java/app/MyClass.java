package app;

public class MyClass {

    // Публичные методы (не аннотированы — Invoker их не вызывает)
    public void publicMethod1() {
        System.out.println("  [public] publicMethod1 вызван");
    }

    public void publicMethod2(String arg) {
        System.out.println("  [public] publicMethod2 вызван с аргументом: " + arg);
    }

    public int publicMethod3(int a, int b) {
        System.out.println("  [public] publicMethod3 вызван с аргументами: " + a + ", " + b);
        return a + b;
    }

    // Защищённые методы (аннотированы — Invoker вызовет)
    @Repeat(times = 2)
    protected void protectedMethod1() {
        System.out.println("  [protected] protectedMethod1 вызван");
    }

    @Repeat(times = 3)
    protected void protectedMethod2(String msg) {
        System.out.println("  [protected] protectedMethod2 вызван с сообщением: " + msg);
    }

    protected void protectedMethod3() {
        System.out.println("  [protected] protectedMethod3 вызван (без аннотации)");
    }

    // Приватные методы с параметрами (аннотированы — Invoker вызовет)
    @Repeat(times = 2)
    private void privateMethod1(int x) {
        System.out.println("  [private] privateMethod1 вызван с x=" + x);
    }

    @Repeat(times = 4)
    private void privateMethod2(String a, String b) {
        System.out.println("  [private] privateMethod2 вызван с a=\"" + a + "\", b=\"" + b + "\"");
    }

    @Repeat(times = 1)
    private void privateMethod3(double value) {
        System.out.println("  [private] privateMethod3 вызван с value=" + value);
    }

    private void privateMethod4() {
        System.out.println("  [private] privateMethod4 вызван (без аннотации)");
    }
}