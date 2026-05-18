package app;

public class Main {
    public static void main(String[] args) {
        FileHandler handler = new FileHandler();
        String newFileName = "myfile.txt";
        String content = "Super information.";

        System.out.println(handler.createFile(newFileName));
        System.out.println(handler.writeToFile(newFileName, content));
        System.out.println("CONTENT: " + handler.readFromFile(newFileName));
    }
}