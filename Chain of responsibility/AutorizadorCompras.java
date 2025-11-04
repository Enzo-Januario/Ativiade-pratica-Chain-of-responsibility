public class AutorizadorCompras {
    
    private absHandler primeiroHandler;

    public AutorizadorCompras() {
        construirCadeia();
    }

    private void construirCadeia() {
        absHandler comprador = new compradorHandler();
        absHandler gerente = new gerenteHandler();
        absHandler diretor = new diretorHandler();

        comprador.setNextHandle(gerente);
        gerente.setNextHandle(diretor);

        this.primeiroHandler = comprador;
    }

    public void autorizarCompra(double valor) {
        primeiroHandler.handleRequest(valor);
    }
}
