import java.util.Locale;
import java.util.Scanner;

public class Desafio_Atletas_Java {
  public static void main (String[] args) {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    int quantidadeAtletas, quantidadeHomem = 0, quantidadeMulher = 0;
    double pesoTotalAtletas = 0.0, pesoMedioAtletas, pesoAtletaMaisAlto = 0.0, percentualHomem, somaAlturaMulher = 0.0, alturaMediaMulher;
    String nomeAtletaMaisAlto = null;

    System.out.print("Qual a quantidade de atletas? ");
    quantidadeAtletas = sc.nextInt();

    for (int item = 1; item <= quantidadeAtletas; item++) {
      System.out.printf("Digite os dados do atleta número %d:%n", item);
      System.out.print("Nome: ");
      sc.nextLine(); //Limpa o buffer de leitura para consumir a quebra de linha pendente
      String nome = sc.nextLine(); //Ler o texto inteiro da linha
      System.out.print("Sexo: ");
      char sexo = sc.next().charAt(0);
      while (sexo != 'F' && sexo != 'M') {
        System.out.print("Valor inválido! Favor digitar F ou M: ");
        sexo = sc.next().charAt(0);
      }
      System.out.print("Altura: ");
      double altura = sc.nextDouble();
      while (altura <= 0.0) {
        System.out.print("Valor inválido! Favor digitar um valor positivo: ");
        altura = sc.nextDouble();
      }
      System.out.print("Peso: ");
      double peso = sc.nextDouble();
      while (peso <= 0.0) {
        System.out.print("Valor inválido! Favor digitar um valor positivo: ");
        peso = sc.nextDouble();
      }
      if (sexo == 'F') {
        quantidadeMulher++;
        somaAlturaMulher += altura;
      } else {
        quantidadeHomem++;
      }
      pesoTotalAtletas += peso;
      if (peso > pesoAtletaMaisAlto) {
        pesoAtletaMaisAlto = peso;
        nomeAtletaMaisAlto = nome;
      }
    }
    pesoMedioAtletas = pesoTotalAtletas / quantidadeAtletas;
    if (quantidadeHomem > 0) {
      percentualHomem = ((double) quantidadeHomem / quantidadeAtletas) * 100;
    } else {
      percentualHomem = 0.0;
    }

    System.out.printf("%nRELATÓRIO:%n");
    System.out.printf("Peso médio dos atletas: %.2f%n", pesoMedioAtletas);
    System.out.printf("Atleta mais alto: %s%n", nomeAtletaMaisAlto);
    System.out.printf("Porcentagem de homens: %.1f %%%n", percentualHomem);

    if (quantidadeMulher > 0) {
      alturaMediaMulher = somaAlturaMulher / quantidadeMulher;
      System.out.printf("Altura média das mulheres: %.2f%n", alturaMediaMulher);
    } else {
      System.out.println("Não há mulheres cadastradas");
    }

    sc.close();
  }
}