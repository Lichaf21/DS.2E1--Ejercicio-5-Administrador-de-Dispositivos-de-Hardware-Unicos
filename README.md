# DS.2E1--Ejercicio-5-Administrador-de-Dispositivos-de-Hardware-Unicos

#### **Explicación y Razonamiento de la Solución (para documentar):**

&gt; **Razonamiento:** Para controlar el acceso exclusivo al puerto serial del dispositivo robótico y prevenir fallas críticas por comandos simultáneos, se aplicó el patrón **Singleton**.

* **Instancia Única Global (** **INSTANCIA** **):** Asegura que todos los componentes del sistema utilicen la misma referencia operativa hacia el hardware.
* **Constructor Privado (** **ControladorRobot()** **):** Restringe estrictamente la creación de nuevos objetos controladores en memoria.
* **Control de Estado Sincronizado (** **enviarComando()** **,** **finalizarOperacion()** **):** Encapsula el flag de disponibilidad (`disponible`) y el texto de estado (`estado`) bajo el modificador `synchronized`, garantizando que solo una instrucción pueda comunicarse a la vez con el dispositivo robótico.

  <img width="1280" height="292" alt="captura" src="https://github.com/user-attachments/assets/5740195d-1aa6-47f7-a831-4a2fbe090cf5" />
