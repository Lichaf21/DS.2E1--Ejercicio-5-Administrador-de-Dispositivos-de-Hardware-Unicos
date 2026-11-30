public class Main {
    public static void main(String[] args) {
        ControladorRobot panelOperador = ControladorRobot.getInstancia();
        ControladorRobot servicioAutomatico = ControladorRobot.getInstancia();
        System.out.println("Disponible antes del comando: " + panelOperador.estaDisponible());
        System.out.println("Comando aceptado: " + panelOperador.enviarComando("AVANZAR 20 cm"));
        System.out.println("Disponible durante operación: " + servicioAutomatico.estaDisponible());
        System.out.println("Comando simultáneo rechazado: " + servicioAutomatico.enviarComando("GIRAR 90 grados"));
        servicioAutomatico.finalizarOperacion("Posición objetivo alcanzada");
        System.out.println("Estado final: " + panelOperador.leerEstado()
                + "; disponible: " + panelOperador.estaDisponible());
    }
}
