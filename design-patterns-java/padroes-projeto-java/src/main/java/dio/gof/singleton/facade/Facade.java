package dio.gof.facade;

public class Facade {
    private SubSistema1 s1;
    private SubSistema2 s2;

    public Facade() {
        this.s1 = new SubSistema1();
        this.s2 = new SubSistema2();
    }

    public void migrarCliente(String nome, String cep) {
        System.out.println("Iniciando migração do cliente " + nome);
        s1.buscarEndereco(cep);
        s2.salvarCliente(nome);
        System.out.println("Migração finalizada");
    }
}

class SubSistema1 {
    public void buscarEndereco(String cep) {
        System.out.println("Buscando endereço para o CEP " + cep);
    }
}

class SubSistema2 {
    public void salvarCliente(String nome) {
        System.out.println("Salvando dados do cliente " + nome);
    }
}
