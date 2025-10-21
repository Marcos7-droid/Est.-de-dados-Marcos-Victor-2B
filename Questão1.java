import java.util.Scanner;

1. Classe Produto
class Produto {
    int codigo;
    String nome;
    Produto esquerda;
    Produto direita;


    public Produto(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
        this.esquerda = null;
        this.direita = null;
    }

    Override
    public String toString() {
        return "Código: " + codigo + ", Nome: " + nome;
    }
}

class CatalogoABB {
    private Produto raiz;

    public CatalogoABB() {
        this.raiz = null;
    }

    public void inserir(int codigo, String nome) {
        Produto novoProduto = new Produto(codigo, nome);
        raiz = inserirRecursivo(raiz, novoProduto);
    }

    private Produto inserirRecursivo(Produto noAtual, Produto novoProduto) {
        if (noAtual == null) {
            return novoProduto;
        }

        if (novoProduto.codigo < noAtual.codigo) {

            noAtual.esquerda = inserirRecursivo(noAtual.esquerda, novoProduto);
        } else if (novoProduto.codigo > noAtual.codigo) {
            noAtual.direita = inserirRecursivo(noAtual.direita, novoProduto);
        } else {
            System.out.println("Produto com código " + novoProduto.codigo + " já existe e foi ignorado.");
            return noAtual;
        }

        return noAtual;
    }

    public Produto buscar(int codigo) {
        return buscarRecursivo(raiz, codigo);
    }

    private Produto buscarRecursivo(Produto noAtual, int codigo) {
        if (noAtual == null) {
            return null;
        }

        if (codigo == noAtual.codigo) {
            return noAtual;
        }

        if (codigo < noAtual.codigo) {
            return buscarRecursivo(noAtual.esquerda, codigo);
        } else {
            return buscarRecursivo(noAtual.direita, codigo);
        }
    }

    public Produto encontrarMinimo() {
        if (raiz == null) {
            return null;
        }
        Produto noAtual = raiz;
        while (noAtual.esquerda != null) {
            noAtual = noAtual.esquerda;
        }
        return noAtual;
    }

    public Produto encontrarMaximo() {
        if (raiz == null) {
            return null;
        }
        Produto noAtual = raiz;
        while (noAtual.direita != null) {
            noAtual = noAtual.direita;
        }
        return noAtual;
    }
    
    public void imprimirEmOrdem() {
        System.out.print("Catálogo em ordem (códigos): ");
        imprimirInOrder(raiz);
        System.out.println();
    }
    
    private void imprimirInOrder(Produto no) {
        if (no != null) {
            imprimirInOrder(no.esquerda);
            System.out.print(no.codigo + " ");
            imprimirInOrder(no.direita);
        }
    }
}

public class SistemaCatalogo {

    public static void main(String[] args) {
        CatalogoABB catalogo = new CatalogoABB();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- Catálogo de Produtos (ABB) ---");
            System.out.println("1. Inserir Produto");
            System.out.println("2. Buscar Produto por Código");
            System.out.println("3. Encontrar Produto com Menor Código");
            System.out.println("4. Encontrar Produto com Maior Código");
            System.out.println("5. Imprimir Catálogo (Ordem Crescente de Códigos)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            try {
                opcao = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
                opcao = -1;
                continue;
            }
            scanner.nextLine(); 
            switch (opcao) {
                case 1:
                    System.out.print("Digite o código do produto (inteiro): ");
                    int cod = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Digite o nome do produto: ");
                    String nome = scanner.nextLine();
                    catalogo.inserir(cod, nome);
                    System.out.println("Produto inserido com sucesso!");
                    break;
                case 2:
                    System.out.print("Digite o código do produto para buscar: ");
                    int codBusca = scanner.nextInt();
                    Produto encontrado = catalogo.buscar(codBusca);
                    if (encontrado != null) {
                        System.out.println("PRODUTO ENCONTRADO: " + encontrado);
                    } else {
                        System.out.println("Produto com código " + codBusca + " NÃO encontrado.");
                    }
                    break;
                case 3:
                    Produto min = catalogo.encontrarMinimo();
                    if (min != null) {
                        System.out.println("MENOR CÓDIGO (Produto Mínimo): " + min);
                    } else {
                        System.out.println("Catálogo vazio.");
                    }
                    break;
                case 4:
                    Produto max = catalogo.encontrarMaximo();
                    if (max != null) {
                        System.out.println("MAIOR CÓDIGO (Produto Máximo): " + max);
                    } else {
                        System.out.println("Catálogo vazio.");
                    }
                    break;
                case 5:
                    catalogo.imprimirEmOrdem();
                    break;
                case 0:
                    System.out.println("Saindo do sistema. Até mais!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}