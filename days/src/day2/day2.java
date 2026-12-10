package day2;

import util.InputParser;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class day2 {
    static String input;
    static List<Character> track = "roygbv".chars().mapToObj(c -> (char) c).toList();

    static {
        try {
            input = InputParser.fileInputToString(Path.of("day2-input.txt"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static int answer(){
        //The track is infinite, so I need to figure out how to make sure the input instructions loop over this string.
        //The answer to the question from advent wants us to count how many steps the "robot" is taking.
        //An input of r at the beginning of the instructions would move us 6, since we start at the r position in the string.
        //Basically: we are moving to the next occurrence of the input letter. So R moves us to the next r from the point we are at.
        AtomicInteger steps = new AtomicInteger(0);
        List<Character> instructions = input.chars().mapToObj(c -> (char) c).toList();
        //I think I should start by treating the input string as an List of characters so we can loop it?
        char currentChar = 'r';

        System.out.println(input);
        for(char c : instructions){
            int currentTrackIndex = track.indexOf(currentChar);
            int targetTrackIndex = track.indexOf(c);

            if(currentTrackIndex == targetTrackIndex) steps.set(steps.get() + 6);
            else{
                while(currentTrackIndex != targetTrackIndex){
                    steps.set(steps.get() + 1);
                    currentTrackIndex++;
                    if(currentTrackIndex > track.size()-1) currentTrackIndex = 0;
                }
            }
            currentChar = c;
        }

        return steps.get();
    }

    public static int answer2(){
        AtomicInteger steps = new AtomicInteger(0);
        List<Character> instructions = input.chars().mapToObj(c -> (char) c).toList();
        //Here, we need to re-arrange the input so that we maximize the furthest amount of steps...
        //Since we always start at r - it makes since to sort all r first. Then, the next furthest amount of steps would be instructions for moving to v... It's kind of bouncing back and forth..
        //The next most expenive move is always the letter that would be on the track if you take 1 step backwards.
        //Maybe I give colors a value?
        List<Character> sorted = instructions.stream()
                .sorted(Comparator.comparingInt(c -> switch (c){
                    case 'r' -> 0;
                    case 'v' -> 1;
                    case 'b' -> 2;
                    case 'g' -> 3;
                    case 'y' -> 4;
                    case 'o' -> 5;
                    default -> throw new IllegalStateException("Unexpected value: " + c);
                }))
                .toList();
        char currentChar = 'r';
        for(char c : sorted){
            int currentTrackIndex = track.indexOf(currentChar);
            int targetTrackIndex = track.indexOf(c);

            if(currentTrackIndex == targetTrackIndex) steps.set(steps.get() + 6);
            else{
                while(currentTrackIndex != targetTrackIndex){
                    steps.set(steps.get() + 1);
                    currentTrackIndex++;
                    if(currentTrackIndex > track.size()-1) currentTrackIndex = 0;
                }
            }
            currentChar = c;
        }

        return steps.get();
    }
}
