import javax.swing.*;

public class Termometro {

    public static void main(String[] args){
        int option = Integer.parseInt(JOptionPane.showInputDialog(
                "1. Celsius a Farnheit\n" +
                "2. Farenheit a Celsius"));

        double temperature = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese la temperatura a convertir"));

        if (option == 1){
            temperature = (temperature * (9.0/5.0)) + 32;
            JOptionPane.showMessageDialog(null,
                    "La temperatura convertida a Farenheit es: " + temperature);
        }

        else {
            temperature = (temperature - 32) * (5.0/9.0);
            JOptionPane.showMessageDialog(null,
                    "La temperatura convertida a Celsius es: " + temperature);
        }


    }
}
