import java.util.Scanner;
import java.util.Random;

public class AtividadeWhile {
	public static void main(String[] args) {
	Scanner ler = new Scanner(System.in);
	Random numero = new Random();
	int numeroSecreto = (100)+1;
	
	while (numeroSecreto > 0) { 
	System.out.println("Adivinhe um número entre 1 a 100: ");
	int número = ler.nextInt();

	if (número == numeroSecreto) { 
        System.out.println("Parabéns você conseguiu"); 
    } else if (número < numeroSecreto) { 
    	System.out.println("O número secreto é maior do que o seu chute, tente outro número: ");
    } else if (número > numeroSecreto) {
    	System.out.println("O número secreto é menor do que o seu chute, tente novamente: ");
    	
    	System.out.println("O numero secreto era: " + numeroSecreto); 
    	 ler.close();

    }
	}
	}
}