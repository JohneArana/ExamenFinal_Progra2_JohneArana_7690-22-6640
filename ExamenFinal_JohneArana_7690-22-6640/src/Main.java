// ISP
interface NotificadorEmail {
    void enviarEmail(String mensaje);
}

interface NotificadorSMS {
    void enviarSMS(String mensaje);
}

interface NotificadorPush {
    void enviarPush(String mensaje);
}

// Implementaciones
class EmailNotificador implements NotificadorEmail {
    public void enviarEmail(String mensaje) {
        System.out.println("Se está enviando un Email: " + mensaje);
    }
}

class SMSNotificador implements NotificadorSMS {
    public void enviarSMS(String mensaje) {
        System.out.println("Se está enviando un SMS: " + mensaje);
    }
}

class PushNotificador implements NotificadorPush {
    public void enviarPush(String mensaje) {
        System.out.println("Se está enviando un Push: " + mensaje);
    }
}

// DIP
class ServicioUsuario {
    private NotificadorEmail notificador;

    public ServicioUsuario(NotificadorEmail notificador) {
        this.notificador = notificador;
    }

    public void notificar(String mensaje) {
        notificador.enviarEmail(mensaje);
    }
}

// Uso
public class Main {
    public static void main(String[] args) {
        NotificadorEmail notificador = new EmailNotificador();
        ServicioUsuario servicio = new ServicioUsuario(notificador);
        servicio.notificar("¡Este examen vale 35/35!");
    }
}
