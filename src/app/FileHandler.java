package app;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileHandler {
    private static final String BASE_PATH = "files/";

    public String createFile(String strPath) {
        Path newFile;
        try {
            newFile = Files.createFile(Path.of(BASE_PATH + strPath));
        } catch (FileAlreadyExistsException e) {
            return "File already exists!";
        } catch (IOException e) {
            return "Something wrong " + e.getMessage();
        }
        return "Created " + newFile;
    }

    public String writeToFile(String strPath, String content) {
        Path path = Path.of(BASE_PATH + strPath);
        try {
            Files.writeString(path, content);
        } catch (IOException e) {
            return "Something wrong " + e.getMessage();
        }
        return "Recorded in " + path;
    }

    public String readFromFile(String strPath) {
        try {
            return Files.readString(Path.of(BASE_PATH + strPath));
        } catch (IOException e) {
            return "Something wrong " + e.getMessage();
        }
    }
}