import java.util.Random;

public class FindMinimum {
   public static int findMin() {
        Random random = new Random();
            int minimum = 100;
        for (int i = 0; i < 10; i++) {
            int randomNumber = (int) (Math.random() * 100); 
            System.out.println(randomNumber);
            if (randomNumber < minimum) {
                minimum = randomNumber; 
            }
        }
        return minimum;
    }
    public static void main(String[] args) {
        int smallnumber = findMin();
        System.out.println("small number" + smallnumber);
    }
}