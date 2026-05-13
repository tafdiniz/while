import java.util.Random;
import java.util.Scanner;

public class CavernaDosDragões {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Random pontos = new Random();

		int direção;
		int dragao;

		System.out.println("BEM-VINDO A CAVERNA DOS DRAGÕES");
		System.out.println("Seu objetivo é encontrar o tesouro e evitar os dragões.");

		System.out.println("Você está em um túnel escuro. Para onde ir?");
		System.out.println("1- direita; 2- esquerda; 3- frente");
		direção = ler.nextInt();
		dragao = pontos.nextInt();
		
		while (dragao == direção) {
			System.out.println("foi pego!");
			
			ler.close();
		} System.out.println("Parabéns, você escapou!");
		}
		}
