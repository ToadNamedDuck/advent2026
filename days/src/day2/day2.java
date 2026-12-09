package day2;

import util.InputParser;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class day2 {
    static String input;

    static {
        try {
            input = InputParser.fileInputToString(Path.of("day2-input.txt"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static int answer(){
        List<Character> track = "roygbv".chars().mapToObj(c -> (char) c).toList();
        //The track is infinite, so I need to figure out how to make sure the input instructions loop over this string.
        //The answer to the question from advent wants us to count how many steps the "robot" is taking.
        //An input of r at the beginning of the instructions would move us 6, since we start at the r position in the string.
        //Basically: we are moving to the next occurrence of the input letter. So R moves us to the next r from the point we are at.
        AtomicInteger steps = new AtomicInteger(0);

        //I think I should start by treating the input string as an List of characters so we can loop it?
        List<Character> instructions = input.chars().mapToObj(c -> (char) c).toList();
        char currentChar = 'r';

        System.out.println(input);
        for(char c : instructions){
            int currentTrackIndex = track.indexOf(currentChar);
            int targetTrackIndex = track.indexOf(c);
            System.out.println(currentTrackIndex);
            System.out.println(currentTrackIndex == targetTrackIndex);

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
