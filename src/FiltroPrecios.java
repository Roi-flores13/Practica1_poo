import javax.swing.*;
import java.util.Arrays;

public class FiltroPrecios {

    public static void main(String[] args){

        double[] precios = {12.5, 45.0, 8.90, 150.2, 5.5, 20.0};
        double precioLimite = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese el precio límite: "));

        double[] limiteLista = new double[precios.length];

        int currentIndex = 0;
        for(double p:precios){
            if (p < precioLimite){
                limiteLista[currentIndex] = 0;
            }

            else {
                limiteLista[currentIndex] = p;
            }

            currentIndex += 1;

        }

        JOptionPane.showMessageDialog(null,
                "Lista incial: " + Arrays.toString(precios));

        JOptionPane.showMessageDialog(null,
                "La nueva lista despues del límite es: " + Arrays.toString(limiteLista));
    }
}
