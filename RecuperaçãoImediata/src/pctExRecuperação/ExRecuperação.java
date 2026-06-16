package pctExRecuperação;

public class ExRecuperação {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner receba = new Scanner(System.in);
		String[] nomes = new String[5];
		double[][] notas = new double[5][2];
		int qtd, aprovados = 0;
	    double somaMedias = 0;
		System.out.print("Quantidade de alunos (até 5): ");
		qtd = receba.nextInt();
	    receba.nextLine();
		for (int i = 0; i < qtd; i++) {
		System.out.print("Nome do aluno: ");
		nomes[i] = receba.nextLine();
		System.out.print("Nota 1: ");
		notas[i][0] = receba.nextDouble();
		System.out.print("Nota 2: ");
		notas[i][1] = receba.nextDouble();
		 receba.nextLine();

		        }

		        System.out.println("\n Resultados ");

		        for (int i = 0; i < qtd; i++) {

		            double media = (notas[i][0] + notas[i][1]) / 2;

		            somaMedias += media;

		            System.out.print(nomes[i] + " Média: " + media + " - ");

		            if (media >= 7) {

		                System.out.println("Aprovado");

		                aprovados++;

		            } else if (media >= 5) {

		                System.out.println("Recuperação");

		            } else {

		                System.out.println("Reprovado");

		            }

		        }

		        System.out.println("\nAprovados: " + aprovados);

		        System.out.println("Média geral da turma: " + (somaMedias / qtd));

		        receba.close();

		    }

		}
		 
		

