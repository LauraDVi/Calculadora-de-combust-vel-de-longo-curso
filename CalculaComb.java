import java.util.Scanner;

public class CalculaComb {
    public static void main (String [] args) {
        //Declaração de variáveis
        Scanner input = new Scanner (System.in);
        double quilometragemTotal = 0;
        double consumoLitros = 0;
        int mediaConsumo = 0;

        System.out.println("Informe a quilometragem total: ");
        // 'input.next' é um método do Scanner, 
        // o qual lê a chave/valor colocar dentro do input pelo usuário. 
        // Esse método pula espaços brancos, ele lê apenas uma palavra.
        quilometragemTotal = input.nextDouble();

        System.out.println("Informe o Consumo (em litros): ");
        consumoLitros = input.nextDouble();

        //Operação de cálculo de média
        //Método cash --> conversão de um valor float para int
        mediaConsumo = (int)(quilometragemTotal/consumoLitros);

        System.out.println("Média de consumo (km/l): " + mediaConsumo);

    }
    
}
