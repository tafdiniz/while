import java.util.Scanner;

public class gabarito {
	public static void main(String[] args) {
	String questão1 = "A";
	String resposta1;
	String questão2 = "B";
	String resposta2;
	String questão3 = "C";
	String resposta3;
	String questão4 = "D";
	String resposta4;
	String questão5 = "E";
	String resposta5;
	String questão6 = "E";
	String resposta6;
	String questão7 = "D";
	String resposta7;
	String questão8 = "C";
	String resposta8;
	String questão9 = "B";
	String resposta9;
	String questão10 = "A";
	String resposta10;
	boolean verSeAcertou;
	boolean temAluno = true;
	
		Scanner ler = new Scanner(System.in);
		while (temAluno == true) {
			
			// Questão 1
			
			System.out.println("Informe a questão 1: ");
			resposta1 = ler.next();
		
			verSeAcertou = resposta1.equals(questão1);
			System.out.println(verSeAcertou);
			if(verSeAcertou != false) {
				System.out.println("Parabéns você acertou!");
			} else {
				System.out.println("Você errou, a resposta correta é: " + questão1);
			}
			
			// Questão 2
			
						System.out.println("Informe a questão 2: ");
						resposta2 = ler.next();
					
						verSeAcertou = resposta2.equals(questão2);
						System.out.println(verSeAcertou);
						if(verSeAcertou != false) {
							System.out.println("Parabéns você acertou!");
						} else {
							System.out.println("Você errou, a resposta correta é: " + questão2);
						}
						
						// Questão 3
						
						System.out.println("Informe a questão 3: ");
						resposta3 = ler.next();
					
						verSeAcertou = resposta3.equals(questão3);
						System.out.println(verSeAcertou);
						if(verSeAcertou != false) {
							System.out.println("Parabéns você acertou!");
						} else {
							System.out.println("Você errou, a resposta correta é: " + questão3);
						}
						
						// Questão 4
						
						System.out.println("Informe a questão 4: ");
						resposta4 = ler.next();
					
						verSeAcertou = resposta4.equals(questão4);
						System.out.println(verSeAcertou);
						if(verSeAcertou != false) {
							System.out.println("Parabéns você acertou!");
						} else {
							System.out.println("Você errou, a resposta correta é: " + questão4);
						}
						
						// Questão 5
						
						System.out.println("Informe a questão 5: ");
						resposta5 = ler.next();
					
						verSeAcertou = resposta5.equals(questão5);
						System.out.println(verSeAcertou);
						if(verSeAcertou != false) {
							System.out.println("Parabéns você acertou!");
						} else {
							System.out.println("Você errou, a resposta correta é: " + questão5);
						}
						
						// Questão 6
						
						System.out.println("Informe a questão 6: ");
						resposta6 = ler.next();
					
						verSeAcertou = resposta6.equals(questão6);
						System.out.println(verSeAcertou);
						if(verSeAcertou != false) {
							System.out.println("Parabéns você acertou!");
						} else {
							System.out.println("Você errou, a resposta correta é: " + questão6);
						}
						
						// Questão 7
						
						System.out.println("Informe a questão 7: ");
						resposta7 = ler.next();
					
						verSeAcertou = resposta7.equals(questão7);
						System.out.println(verSeAcertou);
						if(verSeAcertou != false) {
							System.out.println("Parabéns você acertou!");
						} else {
							System.out.println("Você errou, a resposta correta é: " + questão7);
						}
						
						// Questão 8
						
						System.out.println("Informe a questão 8: ");
						resposta8 = ler.next();
					
						verSeAcertou = resposta8.equals(questão8);
						System.out.println(verSeAcertou);
						if(verSeAcertou != false) {
							System.out.println("Parabéns você acertou!");
						} else {
							System.out.println("Você errou, a resposta correta é: " + questão8);
						}
						
						// Questão 9
						
						System.out.println("Informe a questão 9: ");
						resposta9 = ler.next();
					
						verSeAcertou = resposta9.equals(questão9);
						System.out.println(verSeAcertou);
						if(verSeAcertou != false) {
							System.out.println("Parabéns você acertou!");
						} else {
							System.out.println("Você errou, a resposta correta é: " + questão9);
						}
						
						// Questão 10
						
						System.out.println("Informe a questão 10: ");
						resposta10 = ler.next();
					
						verSeAcertou = resposta10.equals(questão10);
						System.out.println(verSeAcertou);
						if(verSeAcertou != false) {
							System.out.println("Parabéns você acertou!");
						} else {
							System.out.println("Você errou, a resposta correta é: " + questão10);
						}
			}
		}
		
	}
