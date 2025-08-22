package dio.gof;

import dio.gof.singleton.SingletonEager;
import dio.gof.strategy.*;
import dio.gof.facade.Facade;

public class App {
    public static void main(String[] args) {
        // Singleton
        SingletonEager obj1 = SingletonEager.getInstancia();
        SingletonEager obj2 = SingletonEager.getInstancia();
        System.out.println("Singleton funcionando? " + (obj1 == obj2));

        // Strategy
        Robo robo = new Robo();
        robo.setComportamento(new ComportamentoNormal());
        robo.mover();

        robo.setComportamento(new ComportamentoDefensivo());
        robo.mover();

        robo.setComportamento(new ComportamentoAgressivo());
        robo.mover();

        // Facade
        Facade facade = new Facade();
        facade.migrarCliente("Thays Costa", "12345-678");
    }
}
