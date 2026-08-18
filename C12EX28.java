// Antônio Bonifácio Marques Junior
package Etapa1;
import java.util.Scanner;
import java.util.ArrayList;
public class C12EX28 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> RAS = new ArrayList<String>();
        ArrayList<String> NOMES = new ArrayList<String>();
        String ra, nome, auxTexto, pesquisa;
        int posicao = 0;
        System.out.println("RA ou 0 para sair: ");
        ra = teclado.nextLine();
        while (!ra.equals("0")) {
            System.out.println("Nome: ");
            nome = teclado.nextLine();
            RAS.add(ra);
            NOMES.add(nome);
            System.out.println("RA ou 0 para sair: ");
            ra = teclado.nextLine();
        }
        for (int rep = 0; rep < NOMES.size() - 1; rep++) {
            for (int aux = 0; aux < NOMES.size() - 1 - rep; aux++) {
                if (NOMES.get(aux).compareToIgnoreCase(NOMES.get(aux + 1)) > 0) {
                    auxTexto = NOMES.get(aux);
                    NOMES.set(aux, NOMES.get(aux + 1));
                    NOMES.set(aux + 1, auxTexto);
                    auxTexto = RAS.get(aux);
                    RAS.set(aux, RAS.get(aux + 1));
                    RAS.set(aux + 1, auxTexto);
                }
            }
        }
        System.out.println("Informe um nome para pesquisar: ");
        pesquisa = teclado.nextLine();
        for (int rep = 0; rep < NOMES.size(); rep++) {
            if (NOMES.get(rep).equalsIgnoreCase(pesquisa)) {
                posicao = rep + 1;
            }
        }
        if (posicao != 0) {
            System.out.println("RA: " + RAS.get(posicao - 1));
            System.out.println("Posição: " + posicao);
        } else {
            System.out.println("NOME NÃO ENCONTRADO");
        }
        teclado.close();
    }
}
