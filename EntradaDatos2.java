import javax.swing.*;
public class EntradaDatos2 {
    public static void main(String[] args) {
        String nombre_usuario = JOptionPane.showInputDialog("Introduce tu nombre, por favor");
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Introduce la edad"));
        double salario = Double.parseDouble(JOptionPane.showInputDialog("Introduce tu salario"));
        System.out.println("Te llamas " + nombre_usuario + ", y el año que viene tendrás " + (edad+1) + " años. Y tienes un salario de " + salario);
    }
}
