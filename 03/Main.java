// task part one: count all sqares of "#" in the data
import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
        // task part one
        ArrayList<ArrayList<Character>> data = getData("data.txt");
        int numberOfSquares = countSquares(data);
        System.out.println("The number of squares is " + numberOfSquares);

        // task part two
        int numberOfRotatedSquares = countRotatedSquares(data);
        System.out.println("The number of all squares, including rotated ones, is " + numberOfRotatedSquares);

    }

    public static int countSquares(ArrayList<ArrayList<Character>> data) { // counts squares of "#"
        int numberOfSquares = 0;
        for (int i=0; i < data.size(); i++) { // loop through lines
            for (int j=0; j < data.get(i).size(); j++) { // loop through characters
                if (data.get(i).get(j) == '#') { // when finding a '#'...
                    for (int k=1; k < data.get(i).size()-j; k++) { // ...loop through the following characters in the row
                        if (data.get(i).get(j+k) == '#') { // when finding a second '#', check if the square is complete!
                            if (i+k < data.size()) { // has data enough rows for the sqare?
                                if (data.get(i+k).get(j) == '#' && data.get(i+k).get(j+k) == '#') {
                                    numberOfSquares += 1;
                                }
                            }
                        }
                    }
                }

            }
        }
        return numberOfSquares;
    }

    public static int countRotatedSquares(ArrayList<ArrayList<Character>> data) { // counts all sqares of '#', rotated and non-rotated
        int numberOfSquares = 0;
        for (int i=0; i < data.size(); i++) { // loop through lines
            for (int j=0; j < data.get(i).size(); j++) { // loop through characters
                if (data.get(i).get(j) == '#') { // when finding a '#'...
                    for (int ki=0; ki < data.size()-i; ki++) { // loop through the following lines (including the current line)
                        for (int kj=1; kj < data.get(i).size()-j; kj++) { // ...loop through the following characters in the row (not including the current column)
                            if (data.get(i+ki).get(j+kj) == '#') { // when finding a second '#', check if the square is complete
                                // the data has to have enough rows for a square (i + ki + kj < data.size())
                                // there has to be enough space left from the first '#' for the rotation (j - ki >= 0)
                                if (i + ki + kj < data.size() && j - ki >= 0) {
                                    if (data.get(i+ki+kj).get(j+kj-ki) == '#' && data.get(i+kj).get(j-ki) == '#') { // check if both points are '#'
                                        numberOfSquares += 1;
                                    } 
                                }
                            }
                        }
                    }
                }
            }
        }
        return numberOfSquares;
    }
    
    public static ArrayList<ArrayList<Character>> getData(String filePath) {
        try {
            Scanner scanner = new Scanner(new File(filePath));
            ArrayList<ArrayList<Character>> data = new ArrayList<>();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().strip();
                ArrayList<Character> lineAsList = new ArrayList<>();
                for (int i=0; i < line.length(); i++) {
                    lineAsList.add(line.charAt(i));
                }
                data.add(lineAsList);
            }
            scanner.close();
            return data;
        } catch(Exception e) {
            e.printStackTrace();
            return new ArrayList<ArrayList<Character>>();
        }
    }
}
