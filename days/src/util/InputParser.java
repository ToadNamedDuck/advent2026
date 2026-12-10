package util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class InputParser {
    public static List<String> fileInputToList(Path inputFileName) throws IOException {
        return Files.readAllLines(inputFileName);
    }
    public static String fileInputToString(Path inputFileName) throws IOException {
        return Files.readString(inputFileName);
    }
    public static Stream<String> fileInputLinesToStream(Path inputFileName) throws IOException{
        return Files.lines(inputFileName);
    }
}
