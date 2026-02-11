import java.util.Random;

public class SimuladorDados {

    public static void main(String[] args){
        Random random = new Random();
        boolean NotFoundSum = true;

        while (NotFoundSum){
            int numUno = random.nextInt(1,7);
            int numDos = random.nextInt(1, 7);

            int suma = numUno + numDos;
            System.out.println("Current throw: " + suma);

            switch (suma) {

                case 7:
                case 11:
                    System.out.println("User wins");
                    NotFoundSum = false;
                    break;

                case 2:
                case 3:
                case 12:
                    System.out.println("User lost");
                    NotFoundSum = false;
                    break;

                default:
                    System.out.println("Nobody won, re-throw required");
            }
        }
    }
}
