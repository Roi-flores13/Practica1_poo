import javax.swing.*;

public class NominaDetallada {

    public static void main(String[] args){

        String name = JOptionPane.showInputDialog("Ingresa tu nombre: ");

        int workedHours = Integer.parseInt(
                JOptionPane.showInputDialog("Ingresa las horas trabajadas en la semana: "));

        double hourlyRate = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese el pago por hora: "));

        double salary = 0;

        if (workedHours < 40){
            salary = hourlyRate * workedHours;
        }

        else{
            salary = 40 * hourlyRate;
            int extra_hours = workedHours - 40;

            if (extra_hours < 10){
                salary += (extra_hours * hourlyRate) * 2;
            }

            else {
                salary = (10 * hourlyRate) * 2;
                extra_hours -= 10;
                salary = (extra_hours * hourlyRate) * 3;
            }
        }

        if (salary > 8000){
            salary = salary * 0.95;
        }

        JOptionPane.showMessageDialog(null,
                "El sueldo despues de " + workedHours + " horas es de: " + salary);
    }
}
