package day1;

import util.InputParser;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class day1 {
    static List<String> data;

    static {
        try {
            data = InputParser.fileInputToList(Path.of("day1-input.txt"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    //Now that the data is all set up, we need to find the highest occurrences of a number, get the 3 that appear the most, and multiply those three together
    public static long answer(){
        //convert to longs
        List<Long> dataToLong = data.stream().map(Long::parseLong).toList();
        //Now I need to google how to keep a numeric record of each entry lol - as in, how many times a number shows up.
        return dataToLong.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (total, next) -> next*total);
    }

    public day1() throws IOException {
    }

    public static long answer2(){
        List<Long> dataToLong = data.stream().map(Long::parseLong).toList();
        return dataToLong.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.naturalOrder()))
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (total, next) -> next*total);
    }
}