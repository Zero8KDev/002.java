class Conta{
    private String nomeCliente;
    private int numeroID;
    private double saldo;
    private double limite;

    public static void main(String[] args) 
    {
        Conta conta;
        conta = new Conta();
        conta.nomeCliente = "Gabriel";
        conta.numeroID = 1;
        conta.saldo = 50520;
        conta.limite = 1000;

        System.out.println
        (
            "nome: " + conta.nomeCliente + "\n" 
            +"numero de ID: " + conta.numeroID + "\n"
            +"saldo: " + conta.saldo + "\n" 
            +"limite: " + conta.limite
        );
    }    
}