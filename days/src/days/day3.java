package days;

import util.InputParser;

import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicInteger;

public class day3 {
static char[][] inputMatrix;
static int rows;
static int columns;
static{
    try{
        inputMatrix = InputParser.fileInputLinesToStream(Path.of("day3-input.txt"))
                .filter(line -> !line.isEmpty())
                .map(String::toCharArray)
                .toArray(char[][]::new);
        rows = inputMatrix.length;
        columns = inputMatrix[0].length;
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
}

static AtomicInteger answer = new AtomicInteger(0);

public static int answer(){
    //Now that we have an actual matrix, we can loop over it and check if the character is a tree (#)
    //Once we find a #, we check some incrementing distance (the gap) down, right, and down+right from the tree to see if those are also trees
    //If all 4 characters are #, we increment answer;
    int gap = 1;
    while(gap < columns ){
        for(int r = 0; r<rows; r++){
            for(int c = 0; c<columns; c++){
                if(c+gap > columns-1 || r+gap > rows-1) continue;
                if(inputMatrix[r][c] == '#' && inputMatrix[r+gap][c] == '#' && inputMatrix[r][c+gap] == '#' && inputMatrix[r+gap][c+gap] == '#') answer.set(answer.get() + 1);
            }
        }
        gap++;
    }

    return answer.get();
}
}
