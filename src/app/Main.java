package app;

public class Main {
    public static void main(String[] args) {
        try {
            FileHandler handler = new FileHandler();
            String filePath = "files/myfile.txt";
            String content = "Super information.";

            handler.createFile(filePath);
            System.out.println("File created successfully: " + filePath);

            handler.writeToFile(filePath, content);
            System.out.println("Content written successfully");

            String readContent = handler.readFromFile(filePath);
            System.out.println("CONTENT: " + readContent);
        } catch (FileProcessingException e) {
            System.out.println("File processing failed: " + e.getMessage());
        }
    }
}