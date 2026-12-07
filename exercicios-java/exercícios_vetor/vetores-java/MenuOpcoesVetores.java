/******************************************************************************

Crie um programa em Java que escreva o seguinte Menu:

		         Menu de Opções:
       	       1.	Preencher Vetores
                2.	Listar Vetores
                3.	Gerar Vetor Multiplicação
                4.  Quantidade de Números Primos
                5.  Maior Número
				6.  Gerar Vetor Interseção
				7. Gerar Vetor Acima da Média
				8. Gerar Vetor UNIÃO (A U B)
                9.	Sair
          Digite a Opção desejada:

Observações: 
 	obs1: Serão dois vetores A e B inteiros lidos com no máximo 50 elementos cada.
 	O tamanho efetivo de cada vetor deverá ser passado pelo usuário;
	obs2: Na opção 3, caso a quantidade de elementos do vetor seja iguais, deverá
	ser gerado um terceiro vetor formado pela multiplicação de AxB;
    obs3: Na opção 4 e 5 leve em consideração o conjunto de valores formado pelos dois vetores;
    Obs4: Na opção 6, o programa deverá gerar um vetor resultante formado pela interseção dos elementos dos Vetores A e B;
    Obs5: Na opção 7 o programa deverá gerar um vetor resultante formado pelos elementos
    que são acima da média dos vetores A e B. Portanto, para achar a média, leve em consideração os dois vetores;
    Obs6: Na opção 8, o programa deverá gerar um vetor resultante formado pela UNIÃO dos elementos dos Vetores A e B (AUB).
		

*******************************************************************************/
import java.util.Scanner;
public class MenuOpcoesVetores
{
	public static void main(String[] args) {
	    Scanner ler = new Scanner(System.in);
	    int[] A = new int[50];
	    int[] B = new int[50];
	    int[] multi = new int[50];
	    byte opcao;
	    int qtd_A = 0;
	    int qtd_B = 0;
	    int primo = 0;
	     boolean eprimo;
	    int maior = 0;
	    int[] inter = new int[50];
	    do{
	        System.out.println(" || MENU || "    +
	        "\n\n"                               +
	        "1.	Preencher Vetores \n "           +
	        "2.	Listar Vetores \n"               +
	        "3.	Gerar Vetor Multiplicação \n"    +
	        "4. Quantidade de Números Primos \n" +
	        "5. Maior Número \n"                 +
	        "6. Gerar Vetor Interseção \n"       +
	        "7. Gerar Vetor Acima da Média \n"   +
	        "8. Gerar Vetor UNIÃO (A U B) \n"    +
	        "9.	Sair \n"                         +
	        "Digite a Opção desejada: ");
	        opcao = ler.nextByte();
	        
	       switch(opcao){
	           
	           case 1:
	               do{
	                    System.out.println(" || PREENCHIMENTO DO 1º VETOR || \n");
	                   System.out.println(" Entre com o tamanho do  primeiro vetor: ");
	                   qtd_A = ler.nextInt();
	               }while( qtd_A <= 0 | qtd_A > 50);
	               for(int i = 0; i < qtd_A; i++){
	                    System.out.println("Entre com o " + (i + 1) + "º número: ");
	                    A[i] = ler.nextInt();
	               }
	       
	       System.out.println("1º vetor preenchido.\n");
	       
	       do{
	                    System.out.println(" || PREENCHIMENTO DO 2º VETOR || \n");
	                   System.out.println(" Entre com o tamanho do  segundo vetor: ");
	                   qtd_B = ler.nextInt();
	       }while( qtd_B <= 0 | qtd_B > 50);
	               for(int i = 0; i < qtd_B; i++){
	                    System.out.println("Entre com o " + (i + 1) + "º número: ");
	                    B[i] = ler.nextInt();
	               }
	       
	         System.out.println("2º vetor preenchido.\n"); 
	         break;
	              
	           case 2:
	               if(qtd_A == 0){
	                   System.out.println(" por favor preencha o primeiro vetor.");
	                   break;
	               }else{
	        System.out.println("|| PRIMEIRO VETOR ||\n"); 
	         for(int i = 0; i < qtd_A; i++){
	            System.out.println("Vetor[" + i + "] = " + A[i]);
	         }
	        }
	        if(qtd_B == 0){
	            System.out.println(" por favor, preencha o segundo vetor.");
	            break;
	        }else{
	        System.out.println("|| SEGUNDO VETOR ||\n"); 
	         for(int i = 0; i < qtd_B; i++){
	            System.out.println("Vetor[" + i + "] = " + B[i]);
	         }
	        }
	        break;
	        
	        case 3:
	            if(qtd_A == 0){
	                   System.out.println(" por favor preencha o primeiro vetor.");
	                   break;
	               }
	               
	        if( qtd_A != qtd_B){
	            System.out.println(" função indisponível. os vetores precisam ter o mesmo tamanho.");
	            break;
	        }
	          if( qtd_A == 0 | qtd_B == 0){
	              System.out.println(" por favor, preencha os vetores.");
	              break;
	          }  
	           System.out.println("|| VETOR MULTIPLICAÇÃO ||\n"); 
	           for(int i = 0; i < qtd_A; i++){
	               multi[i] = A[i] * B[i];
	           System.out.println(" Mult[" + i +"] = " + multi[i]);
	           }
	        break;
	        
	        case 4:
	         if( qtd_A == 0 | qtd_B == 0){
	              System.out.println(" por favor, preencha os vetores.");
	              break; 
	         }
	         primo = 0;
	         // chegagem do primeiro vetor.
	         for(int i = 0; i < qtd_A; i++){
	             int valor = A[i];
	             eprimo = valor > 1;
	             for(int j = 2; j < valor; j++){
	                 if(valor % j == 0){
	                     eprimo = false;
	                 }
	             }
	             if(eprimo){
	                      primo++;
	                 }
	         }
	        // chegagem do segundo vetor.
	       for(int i = 0; i < qtd_B; i++){
	             int valor = B[i];
	             eprimo = valor > 1;
	             for(int j = 2; j < valor; j++){
	                 if(valor % j == 0){
	                     eprimo = false;
	                 }
	             }
	             if(eprimo){
	                      primo++;
	                 }
	         }
	         System.out.println(" quantidade de números primos: " + primo);
	         break;
	         
	         case 5:
	          if( qtd_A == 0 | qtd_B == 0){
	              System.out.println(" por favor, preencha os vetores.");
	              break;
	          }
	             maior = A[0];
	             // checagem do primeiro vetor.
	             for(int i = 1; i < qtd_A; i++){
	                 if(A[i] > maior){
	                     maior = A[i];
	                 }
	             }
	             // checagem do segundo vetor.
	             for(int i = 0; i < qtd_B; i++){
	                 if(B[i] > maior){
	                     maior = B[i];
	                 }
	             }
	            System.out.println(" maior número: " + maior);
	            break;
	            
	            case 6:
	                if( qtd_A == 0 | qtd_B == 0){
	              System.out.println(" por favor, preencha os vetores.");
	              break;
	          }
	          int qtd_inter = 0;
	          
	          for(int i = 0; i < qtd_A; i++){
	              boolean tememB = false;
	              for(int j = 0; j < qtd_B; j++){
	                  if(A[i] == B[j]){
	                      tememB = true;
	                      break;
	                  }
	              }
	              if(tememB){
	                  boolean jaexiste = false;
	                  for(int k = 0; k < qtd_inter; k++){
	                      if(inter[k] == A[i]){
	                          jaexiste = true;
	                          break;
	                      }
	                  }
	                  if(!jaexiste){
	                      inter[qtd_inter] = A[i];
	                      qtd_inter++;
	                  }
	              }
	          }
	        System.out.println("|| VETOR INTERSEÇÃO ||");
             if (qtd_inter == 0) {
               System.out.println("Não há elementos em comum.");
             } else {
              for (int i = 0; i < qtd_inter; i++) {
               System.out.println("Inter[" + i + "] = " + inter[i]);
              }
             }
              break;
             
             case 7:
                  if( qtd_A == 0 | qtd_B == 0){
	              System.out.println(" por favor, preencha os vetores.");
	              break;
	          }
	          double media = 0;
	          double total = 0;
	          int[] acima_media = new int[(qtd_A + qtd_B)];
	          int qtd_acima = 0;
	          
	          for(int i = 0; i < qtd_A; i++){
	              total += A[i];
	          }
	          for(int j = 0; j < qtd_B; j++){
	              total += B[j];
	          }
	          media = total / (qtd_A + qtd_B);
	          
	          for(int k = 0; k < qtd_A; k++){
	              if( A[k] > media){
	                  acima_media[qtd_acima] = A[k];
	                  qtd_acima++;
	              }
	          }
	          for(int k = 0; k < qtd_B; k++){
	              if( B[k] > media){
	                  acima_media[qtd_acima] = B[k];
	                  qtd_acima++;
	              }
	          }
	          
	           System.out.println("Média dos vetores: " + media);
	           System.out.println("|| VETOR ACIMA DA MÉDIA ||");
	           if (qtd_acima == 0) {
                System.out.println("Nenhum elemento está acima da média.");
	           }else{
	            for(int i = 0; i < qtd_acima; i++){
	               System.out.println("vetor[" + i + "] = " + acima_media[i]);
	            }
	           }
	         break;
	         
	         case 8: 
	             if( qtd_A == 0 | qtd_B == 0){
	              System.out.println(" por favor, preencha os vetores.");
	               break;
	             }
	             int[] uniao = new int[qtd_A + qtd_B];
	             int qtd_uniao = 0;
	             
	             // Adiciona elementos de A sem duplicar
	             for(int i = 0; i < qtd_A; i++){
	                 boolean uniaotem = false;
	                 for(int j = 0; j < qtd_uniao; j++){
	                     if(uniao[j] == A[i]){
	                        uniaotem = true;
	                        break;
	                     }
	                 }
	                 if(!uniaotem){
	                     uniao[qtd_uniao] = A[i];
	                     qtd_uniao++;
	                     
	                 }
	             }
	             // Adiciona elementos de B sem duplicar
	             for(int i = 0; i < qtd_B; i++){
	                 boolean uniaotem = false;
	                 for(int j = 0; j < qtd_uniao; j++){
	                     if(uniao[j] == B[i]){
	                         uniaotem = true;
	                         break;
	                     }
	                     }
	                     if(!uniaotem){
	                         uniao[qtd_uniao] = B[i];
	                         qtd_uniao++;
	                     }
	                 }
	                 System.out.println("|| VETOR UNIÃO (A U B) ||");
                     for (int i = 0; i < qtd_uniao; i++) {
                      System.out.println("Uniao[" + i + "] = " + uniao[i]);
                     }
                       break;
                    
	         case 9:
	             System.out.println("Encerrando o programa...");
                  break;
                  
             default:
                  System.out.println("Opção inválida. Tente novamente.");
                    break;
	       }
	        
	    }while(opcao != 9);
	    
	    ler.close();
		
	}
}
