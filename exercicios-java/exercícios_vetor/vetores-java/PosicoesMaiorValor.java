/******************************************************************************

7. Faça um algoritmo para ler um vetor de números inteiros e em seguida escreva
 as posições onde o maior valor lido ocorre.

*******************************************************************************/
import java.util.Scanner;
public class PosicoesMaiorValor
{
	public static void main(String[] args) {
	    Scanner ler = new Scanner(System.in);
		System.out.println("Entre com a quantidade de números  que você deseja digitar( maior que 0):");
		int qtd = ler.nextInt();
		
		if( qtd <= 0){
		    System.out.print("Número inválido.Digite um número maior que zero.");
		    ler.close();
		    return;
		}
		int[] vetor = new int[qtd];
		
		
		for(int i = 0; i < vetor.length; i++){
		    System.out.println("Entre com o " + (i + 1) + "º número: ");
		    vetor[i] = ler.nextInt();
		}
		
		int maior = vetor[0];
		for(int m = 0; m < vetor.length; m++){
		     if( vetor[m] > maior){
		        maior = vetor[m];
		    }
		}
		System.out.println("maior numero: " + maior);
		
		for(int j = 0; j < vetor.length; j++){
		    if( vetor[j] == maior ){
		System.out.println("posiçao do vetor: vetor[" + j + "]");
		    }
		}
		
		ler.close();
	}
}
