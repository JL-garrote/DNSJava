import java.net.InetAddress;
import java.net.UnknownHostException;

public class Main {
    public static void main(String[] args) throws UnknownHostException {
        String dominio = "youtube.com";

        InetAddress ia = InetAddress.getByName(dominio);

        System.out.println("Direccion IP: " + ia.getHostAddress());
        System.out.println("Nombre de hots: " +ia.getHostName());
        System.out.println("Nombre canonico de la clase: " + ia.getCanonicalHostName());
    }
}
