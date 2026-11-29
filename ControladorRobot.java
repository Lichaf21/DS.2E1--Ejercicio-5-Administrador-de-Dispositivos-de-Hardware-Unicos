    public final class ControladorRobot {
        private static final ControladorRobot INSTANCIA = new ControladorRobot();
        private boolean disponible = true;
        private String estado = "En espera";
        private ControladorRobot() { }
        public static ControladorRobot getInstancia() { return INSTANCIA; }

        public synchronized boolean estaDisponible() { return disponible; }
        public synchronized String leerEstado() { return estado; }
        public synchronized boolean enviarComando(String comando) {
            if (comando == null || comando.isBlank()) throw new IllegalArgumentException("Comando vacío");
            if (!disponible) return false;
            disponible = false;
            estado = "Ejecutando: " + comando;
            System.out.println("Puerto serial: " + comando);
            return true;
        }
        public synchronized void finalizarOperacion(String nuevoEstado) {
            if (nuevoEstado == null || nuevoEstado.isBlank()) throw new IllegalArgumentException("Estado vacío");
            estado = nuevoEstado;
            disponible = true;
        }
    }
