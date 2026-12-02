// Task: get the 3 most common and least common numbers of a list. Multiply those 3 numbers.

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner; 
import java.io.File;
import java.util.Map;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        // import data
        List<Integer> data = importData("data.txt");

        // get most common numbers
        List <Integer> mostCommonNumbers = get3MostCommonNumbers(data);
        int productOfMostCommonNumbers = multiplyNumbersOfList(mostCommonNumbers);
        System.out.println("Product of 3 most common numbers: " + productOfMostCommonNumbers);

        // get least common numbers
        List <Integer> leastCommonNumbers = get3LeastCommonNumbers(data);
        int productOfLeastCommonNumbers = multiplyNumbersOfList(leastCommonNumbers);
        System.out.println("Product of 3 least common numbers: " + productOfLeastCommonNumbers);

    }

    public static List<Integer> importData(String fileName) {
        try {
            Scanner scanner = new Scanner(new File(fileName));
            List<Integer> data = new ArrayList<Integer>();
            while (scanner.hasNext()) {
                data.add(Integer.parseInt(scanner.nextLine().strip()));
            }
            scanner.close();
            return data;
        } catch (Exception e) {
            System.out.println(fileName + " not found.");
            return null;
        }
    }

    public static List<Integer> get3MostCommonNumbers(List<Integer> data) {
        data.sort(Comparator.naturalOrder());
        Map<Integer,Integer> numbersAndQuantities = new HashMap<Integer,Integer>();
        Integer lastNumber = data.get(0);
        int quantityOfNumber = 0;
        // go through sorted list and count quantity of the numbers
        for (int currentNumber : data) { 
            if (lastNumber == currentNumber) { // count repeating numbers
                quantityOfNumber += 1;
            } else {
                if (numbersAndQuantities.size() < 3) { // if you have less than 3 numbers saved, save the current one
                    numbersAndQuantities.put(lastNumber,quantityOfNumber);
                } else { // if you already have 3 numbers saved, compare the quantity
                    int minQuantity = Collections.min(numbersAndQuantities.values());
                    if (minQuantity < quantityOfNumber) { // if the current number has a higher quantity, replace the saved number with the lowest quantity
                        for (Integer keyNumber : numbersAndQuantities.keySet()) {
                            if (numbersAndQuantities.get(keyNumber) == minQuantity) {
                                numbersAndQuantities.remove(keyNumber);
                                numbersAndQuantities.put(lastNumber, quantityOfNumber);
                                break;
                            }
                        }
                    }
                }
                // remember the new number
                lastNumber = currentNumber;
                quantityOfNumber = 1; 
            }
        }
        List<Integer> mostCommonNumbers = new ArrayList<Integer>(numbersAndQuantities.keySet());
        return mostCommonNumbers;
    }

    public static List<Integer> get3LeastCommonNumbers(List<Integer> data) {
        data.sort(Comparator.naturalOrder());
        Map<Integer,Integer> numbersAndQuantities = new HashMap<Integer,Integer>();
        Integer lastNumber = data.get(0);
        int quantityOfNumber = 0;
        // go through sorted list and count quantity of the numbers
        for (int currentNumber : data) { 
            if (lastNumber == currentNumber) { // count repeating numbers
                quantityOfNumber += 1;
            } else {
                if (numbersAndQuantities.size() < 3) { // if you have less than 3 numbers saved, save the current one
                    numbersAndQuantities.put(lastNumber,quantityOfNumber);
                } else { // if you already have 3 numbers saved, compare the quantity
                    int maxQuantity = Collections.max(numbersAndQuantities.values());
                    if (maxQuantity > quantityOfNumber) { // if the current number has a lower quantity, replace the saved number with the highest quantity
                        for (Integer keyNumber : numbersAndQuantities.keySet()) {
                            if (numbersAndQuantities.get(keyNumber) == maxQuantity) {
                                numbersAndQuantities.remove(keyNumber);
                                numbersAndQuantities.put(lastNumber, quantityOfNumber);
                                break;
                            }
                        }
                    }
                }
                // remember the new number
                lastNumber = currentNumber;
                quantityOfNumber = 1; 
            }
        }
        List<Integer> mostCommonNumbers = new ArrayList<Integer>(numbersAndQuantities.keySet());
        return mostCommonNumbers;
    }

    public static int multiplyNumbersOfList(List<Integer> list) {
        int product = 1;
        for (int number : list) {
            product *= number;
        }
        return product;
    }
}
