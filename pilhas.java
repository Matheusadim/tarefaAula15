import java.util.Random;

public class pilhas {

    static class No {
        int dado;
        No anterior;

        public No(int dado) {
            this.dado = dado;
        }
    }

    static class PilhaDinamica {
        No topo;

        public void push(int dado) {
            No novo = new No(dado);
            novo.anterior = topo;
            topo = novo;
        }

        public int pop() {
            if (topo == null) return -1;
            int valor = topo.dado;
            topo = topo.anterior;
            return valor;
        }

        public boolean isEmpty() {
            return topo == null;
        }

        public void imprimir(String nome) {
            System.out.println(nome + ":");
            No atual = topo;
            while (atual != null) {
                System.out.println(atual.dado);
                atual = atual.anterior;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Random random = new Random();
        PilhaDinamica p1 = new PilhaDinamica();
        PilhaDinamica p2 = new PilhaDinamica();
        PilhaDinamica p3 = new PilhaDinamica();

        System.out.println("--- FASE 1: Sorteio Inicial ---");
        for (int i = 0; i < 100; i++) {
            int num = random.nextInt(9) + 1;
            
            if (num >= 1 && num <= 3) {
                p1.push(num);
            } else if (num >= 4 && num <= 6) {
                p2.push(num);
            } else {
                p3.push(num);
            }
        }

        p1.imprimir("Pilha 1");
        p2.imprimir("Pilha 2");
        p3.imprimir("Pilha 3");

        System.out.println("--- FASE 2: Movimentação ---");
        int rodadas = 0;
        boolean jogoAtivo = true;
        String motivoFim = "Total de sorteios atingido (100)";

        while (rodadas < 100 && jogoAtivo) {
            if (p1.isEmpty()) {
                motivoFim = "A pilha 1 está vazia";
                jogoAtivo = false;
                break;
            }
            if (p2.isEmpty()) {
                motivoFim = "A pilha 2 está vazia";
                jogoAtivo = false;
                break;
            }
            if (p3.isEmpty()) {
                motivoFim = "A pilha 3 está vazia";
                jogoAtivo = false;
                break;
            }

            int alvo = random.nextInt(3) + 1;
            int v1 = -1, v2 = -1;

            if (alvo == 1) {
                v1 = p2.pop();
                v2 = p3.pop();
                if (v1 != -1) p1.push(v1);
                if (v2 != -1) p1.push(v2);
                System.out.println("Sorteado 1: Empilhando os números " + v1 + " e " + v2 + " na Pilha 1");
            } else if (alvo == 2) {
                v1 = p1.pop();
                v2 = p3.pop();
                if (v1 != -1) p2.push(v1);
                if (v2 != -1) p2.push(v2);
                System.out.println("Sorteado 2: Empilhando os números " + v1 + " e " + v2 + " na Pilha 2");
            } else {
                v1 = p1.pop();
                v2 = p2.pop();
                if (v1 != -1) p3.push(v1);
                if (v2 != -1) p3.push(v2);
                System.out.println("Sorteado 3: Empilhando os números " + v1 + " e " + v2 + " na Pilha 3");
            }

            p1.imprimir("Pilha 1");
            p2.imprimir("Pilha 2");
            p3.imprimir("Pilha 3");
            System.out.println("-----------------------");
            
            rodadas++;
        }

        System.out.println("O programa foi encerrado porque: " + motivoFim);
    }
}