import javax.swing.*;

public class CalculoCoseno {

    public static void main(String[] args){

        int n = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese el número de términos a utilziar"));

        double radian = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese ángulo en radianes a conseguir"));

        int currentExponent = 2;
        boolean isSum = false;
        double currentSum = 1;

        for (int i=1; i < n; i++){
            if (isSum){
                int factorialResult = 1;
                for (int e = currentExponent; e>1; e--){
                    factorialResult = factorialResult * e;
                }

                double valueToSum = (Math.pow(radian, currentExponent)) / factorialResult;
                currentSum += valueToSum;

                currentExponent += 2;
                isSum = false;
            }

            else {
                int factorialResult = 1;
                for (int e = currentExponent; e>1; e--){
                    factorialResult = factorialResult * e;
                }

                double valueToSum = (Math.pow(radian, currentExponent)) / factorialResult;
                currentSum -= valueToSum;

                currentExponent += 2;
                isSum = true;
            }
        }

        JOptionPane.showMessageDialog(null,
                "El estimado de coseno(" + radian + ") es: " + currentSum);

    }
}
