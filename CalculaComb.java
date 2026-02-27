import java.util.Scanner;

public class CalculaComb {
    public static void main (String [] args) {
        Scanner input = new Scanner (System.in);
        double quilometragemTotal = 0;
        double consumoLitros = 0;
        int mediaConsumo = 0;

        System.out.println("Informe a quilometragem total: ");
        quilometragemTotal = input.nextDouble();

        System.out.println("Informe o Consumo (em litros): ");
        consumoLitros = input.nextDouble();

        mediaConsumo = (int)(quilometragemTotal/consumoLitros);

        System.out.println("Média de consumo (km/l): " + mediaConsumo);

    }
    
}
