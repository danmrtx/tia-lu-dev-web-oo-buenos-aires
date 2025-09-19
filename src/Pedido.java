// Arquivo: Pedido.java
import java.util.ArrayList;

public class Pedido {
    Cliente cliente;
    ArrayList<ItemCardapio> itensDoPedido;

    // Construtor: todo pedido precisa de um cliente para ser criado
    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.itensDoPedido = new ArrayList<>(); // A lista de itens começa vazia
    }

    // Método para adicionar um item na lista do pedido
    public void adicionarItem(ItemCardapio item) {
        this.itensDoPedido.add(item);
    }

    // Método para calcular e retornar o valor total do pedido
    public double getValorTotal() {
        double total = 0.0;
        for (ItemCardapio item : itensDoPedido) {
            total += item.preco; // Soma o preço de cada item da lista
        }
        return total;
    }

    // Método para exibir um resumo formatado do pedido
    public void mostrarResumo() {
        System.out.println("\n--- Resumo do Pedido ---");
        System.out.println("Cliente: " + this.cliente.nome);
        System.out.println("Itens:");
        for (ItemCardapio item : itensDoPedido) {
            System.out.println("- " + item.nome + " (R$ " + String.format("%.2f", item.preco) + ")");
        }
        System.out.println("------------------------");
        System.out.println("Valor Total: R$ " + String.format("%.2f", getValorTotal()));
        System.out.println("------------------------");
    }
}