import javax.swing.*;

public class SumaFactorial {

    public static void main(String[] args){
        int n = Integer.parseInt(JOptionPane.showInputDialog("elige la n: "));
        double sumaFactorial = 1;
        boolean isSum = false;

        if (n != 1) {

            for (int outerFactorial = n; outerFactorial > 1; outerFactorial--) {
                double factorial = 1;

                for (int innerFactorial = outerFactorial; innerFactorial > 1; innerFactorial--) {
                    factorial = factorial * innerFactorial;
                }

                if (outerFactorial%2 != 0) {
                    sumaFactorial += factorial;

                } else {
                    sumaFactorial -= factorial;
                }
            }
        }

        JOptionPane.showMessageDialog(null,
                "El resultado de la serie es: " + sumaFactorial);
    }
}
