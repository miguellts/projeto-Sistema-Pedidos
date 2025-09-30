package sistema;
import java.time.LocalDate;//
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int numero;
    private LocalDate data;
    private String status;
    private List<ItemPedido> itens;
    private Cliente cliente;//agregação
    private IPagamento metodoPagamento;//composição
        
public Pedido(int numero, LocalDate data, String status, Cliente cliente, IPagamento metodoPagamento){
    this.numero = numero;
    this.data = data;
    this.status = status;
    this.itens = new ArrayList<>();
    this.cliente = cliente;
    this.metodoPagamento = metodoPagamento;
}

public void adicionarItem(Produto produto, int quantidade) {
    ItemPedido item = new ItemPedido(produto, quantidade);
    itens.add(item);
}

public IPagamento getMetodoPagamento() {
    return metodoPagamento;
}

public int getNumero() {
    return numero;
}

public LocalDate getData() {
    return data;
}

public String getStatus() {
    return status;
}
public Cliente getCliente() {
    return cliente;
}


public double calcularTotal() {
    double total = 0.0;
    for (ItemPedido item : itens) {
        total += item.getSubtotal();
    }
    return total;
}

public void setMetodoPagamento(IPagamento metodoPagamento) {
    this.metodoPagamento = metodoPagamento;
}

public void setNumero(int numero) {
    this.numero = numero;
}

public void setData(LocalDate data) {
    this.data = data;
}

public void setStatus(String status) {
    this.status = status;
}
}