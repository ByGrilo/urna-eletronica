import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Classe que representa um candidato
class Candidato {
    private String nome;
    private int numero;
    private int votos;

    public Candidato(String nome, int numero) {
        this.nome = nome;
        this.numero = numero;
        this.votos = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getNumero() {
        return numero;
    }

    public int getVotos() {
        return votos;
    }

    public void adicionarVoto() {
        votos++;
    }
}

// Classe principal do sistema de votação
class Urna {
    private List<Candidato> senadores = new ArrayList<>();
    private List<Candidato> presidentes = new ArrayList<>();
    private int votosBrancos = 0;
    private int votosNulos = 0;

    public Urna() {
        carregarCandidatos();
    }

    private void carregarCandidatos() {
        // Senadores
        senadores.add(new Candidato("Agenor (MDB)", 150));
        senadores.add(new Candidato("Fabrício Rosa (PSOL)", 500));
        senadores.add(new Candidato("Jorge Kajuru (PRP)", 444));
        senadores.add(new Candidato("Lúcia Vânia (PSB)", 405));
        senadores.add(new Candidato("Luis César Bueno (PT)", 135));
        senadores.add(new Candidato("Marconi Perillo (PSDB)", 456));
        senadores.add(new Candidato("Professor Alessandro Aquino (PCO)", 290));
        senadores.add(new Candidato("Professora Geli (PT)", 131));
        senadores.add(new Candidato("Professora Magda Borges (PCB)", 210));
        senadores.add(new Candidato("Santana Pires (Patriota)", 510));
        senadores.add(new Candidato("Vanderlan (PP)", 111));
        senadores.add(new Candidato("Wilder Morais (DEM)", 251));

        // Presidentes
        presidentes.add(new Candidato("Bolsonaro", 17));
        presidentes.add(new Candidato("Haddad", 13));
        presidentes.add(new Candidato("Ciro", 12));
        presidentes.add(new Candidato("Boulos", 50));
        presidentes.add(new Candidato("Cabo Daciolo", 51));
        presidentes.add(new Candidato("Marina Silva", 18));
        presidentes.add(new Candidato("Geraldo Alckmin", 45));
        presidentes.add(new Candidato("Álvaro Dias", 19));
        presidentes.add(new Candidato("Henrique Meirelles", 15));
        presidentes.add(new Candidato("João Amoedo", 30));
    }

    public void iniciarVotacao() {
        Scanner entrada = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n===== URNA ELETRÔNICA - ESTADO DE GOIÁS =====");
            System.out.println("1 - Votar para SENADOR");
            System.out.println("2 - Votar para PRESIDENTE");
            System.out.println("3 - Exibir resultado parcial");
            System.out.println("0 - Encerrar votação");
            System.out.print("Escolha uma opção: ");
            int opcao = entrada.nextInt();

            switch (opcao) {
                case 1 -> votar(senadores, "Senador");
                case 2 -> votar(presidentes, "Presidente");
                case 3 -> exibirResultados();
                case 0 -> {
                    continuar = false;
                    exibirResultados();
                    System.out.println("\nEncerrando votação... Obrigado por participar!");
                }
                default -> System.out.println("Opção inválida. Tente novamente!");
            }
        }
        entrada.close();
    }

    private void votar(List<Candidato> lista, String cargo) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- Votação para " + cargo.toUpperCase() + " ---");
        for (Candidato c : lista) {
            System.out.printf("%-30s Nº %d%n", c.getNome(), c.getNumero());
        }

        System.out.print("Digite o número do candidato (0 = BRANCO): ");
        int numero = sc.nextInt();

        if (numero == 0) {
            votosBrancos++;
            System.out.println("Voto em BRANCO registrado.");
            return;
        }

        boolean encontrado = false;
        for (Candidato c : lista) {
            if (c.getNumero() == numero) {
                c.adicionarVoto();
                System.out.println("Voto confirmado em " + c.getNome());
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            votosNulos++;
            System.out.println("Número inválido! Voto NULO registrado.");
        }
    }

    private void exibirResultados() {
        int totalValidos = calcularTotalValidos();
        System.out.println("\n===== RESULTADOS PARCIAIS =====");
        System.out.println("----- SENADOR -----");
        mostrarCandidatos(senadores);
        System.out.println("\n----- PRESIDENTE -----");
        mostrarCandidatos(presidentes);

        System.out.println("\nTotal de votos BRANCOS: " + votosBrancos);
        System.out.println("Total de votos NULOS: " + votosNulos);

        double percBrancos = totalValidos > 0 ? (votosBrancos * 100.0 / totalValidos) : 0;
        double percNulos = totalValidos > 0 ? (votosNulos * 100.0 / totalValidos) : 0;

        System.out.printf("Percentual de BRANCOS: %.2f%% %n", percBrancos);
        System.out.printf("Percentual de NULOS: %.2f%% %n", percNulos);
    }

    private void mostrarCandidatos(List<Candidato> lista) {
        for (Candidato c : lista) {
            System.out.printf("%-30s | Nº %3d | Votos: %d%n", c.getNome(), c.getNumero(), c.getVotos());
        }
    }

    private int calcularTotalValidos() {
        int total = 0;
        for (Candidato c : senadores) total += c.getVotos();
        for (Candidato c : presidentes) total += c.getVotos();
        return total;
    }
}

public class UrnaEletronica {
    public static void main(String[] args) {
        Urna urna = new Urna();
        urna.iniciarVotacao();
    }
}
