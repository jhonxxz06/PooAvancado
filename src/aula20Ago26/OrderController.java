package aula20Ago26;

public class OrderController {
    Ordem ordem = new Ordem();

    public void addItem(String nome, Double preco) {
        if(preco < 0) {
            System.out.println("Preço inválido");
        }else {
            ordem.addItem(nome, preco);
        }
    }
    public Double getTotal() {
        return ordem.getTotal();
    }

}
