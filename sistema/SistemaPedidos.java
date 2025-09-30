package sistema;
import java.time.LocalDate;//
public class SistemaPedidos {
    public static void main(String[] args) {
        
        Produto teclado = new Produto("Fortrek Teclado Gamer BLACK EAGLE", 100);


        Produto mousePad = new Produto("Mouse Pad Preto", 25);


        Produto mouseDell = new Produto("Mouse Dell sem fio - WM118", 50.00);


        ClientePF Thom = new ClientePF("Thom", "thomyorkerh@gmail.com", "225.456.789-00");
        IPagamento pagamentoCar = new PagamentoCartaoCredito(); 
        /*primeiro pedido */
        Pedido pedido1 = new Pedido(1, LocalDate.now(), "PENDENTE", Thom, pagamentoCar);
        pedido1.adicionarItem(teclado, 1);
        pedido1.adicionarItem(mousePad, 2);
        double total = pedido1.calcularTotal();
        /*verificando se o pedido foi aprovado */
        boolean aprovado1 = pedido1.getMetodoPagamento().processarPagamento(total);
        if (aprovado1 == false) {
            System.out.println("Pedido 1 não aprovado");
        } else {
        System.out.println("Total do pedido 1: R$" + total);
        }
        
        /*segundo pedido */
        Pedido pedido2 = new Pedido(2, LocalDate.now(), "PENDENTE", Thom, pagamentoCar);
        pedido2.adicionarItem(mouseDell, 10);
        total = pedido2.calcularTotal();
        boolean aprovado2 = pedido2.getMetodoPagamento().processarPagamento(total);
        if (aprovado2 == false) {
            System.out.println("Pedido 2 não aprovado");
        } else {
        System.out.println("Total do pedido 2: R$" + total);
        }


        ClientePJ RadioHead = new ClientePJ("Radiohead", "Radiohead@empresa.com", "12.345.678/0001-99");
        IPagamento pagamentoBol = new PagamentoBoleto();
        Pedido pedido3 = new Pedido(3, LocalDate.now(), "PENDENTE", RadioHead, pagamentoBol);
        pedido3.adicionarItem(teclado, 7);
        pedido3.adicionarItem(mouseDell, 1);
        pedido3.adicionarItem(mousePad, 2);
        total = pedido3.calcularTotal();
        boolean aprovado3 = pedido3.getMetodoPagamento().processarPagamento(total);
        if (aprovado3 == false) {
            System.out.println("Pedido 3 não aprovado");
        } else {
        System.out.println("Total do pedido 3: R$" + total);
        }

        Pedido pedido4 = new Pedido(4, LocalDate.now(), "PENDENTE", RadioHead, pagamentoBol);
        pedido4.adicionarItem(teclado, 10);
        total = pedido4.calcularTotal();
        boolean aprovado4 = pedido4.getMetodoPagamento().processarPagamento(total);
        if (aprovado4 == false) {
            System.out.println("Pedido 4 não aprovado");
        } else {
        System.out.println("Total do pedido 4: R$" + total);
        }

    }
}
