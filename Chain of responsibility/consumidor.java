public class consumidor {
    
    public static void main(String[] args){

        AutorizadorCompras autorizador = new AutorizadorCompras();

        System.out.println("Teste 1: Valor = 500");
        autorizador.autorizarCompra(500);

        System.out.println("\nTeste 2: Valor = 3000");
        autorizador.autorizarCompra(3000);

        System.out.println("\nTeste 3: Valor = 10000");
        autorizador.autorizarCompra(10000);
    }

}
