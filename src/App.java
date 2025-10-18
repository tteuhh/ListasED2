public class App {
    public static void main(String[] args) throws Exception {
        ListaDupla lista = new ListaDupla();
        
        System.out.println("Testando os Métodos:");
        
        System.out.println("Inserções:");
        lista.insertNoInicio(10);
        lista.insertNoInicio(5);
        lista.insertNoFinal(20);
        lista.insertNoFinal(30);
        lista.insertNaPosicao(2, 15);
        lista.insertNaPosicao(0, 1);
        lista.insertNaPosicao(6, 40);
        lista.exibir();
        lista.exibirReverso();
        
        System.out.println("Remoções:");
        lista.removeNoInicio();
        lista.removeNoFinal();
        lista.removeNaPosicao(2);
        lista.exibir();
        lista.exibirReverso();
        
        System.out.println("Operando:");
        lista.insertNaPosicao(1, 25);
        lista.insertNoFinal(35);
        lista.insertNoInicio(2);
        lista.exibir();
        lista.exibirReverso();
        
        System.out.println("Tentaticas de remoção:");
        lista.removeNaPosicao(10); 
        lista.removeNaPosicao(-1); 
        
        System.out.println("Estado final:");
        lista.exibir();
        lista.exibirReverso();
        System.out.println("Tamanho final: " + lista.tamanho());
        
        System.out.println("Removendo os Elementos:");
        while (lista.tamanho() > 0) {
            lista.removeNoInicio();
        }
        lista.exibir();
        
        System.out.println(" Testando a lista vazia:");
        lista.removeNoFinal(); 
        lista.removeNaPosicao(0);
        
        System.out.println("Recriando a lista e testando novamente:");
        lista.insertNoFinal(100);
        lista.insertNoInicio(50);
        lista.insertNaPosicao(1, 75);
        lista.exibir();
        lista.exibirReverso();
    }
    }

