package factorymethod;

public class TCPChannel implements Channel {
    @Override
    public void getMessage() {
        System.out.println("Mensagem recebida via TCP");
    }
}
