package aula20Ago26;

public class PagamentoCredito implements Pagamento{

    @Override
    public void pagar(Double valor) {
        System.out.println("Pagou via Débito");

    }

}
