package app;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileHandler {

    public void createFile(String path) {
        try {
            Path filePath = Path.of(path);
            Files.createDirectories(filePath.getParent());
            Files.createFile(filePath);
        } catch (FileAlreadyExistsException e) {
            System.out.println("Error creating file by path: " + path);
            throw new FileProcessingException("Error creating file by path: " + path, e);
        } catch (IOException e) {
            System.out.println("Error creating file by path: " + path);
            throw new FileProcessingException("Error creating file by path: " + path, e);
        }
    }

    public void writeToFile(String path, String content) {
        try {
            Files.writeString(Path.of(path), content);
        } catch (IOException e) {
            System.out.println("Error writing to file by path: " + path);
            throw new FileProcessingException("Error writing to file by path: " + path, e);
        }
    }

    public String readFromFile(String path) {
        try {
            return Files.readString(Path.of(path));
        } catch (IOException e) {
            System.out.println("Error reading from file by path: " + path);
            throw new FileProcessingException("Error reading from file by path: " + path, e);
        }
    }
}