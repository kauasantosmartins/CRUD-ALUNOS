
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class GestaoAluno {

    int i = 0;
    Aluno[] aluno = new Aluno[50];

    Scanner scan = new Scanner(System.in);

    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public void Criar(long id, LocalDate nascimento, String ra, String nome) {
        aluno[i] = new Aluno(id, nascimento, ra, nome);
        i++;
    }

    public void Exibir(String ra) {
        for(i = 0; i < 50; i++) {
            if(aluno[i] != null && ra.equals(aluno[i].GetRa())) {
                System.out.println(aluno[i]);
            }
        }
    }

    public void Excluir(String ra) {
        for(i = 0; i < 50; i++) {
            if(aluno[i] != null && ra.equals(aluno[i].GetRa())) {
                aluno[i] = null;
                System.out.println("Aluno removido!");
                return;
            }
        }

        System.out.println("Aluno não encontrado!");
    }

    public void Atualizar(String ra, Scanner scan) {
        for(i = 0; i < 50; i++) {
            if(aluno[i] != null && ra.equals(aluno[i].GetRa())) {

                System.out.print("Novo nome: ");
                String nome = scan.nextLine();

                System.out.print("Novo ID: ");
                long id = scan.nextLong();
                scan.nextLine();

                System.out.print("Nova Data de nascimento (dd/MM/yyyy): ");
                LocalDate nascimento = LocalDate.parse(scan.nextLine(), formato);

                aluno[i].SetNome(nome);
                aluno[i].SetId(id);
                aluno[i].SetNascimento(nascimento);
                System.out.println("Aluno atualizado!");
                return;
            }
        }

        System.out.println("Aluno não encontrado!");
    }

    public void menu() {

        int opcao = 1;

        while(opcao != 0) {

            System.out.println();
            System.out.println("(C)riar");
            System.out.println("(E)xibir");
            System.out.println("(R)emover");
            System.out.println("(A)tualizar");
            System.out.println("(S)air");

            String textoMaiusculo = scan.nextLine().toUpperCase();
            char letra = textoMaiusculo.charAt(0);

            switch(letra) {

                case 'C':

                    System.out.print("ID: ");
                    long id = scan.nextLong();
                    scan.nextLine();

                    System.out.print("Nascimento (dd/MM/yyyy HH:mm): ");
                    LocalDate nascimento =
                    LocalDate.parse(scan.nextLine(), formato);

                    System.out.print("RA: ");
                    String ra = scan.nextLine();

                    System.out.print("Nome: ");
                    String nome = scan.nextLine();

                    Criar(id, nascimento, ra, nome);

                    break;

                case 'E':

                    System.out.print("Digite o RA: ");
                    ra = scan.nextLine();

                    Exibir(ra);

                    break;

                case 'R':

                    System.out.print("Digite o RA: ");
                    ra = scan.nextLine();

                    Excluir(ra);

                    break;

                case 'A':

                    System.out.print("Digite o RA: ");
                    ra = scan.nextLine();

                    Atualizar(ra, scan);

                    break;

                case 'S':

                    System.exit(0);

                    break;
            }
        }
    }
}



