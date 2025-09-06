package org.educatiom;

import org.educatiom.view.Procedures;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Procedures();
            }
        });
    }

    /*

    El flujo de creación de las clases de tu proyecto sigue un orden de dependencia lógico y directo. Para que tu
    aplicación funcione, debes crearlas de abajo hacia arriba, desde las más independientes hasta las que las utilizan.
    1. Clases de datos y modelo (más independientes)
    Comienza por la clase más básica que no depende de ninguna otra:
    Persona.java: Crea primero esta clase. Es el modelo de datos, la plantilla para los objetos que manipularás.
    No depende de ninguna otra clase de tu proyecto.
    Conexion.java: Continúa con esta clase. Su única dependencia es la biblioteca de JDBC, no otra clase de tu proyecto.

    2. Clases de lógica de negocio
    Una vez que las clases de datos y conexión existen, puedes crear las que dependen de ellas.
    GestorPersonas.java: Esta clase debe ser creada después de Persona.java y Conexion.java porque necesita ambas para
    funcionar. Depende de Conexion para obtener la conexión a la base de datos y de Persona para manejar los objetos de persona.

    3. Clases de la interfaz de usuario y la clase principal (dependientes de tod lo anterior)
    Finalmente, puedes crear las clases que "unen" tod, ya que dependen de todas las clases anteriores.
    Procedures.java: Esta clase se crea al final. Es la que agrupa toda la lógica de la interfaz de usuario, y su
    funcionalidad depende directamente de GestorPersonas para interactuar con la base de datos.
    Main.java: Esta es la clase final. Su única función es iniciar la aplicación, lo cual hace creando una instancia de
    la clase Procedures. Por lo tanto, Main debe crearse después de Procedures.

    En resumen, el orden de creación es:
    Persona.java > Conexion.java > GestorPersonas.java > Procedures.java > Main.java
    */
}