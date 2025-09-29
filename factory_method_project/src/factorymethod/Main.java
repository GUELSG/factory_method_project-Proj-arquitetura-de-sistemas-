package factorymethod;

public class Main {
    public static void main(String[] args) {
        ChannelFactory tcpFactory = new TCPChannelFactory();
        Channel tcp = tcpFactory.create();
        tcp.getMessage();

        ChannelFactory udpFactory = new UDPChannelFactory();
        Channel udp = udpFactory.create();
        udp.getMessage();
    }
}
