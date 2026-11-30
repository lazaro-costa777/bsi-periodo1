/******************************************************************************

Crie um programa em Java que escreva o seguinte Menu:

		         Menu de Opções:
       	       1.	Preencher Vetores
                2.	Listar Vetores
                3.	Gerar Vetor Multiplicação
                4. Quantidade de Números Primos
                5.  Maior Número
                6.	Sair
          Digite a Opção desejada:

Observações: 
 	obs1: Serão dois vetores A e B inteiros lidos com no máximo 50 elementos cada.
 	 O tamanho efetivo de cada vetor deverá ser passado pelo usuário;
	obs2: Na opção 3, caso a quantidade de elementos do vetor seja iguais, 
	 deverá ser gerado um terceiro vetor formado pela multiplicação de AxB;
    obs3: Na opção 4 e 5 leve em consideração o conjunto de valores formado pelos 
     dois vetores.
		

*******************************************************************************/
import java.util.Scanner;
public class OperacoesVetores
{
	public static void main(String[] args) {
	    Scanner ler = new Scanner(System.in);
	    int[] a = new int[50];
	    int[] b = new int[50];
	    int[] multi = new int[50];
	    int qtd = 0;
	    int qtd2 = 0;
	    int opcao = 0;
	    int qtd_multi = 0;
	    
	   do{
		System.out.println("//////////");
		System.out.println("   MENU   ");
		System.out.println("//////////");
		System.out.print(" Menu de Opções:\n" +
		 "  1.	Preencher Vetores \n" + 
		 "  2.	Listar Vetores  \n"   + 
		 "  3.	Gerar Vetor Multiplicação \n" + 
		 "  4.  Quantidade de Números Primos \n" + 
		 "  5.  Maior Número \n" + 
		 "  6.	Sair \n" + 
		 " Digite a Opção desejada: ");
		 opcao = ler.nextInt();
		 
		  switch(opcao){
		      
		      case 1:
		          System.out.println("// PRIMEIRO VETOR // \n");
		          System.out.println("Entre com a quantidade de índices que devem ser preenchidos(0< quantidade <50): ");
		          qtd = ler.nextInt();
		          if(qtd <= 0 || qtd > 50){
		              System.out.println(" por favor, entre com uma quantidade válida( entre 1 e 50).");
		          
		          }else{
		              for(int i = 0; i < qtd; i++){
		                  System.out.println("entre com o " + (i + 1) + "º número: ");
		                  a[i] = ler.nextInt();
		                  
		              }
		              System.out.print(" Primeiro vetor preenchido.\n");
		          }
		          System.out.println("// SEGUNDO VETOR // \n");
		          System.out.println("Entre com a quantidade de índices que devem ser preenchidos(0< quantidade <50): ");
		          qtd2 = ler.nextInt();
		          if(qtd2 <= 0 || qtd2 > 50){
		              System.out.println(" por favor, entre com uma quantidade válida.");
		              
		          }else{
		              for(int f = 0; f < qtd2; f++){
		                  System.out.println("entre com o " + (f + 1) + "º número: ");
		                  b[f] = ler.nextInt();
		              }
		              System.out.print(" Segundo vetor preenchido.\n");
		          }
		           qtd_multi = 0;
		          break;
		          
		  
		          case 2:
		              if(qtd == 0 && qtd2 == 0 ){
		                  System.out.println("Nenhum vetor preenchido.");
		                  
		              }else{
		            System.out.println("|| LISTA DO PRIMEIRO VETOR ||\n");
		             for(int i = 0; i < qtd; i++){
		                 System.out.println("vetor A[" + i + "]: " + a[i]);
		             }
		             
		              System.out.println("|| LISTA DO SEGUNDO VETOR ||\n");
		             for(int j = 0; j < qtd2; j++){
		                 System.out.println("vetor B[" + j + "]: " + b[j]);
		             }
		              }
		             break;
		              
		             case 3:
		                 if( qtd == 0 && qtd2 == 0){
		                     System.out.println("Nenhum vetor preenchido.");
		                 }else{
		                     if(qtd != qtd2){
		                         System.out.println("opção impossibilitada. Vetor A tem " + qtd +" elementos e o vetor B tem" + qtd2 + "elementos.");
		                     }else{
		                         qtd_multi = qtd;
		                         for(int i = 0; i < qtd_multi; i++){
		                            multi[i] = a[i] * b[i];
		                            System.out.println("vetor multi[" + i + "] = " + multi[i]);
		                            }
		                     }
		                 }
		                 break;
		                 
		                 case 4:
		                     int primo = 0;
		                    if( qtd == 0 && qtd2 == 0){
		                     System.out.println("Nenhum vetor preenchido.");
		                 }else{
		                     // contagem dos numeros primos do primeiro vetor.
		                     for( int i = 0; i < qtd; i++){
		                         int n_primo = 0;
		                         for(int j = 1; j <= a[i]; j++){
		                             if((a[i] % j) == 0 ){
		                               n_primo++;  
		                             }
		                             }
		                             if( n_primo == 2){
		                                 primo++;
		                             }
		                         }
		                         
		                       // contagem dos numeros primos do segundo vetor.
		                     for( int i = 0; i < qtd2; i++){
		                         int n_primo = 0;
		                         for(int j = 1; j <= b[i]; j++){
		                             if((b[i] % j) == 0 ){
		                               n_primo++;  
		                             }
		                         }
		                         if( n_primo == 2){
		                                 primo++;
		                             }
		                         }
		                         
		                     
		                     if( qtd == qtd2 && qtd_multi > 0){
		                           // contagem dos numeros primos do terceiro vetor.
		                     for( int i = 0; i < qtd; i++){
		                         int n_primo = 0;
		                         for(int j = 1; j <= multi[i]; j++){
		                             if((multi[i] % j) == 0 ){
		                               n_primo++;  
		                             }
		                         }
		                         if( n_primo == 2){
		                                 primo++;
		                             }
		                         
		                     }
		                     }
		                     
		                     System.out.println("Quantidade de números primos: " + primo);
		                 }
		                 break;
		                 
		                 case 5:
		                     if( qtd == 0 && qtd2 == 0){
		                         System.out.println("Nenhum vetor preenchido.");
		                     }else{
		                     int maior = (qtd > 0) ? a[0] : b[0];
		                     
		                     // maior valor do primeiro vetor.
		                     for(int i = 0; i < qtd; i++){
		                         if( a[i] > maior){
		                             maior = a[i];
		                         }
		                     }
		                      // maior valor do segundo vetor.
		                     for(int i = 0; i < qtd2; i++){
		                         if( b[i] > maior){
		                             maior = b[i];
		                         }
		                     }
		                      // maior valor do segundo vetor.
		                      if(qtd == qtd2 && qtd_multi > 0 ){
		                     for(int i = 0; i < qtd; i++){
		                         if( multi[i] > maior){
		                             maior = multi[i];
		                         }
		                     }
		                  }
		                      System.out.println("maior número: " + maior);
		                   }
		                    
		                     break;
		                     
		                     case 6:
		                         System.out.println("Saindo do programa...");
		                         break;
		                         
		                     default:
		                         
		                          System.out.println("Opção inválida! Tente novamente.");
		                          
		                     }
		                  break;
		  }  
		     
		 }while( opcao != 6);
		 
		 ler.close();
	}
}
