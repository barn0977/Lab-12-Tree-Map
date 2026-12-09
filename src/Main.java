import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

public class Main   {
    static void main(String[] args) {

        double smallAverage = 0;
        double smallTAverage = 0;
        for (int i = 0; i < 10; i++) {
            //This is where the numbers will be generated and placed inside the list
            int numberRange = 10000;
            int amountNum = 1000;
            int[] smallAmountNum = Generator(numberRange, amountNum);
            //This is what is gonna hold the numbers
            TreeMap<Integer, Integer> treeMap = new TreeMap<>();
            BinarySearchTree BST = new BinarySearchTree(smallAmountNum);

            //Timer to find how long it takes to find the numbers
            //This is the start for the BST and printing of the stored information from within it
            System.out.println("------- Starting the timer for Binary Search Tree -------");
            double startTimer = System.nanoTime();
            System.out.println("The Binary Search Tree is using a range of: " + numberRange);
            System.out.println("The Binary Search Tree is pulling "+ amountNum +" numbers within the range");
            for (int number: smallAmountNum) {
                BST.search(number);
            }
            double stopTimer = System.nanoTime();
            System.out.println("------- Finished the run for the Binary Search Tree -------\n");
            smallAverage += Time(startTimer,stopTimer, "Binary Search Tree");
            System.out.println("The average to find each value on round " + (i+1) + " is: " +smallAverage / (i+1) + "ms\n");


            //This is the start for the TreeMap and the printing of the stored information insides
            for (int t = 0; t < smallAmountNum.length; t++) {
                treeMap.put(smallAmountNum[t], smallAmountNum[t]);
            }
            System.out.println("------- Starting the timer for TreeMap -------");
            System.out.println("The TreeMap is using a range of: " + numberRange);
            System.out.println("The TreeMap is pulling "+ amountNum +" numbers within the range");
            double startTimer2 = System.nanoTime();
            for (int number : smallAmountNum) {
                treeMap.get(number);
            }
            double stopTimer2 = System.nanoTime();
            System.out.println("------- Finished the run for the TreeMap -------\n");
            smallTAverage += Time(startTimer2,stopTimer2, "TreeMap ");
            System.out.println("The average to find each value on round " + (i+1) + " is: " +smallTAverage / (i+1) + "ms\n");
        }

        //This is the Second For Loop which will be trying a different amound of number being pulled from the range
        //This is where the different amount of number for the for loop runs to see the time effectiveness of large amount of number being pulled
        for (int i = 0; i < 10; i++) {
            //This is where the numbers will be generated and placed inside the list
            int numberRange = 10000;
            int amountNum = 10000;
            int[] smallAmountNum = Generator(numberRange, amountNum);
            //This is what is gonna hold the numbers
            TreeMap<Integer, Integer> treeMap = new TreeMap<>();
            BinarySearchTree BST = new BinarySearchTree(smallAmountNum);

            //Timer to find how long it takes to find the numbers
            //This is the start for the BST and printing of the stored information from within it
            System.out.println("------- Starting the timer for Binary Search Tree -------");
            double startTimer = System.nanoTime();
            System.out.println("The Binary Search Tree is using a range of: " + numberRange);
            System.out.println("The Binary Search Tree is pulling "+ amountNum +" numbers within the range");
            for (int number: smallAmountNum) {
                BST.search(number);
            }
            double stopTimer = System.nanoTime();
            System.out.println("------- Finished the run for the Binary Search Tree -------\n");
            smallAverage += Time(startTimer,stopTimer, "Binary Search Tree");
            System.out.println("The average to find each value on round " + (i+1) + " is: " +smallAverage / (i+1) + "ms\n");


            //This is the start for the TreeMap and the printing of the stored information insides
            for (int t = 0; t < smallAmountNum.length; t++) {
                treeMap.put(smallAmountNum[t], smallAmountNum[t]);
            }
            System.out.println("------- Starting the timer for TreeMap -------");
            System.out.println("The TreeMap is using a range of: " + numberRange);
            System.out.println("The TreeMap is pulling "+ amountNum +" numbers within the range");
            double startTimer2 = System.nanoTime();
            for (int number : smallAmountNum) {
                treeMap.get(number);
            }
            double stopTimer2 = System.nanoTime();
            System.out.println("------- Finished the run for the TreeMap -------\n");
            smallTAverage += Time(startTimer2,stopTimer2, "TreeMap ");
            System.out.println("The average to find each value on round " + (i+1) + " is: " +smallTAverage / (i+1) + "ms\n");
        }

        //This is the Third For Loop which will be trying a different amound of number being pulled from the range
        //This is where the different amount of number for the for loop runs to see the time effectiveness of large amount of number being pulled
        for (int i = 0; i < 10; i++) {
            //This is where the numbers will be generated and placed inside the list
            int numberRange = 10000;
            int amountNum = 100000;
            int[] smallAmountNum = Generator(numberRange, amountNum);
            //This is what is gonna hold the numbers
            TreeMap<Integer, Integer> treeMap = new TreeMap<>();
            BinarySearchTree BST = new BinarySearchTree(smallAmountNum);

            //Timer to find how long it takes to find the numbers
            //This is the start for the BST and printing of the stored information from within it
            System.out.println("------- Starting the timer for Binary Search Tree -------");
            double startTimer = System.nanoTime();
            System.out.println("The Binary Search Tree is using a range of: " + numberRange);
            System.out.println("The Binary Search Tree is pulling "+ amountNum +" numbers within the range");
            for (int number: smallAmountNum) {
                BST.search(number);
            }
            double stopTimer = System.nanoTime();
            System.out.println("------- Finished the run for the Binary Search Tree -------\n");
            smallAverage += Time(startTimer,stopTimer, "Binary Search Tree");
            System.out.println("The average to find each value on round " + (i+1) + " is: " +smallAverage / (i+1) + "ms\n");


            //This is the start for the TreeMap and the printing of the stored information insides
            for (int t = 0; t < smallAmountNum.length; t++) {
                treeMap.put(smallAmountNum[t], smallAmountNum[t]);
            }
            System.out.println("------- Starting the timer for TreeMap -------");
            System.out.println("The TreeMap is using a range of: " + numberRange);
            System.out.println("The TreeMap is pulling "+ amountNum +" numbers within the range");
            double startTimer2 = System.nanoTime();
            for (int number : smallAmountNum) {
                treeMap.get(number);
            }
            double stopTimer2 = System.nanoTime();
            System.out.println("------- Finished the run for the TreeMap -------\n");
            smallTAverage += Time(startTimer2,stopTimer2, "TreeMap ");
            System.out.println("The average to find each value on round " + (i+1) + " is: " +smallTAverage / (i+1) + "ms\n");
        }

    }



    public static int[] Generator(int numberRange, int amountNum) {
        Random random = new Random();
        int[] numbers = new int[amountNum];


        for (int i = 0; i < amountNum; i++) {
            int range = random.nextInt(numberRange) + 1;
            numbers[i] = range;
        }
        return numbers;
    }
    public static double Time(double startTime, double endTime, String methodType) {
        double executionTime = (endTime - startTime) / 1000000;

        System.out.println(methodType + " Took " + executionTime + "ms To Finish Running For This Round");
        return executionTime;
    }
}