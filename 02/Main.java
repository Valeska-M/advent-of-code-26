// task part one: you repeatedly run through points (characterized by one letter) in this order: roygbv
// the next letter in the data represents the points where you stop next
// what distance do you travel while visiting each point in the data?

// task part two: rearrange the data so the robot travels as far as possible. What is the new distance?

import java.util.Scanner;
import java.io.File;
import java.util.HashMap;


public class Main {
    public static void main(String[] args) {

        // task part one
        String data = getData("data.txt");
        String points = "roygbv";
        int distance = getDistance(points, data);
        System.out.println("The distance is " + distance);

        // task part two
        String rearrangedData = getRearrangedData(points, data);
        int maxDistance = getDistance(points, rearrangedData);
        System.out.println("The max distance is " + maxDistance);
    }

    public static int getDistance(String points, String data) {
        int indexPoints = 0; // current position in the points-String
        int distance = 0;
        for (int indexData = 0; indexData < data.length(); indexData++) {
            // travel at least one point, so you don't use a point twice
            indexPoints = (indexPoints + 1) % points.length();
            distance += 1; 
            while (points.charAt(indexPoints) != data.charAt(indexData)) { // travel till you find a match
                indexPoints = (indexPoints + 1) % points.length();
                distance += 1;
            }
        }
        return distance;
    }

    public static String getRearrangedData(String points, String data) {
        HashMap<Character, Integer> quantityOfChars = getQuantityOfCharsInData(data); // counts all the letters 
        StringBuilder rearrangedData = new StringBuilder();
        char currentChar = 'r'; // start is per definition "r"
        int indexCurrentChar = 0; // if the points string changes, the index of char r might change!
        boolean isRearranged = false;
        while (!isRearranged) { // keep running until all chars are rearranged
            isRearranged = true; // only keep running if you find a char in the following for loop
            for(int i = 0; i < points.length(); i++) { // iterate through the points from the furthest (same as current point) to nearest
                int indexNextChar = (indexCurrentChar - i + points.length()) % points.length();
                char nextChar = points.charAt(indexNextChar);
                if (quantityOfChars.containsKey(nextChar)) { // if the character is still available, add it to rearranged data
                    if (quantityOfChars.get(nextChar) > 0) {
                        rearrangedData.append(nextChar);
                        quantityOfChars.put(nextChar, quantityOfChars.get(nextChar)-1);
                        currentChar = nextChar;
                        indexCurrentChar = indexNextChar;
                        isRearranged = false;
                        break;
                    }    
                }
            }
        }
        return rearrangedData.toString();
    }

    public static HashMap<Character, Integer> getQuantityOfCharsInData(String data) {
        HashMap<Character, Integer> quantities = new HashMap<>();
        for (int i = 0; i < data.length(); i++) {
            char currentChar = data.charAt(i);
            if (quantities.containsKey(currentChar)) { // if you already have this character saved, add 1 to ist quantity
                int currentQuantity = quantities.get(currentChar);
                quantities.put(currentChar, currentQuantity+1);
            } else {
                quantities.put(currentChar, 1);
            }
        }
        return quantities;
    }
    
    public static String getData(String filePath) {
        try {
            Scanner scanner = new Scanner(new File(filePath));
            String data = "";
            while (scanner.hasNextLine()) {
                data += scanner.nextLine().strip();
            }
            scanner.close();
            return data;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
