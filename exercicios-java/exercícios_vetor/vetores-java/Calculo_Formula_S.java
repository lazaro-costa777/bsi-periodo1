/******************************************************************************


8. Crie um algoritmo que leia um conjunto A de 20 numeros inteiros e,
em seguida, escreva o valor de S de acordo com a seguinte formula:

S = (A[1] - A[20])^2 + (A[2] - A[19])^2 + (A[3] - A[18])^2 + (A[4] - A[17])^2 + ... + (A[10] - A[11])^2


*******************************************************************************/
import java.util.Scanner;
public class CalculoFormulaS
{
	public static void main(String[] args) {
	    Scanner ler = new Scanner(System.in);
	    int[] vetor = new int[20];
	    double s = 0;
	    
	    for(int i = 0; i < 20; i++){
		System.out.println("entre com o " + (i + 1) + "º número: ");
		vetor[i] = ler.nextInt();
	    }
	    
	    for( int i = 0; i < 10; i++){
	        
	        s = s + (vetor[i] - vetor[(vetor.length - 1) - i]) * (vetor[i] - vetor[(vetor.length - 1) - i]);
	    }
	    
	    System.out.println("Valor de S = " + s);
	    
	      ler.close();
	}
}
