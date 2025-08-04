import java.util.Scanner;

public class Main {
public static void main(String[] args) {
    var scanner = new Scanner(System.in);
    System.out.println("Quantos anos voce tem?");
    var age = scanner.nextInt();
    System.out.println("voce e emancipado");
    var isEmancipated = scanner.nextBoolean();
    var canDrive = age >= 18 || (isEmancipated && age >= 16);
    System.out.printf("voce pode dirigir ? (%s)\n",canDrive);
     }

} 