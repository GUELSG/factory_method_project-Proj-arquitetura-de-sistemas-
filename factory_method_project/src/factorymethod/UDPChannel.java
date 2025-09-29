package factorymethod;

public class UDPChannel implements Channel {
    @Override
    public void getMessage() {
        System.out.println("Mensagem recebida via UDP");
    }
}
