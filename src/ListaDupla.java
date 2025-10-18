public class ListaDupla {
     private No inicio;
    private No fim;
    private int tamanho;
    
    public ListaDupla() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }
    
    
    public void insertNoInicio(int valor) {
        No novoNo = new No(valor);
        
        if (inicio == null) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            novoNo.proximo = inicio;
            inicio.anterior = novoNo;
            inicio = novoNo;
        }
        tamanho++;
        System.out.println("Valor " + valor + " inserido no início.");
    }
    
    public void insertNoFinal(int valor) {
        No novoNo = new No(valor);
        
        if (fim == null) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            novoNo.anterior = fim;
            fim.proximo = novoNo;
            fim = novoNo;
        }
        tamanho++;
        System.out.println("Valor " + valor + " inserido no final.");
    }

    public void insertNaPosicao(int pos, int valor) {
        if (pos < 0 || pos > tamanho) {
            System.out.println("Posição inválida! Posição deve estar entre 0 e " + tamanho);
            return;
        }
        
        if (pos == 0) {
            insertNoInicio(valor);
            return;
        }
        
        if (pos == tamanho) {
            insertNoFinal(valor);
            return;
        }
        
        No novoNo = new No(valor);
        No atual;
        
        
        if (pos < tamanho / 2) {

            atual = inicio;
            for (int i = 0; i < pos; i++) {
                atual = atual.proximo;
            }
        } else {
            
            atual = fim;
            for (int i = tamanho - 1; i > pos; i--) {
                atual = atual.anterior;
            }
        }
        
        novoNo.anterior = atual.anterior;
        novoNo.proximo = atual;
        atual.anterior.proximo = novoNo;
        atual.anterior = novoNo;
        
        tamanho++;
        System.out.println("Valor " + valor + " inserido na posição " + pos + ".");
    }
    
    public void removeNoInicio() {
        if (inicio == null) {
            System.out.println("Lista vazia! Não há elementos para remover.");
            return;
        }
        
        int valorRemovido = inicio.valor;
        
        if (inicio == fim) {
            inicio = null;
            fim = null;
        } else {
            inicio = inicio.proximo;
            inicio.anterior = null;
        }
        
        tamanho--;
        System.out.println("Valor " + valorRemovido + " removido do início.");
    }
    
    public void removeNoFinal() {
        if (fim == null) {
            System.out.println("Lista vazia! Não há elementos para remover.");
            return;
        }
        
        int valorRemovido = fim.valor;
        
        if (inicio == fim) {
            inicio = null;
            fim = null;
        } else {
            fim = fim.anterior;
            fim.proximo = null;
        }
        
        tamanho--;
        System.out.println("Valor " + valorRemovido + " removido do final.");
    }
    
    public void removeNaPosicao(int pos) {
        if (inicio == null) {
            System.out.println("Lista vazia! Não há elementos para remover.");
            return;
        }
        
        if (pos < 0 || pos >= tamanho) {
            System.out.println("Posição inválida! Posição deve estar entre 0 e " + (tamanho - 1));
            return;
        }
        
        if (pos == 0) {
            removeNoInicio();
            return;
        }
        
        if (pos == tamanho - 1) {
            removeNoFinal();
            return;
        }
        
        No atual;
        
        if (pos < tamanho / 2) {
            atual = inicio;
            for (int i = 0; i < pos; i++) {
                atual = atual.proximo;
            }
        } else {
            atual = fim;
            for (int i = tamanho - 1; i > pos; i--) {
                atual = atual.anterior;
            }
        }
        
        int valorRemovido = atual.valor;
        
        atual.anterior.proximo = atual.proximo;
        atual.proximo.anterior = atual.anterior;
        
        tamanho--;
        System.out.println("Valor " + valorRemovido + " removido da posição " + pos + ".");
    }
    
    public int tamanho() {
        return tamanho;
    }
    
    public void exibir() {
        if (inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }
        
        No atual = inicio;
        System.out.print("Lista (início → fim): ");
        while (atual != null) {
            System.out.print(atual.valor);
            if (atual.proximo != null) {
                System.out.print(" ⇄ ");
            }
            atual = atual.proximo;
        }
        System.out.println();
        System.out.println("Tamanho da lista: " + tamanho);
    }
    
    public void exibirReverso() {
        if (fim == null) {
            System.out.println("Lista vazia!");
            return;
        }
        
        No atual = fim;
        System.out.print("Lista (fim → início): ");
        while (atual != null) {
            System.out.print(atual.valor);
            if (atual.anterior != null) {
                System.out.print(" ⇄ ");
            }
            atual = atual.anterior;
        }
        System.out.println();
    }
}
