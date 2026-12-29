import java.util.Scanner;
public class UsoSwitch {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce día de la semana");
        String dia_semana = entrada.nextLine();
        String resultado = switch (dia_semana) {
            case "lunes", "martes", "miercoles", "jueves", "viernes" -> "laborable";
            case "sabado", "domingo" -> "festivo";
            default -> {
                System.out.println("procesando....");
                yield "Dia no valido";
            }
        };
        System.out.println(resultado);}
    }
