public class TesteEncapsulamento {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("12345-6", "João Silva");

        // Testando métodos de depósito e saque
        conta.depositar(500.0);
        conta.exibirSaldo();

        conta.sacar(200.0);
        conta.exibirSaldo();

        conta.sacar(400.0); // Tentativa de saque maior que o saldo

        // Testando getters e setters
        System.out.println("Número da Conta: " + conta.getNumeroConta());
        System.out.println("Titular: " + conta.getTitular());

        conta.setTitular("Maria Souza");
        System.out.println("Novo Titular: " + conta.getTitular());
    
}
}
