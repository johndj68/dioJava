import java.util.Scanner;

       

        public class teste {
            private final static String WELCOME_MESSAGE = "ola informe seu nome ";
            public static void main(String[] args) {
                var scanner = new Scanner(System.in);
                System.out.println(WELCOME_MESSAGE);
                var name = scanner.next();
                System.out.println("informe sua idade");
                var age = scanner.nextInt();
                System.out.printf("ola %s sua idade e %s \n", name,age);


            }
        }
