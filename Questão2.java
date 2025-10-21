import java.util.Arrays;

class Aluno {
    int matricula;
    String nome;
    
    public Aluno(int mat, String n) {
        this.matricula = mat;
        this.nome = n;
    }

    @Override
    public String toString() {
        return nome + " (Matrícula: " + matricula + ")";
    }
}

class BuscaEstudantes {
    private int contador;

    
    public void ordenarPorMatricula(Aluno[] lista) {
        quickSort(lista, 0, lista.length - 1);
        System.out.println("Lista ordenada com QuickSort!");
    }

    private void quickSort(Aluno[] lista, int inicio, int fim) {
        if (inicio < fim) {
            int indicePivo = particionar(lista, inicio, fim);
            quickSort(lista, inicio, indicePivo - 1);
            quickSort(lista, indicePivo + 1, fim);
        }
    }

    private int particionar(Aluno[] lista, int inicio, int fim) {
        int pivoMatricula = lista[fim].matricula;
        int i = (inicio - 1);

        for (int j = inicio; j < fim; j++) {
            if (lista[j].matricula < pivoMatricula) {
                i++;
                Aluno temp = lista[i];
                lista[i] = lista[j];
                lista[j] = temp;
            }
        }
        
        Aluno temp = lista[i + 1];
        lista[i + 1] = lista[fim];
        lista[fim] = temp;

        return i + 1;
    }
    
    
    public Aluno buscarIterativo(Aluno[] lista, int matBusca) {
        contador = 0;
        int inicio = 0;
        int fim = lista.length - 1;

        while (inicio <= fim) {
            contador++;
            int meio = inicio + (fim - inicio) / 2;

            if (lista[meio].matricula == matBusca) {
                return lista[meio];
            } else if (lista[meio].matricula < matBusca) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
        return null;
    }

    
    public Aluno buscarRecursivo(Aluno[] lista, int matBusca) {
        contador = 0;
        return buscarRecursivoMetodo(lista, matBusca, 0, lista.length - 1);
    }
    
    private Aluno buscarRecursivoMetodo(Aluno[] lista, int matBusca, int inicio, int fim) {
        contador++;

        if (inicio > fim) {
            return null;
        }

        int meio = inicio + (fim - inicio) / 2;

        if (lista[meio].matricula == matBusca) {
            return lista[meio];
        } else if (lista[meio].matricula < matBusca) {

            return buscarRecursivoMetodo(lista, matBusca, meio + 1, fim);
        } else {a
            return buscarRecursivoMetodo(lista, matBusca, inicio, meio - 1);
        }
    }

    

    public int encontrarPosicao(Aluno[] lista, int novaMatricula) {
        int inicio = 0;
        int fim = lista.length - 1;
        int posicaoCorreta = lista.length;

        while (inicio <= fim) {
            int meio = inicio + (fim - inicio) / 2;

            if (lista[meio].matricula == novaMatricula) {
                return meio;
            } else if (lista[meio].matricula > novaMatricula) {
                posicaoCorreta = meio;
                fim = meio - 1;
            } else {

                inicio = meio + 1;
            }
        }
        return posicaoCorreta;
    }
    
    public int getCompracoes() {
        return contador;
    }
}


public class SistemaBuscaSimples {
    public static void main(String[] args) {
        
        Aluno[] listaAlunos = {
            new Aluno(55, "João"),
            new Aluno(12, "Maria"),
            new Aluno(78, "Carlos"),
            new Aluno(34, "Patrícia")
        };
        
        BuscaEstudantes sistema = new BuscaEstudantes();

        System.out.println("Lista inicial (matrículas): " + Arrays.toString(
            Arrays.stream(listaAlunos).mapToInt(a -> a.matricula).toArray()
        ));


        sistema.ordenarPorMatricula(listaAlunos);
        System.out.println("Lista ordenada (matrículas): " + Arrays.toString(
            Arrays.stream(listaAlunos).mapToInt(a -> a.matricula).toArray()
        ));
        
        int matExistente = 34;
        int matInexistente = 50;

        System.out.println("\n--- BUSCA ITERATIVA ---");
        Aluno alunoEncontrado = sistema.buscarIterativo(listaAlunos, matExistente);
        if (alunoEncontrado != null) {
            System.out.println("Matrícula " + matExistente + " encontrada: " + alunoEncontrado);
        }
        System.out.println("Total de comparações: " + sistema.getCompracoes());

        sistema.buscarIterativo(listaAlunos, matInexistente);
        System.out.println("Busca por " + matInexistente + " falhou após " + sistema.getCompracoes() + " comparações.");


        System.out.println("\n--- BUSCA RECURSIVA ---");
        alunoEncontrado = sistema.buscarRecursivo(listaAlunos, matExistente);
        if (alunoEncontrado != null) {
            System.out.println("Matrícula " + matExistente + " encontrada: " + alunoEncontrado);
        }
        System.out.println("Total de comparações: " + sistema.getCompracoes());
        
        sistema.buscarRecursivo(listaAlunos, matInexistente);
        System.out.println("Busca por " + matInexistente + " falhou após " + sistema.getCompracoes() + " comparações.");

        
        System.out.println("\n--- POSIÇÃO DE INSERÇÃO ---");
        int novaMatricula1 = 40;
        int pos1 = sistema.encontrarPosicao(listaAlunos, novaMatricula1);
        System.out.println("A matrícula " + novaMatricula1 + " deve ser inserida no índice: " + pos1);
        
        int novaMatricula2 = 90;
        int pos2 = sistema.encontrarPosicao(listaAlunos, novaMatricula2);
        System.out.println("A matrícula " + novaMatricula2 + " deve ser inserida no índice: " + pos2); 
    }
}