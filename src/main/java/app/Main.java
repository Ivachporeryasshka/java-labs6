package app;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Задание 1: Рефлексия и аннотации ===\n");
        MyClass obj = new MyClass();
        Invoker.invoke(obj);

        System.out.println("\n\n=== Задание 2: Работа с файловой системой ===\n");
        FileSystemTask.run();
    }
}