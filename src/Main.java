import classes.FileHandler;

public class Main {
    public static void main(String[] args) {
        FileHandler fileHandler = new FileHandler();
        fileHandler.write("Моя первая попытка\nзаписать в файл!");
        System.out.println(fileHandler.read());

    }
}