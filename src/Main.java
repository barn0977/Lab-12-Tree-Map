import java.util.Random;

public class Main   {
    static void main(String[] args) {



        int sigma = null;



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
}