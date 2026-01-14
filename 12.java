import java.util.Random;
import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        Random r = new Random();
        int x = r.nextInt(10)+1;
        Scanner sc = new Scanner(System.in);
        int g = sc.nextInt();
        System.out.println(g==x ? "Topding!" : "Xato, son: "+x);
    }
}
