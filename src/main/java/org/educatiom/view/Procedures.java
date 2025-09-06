package org.educatiom.view;

import org.educatiom.data.GestorPersonas;
import org.educatiom.models.Persona;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class Procedures extends javax.swing.JFrame {

    private JButton listarAlumnosButton;
    private JButton limpiarListaButton;
    private JTextArea area;
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtContrasenia;
    private JButton btnRegistrar;

    public Procedures() {
        // Llama al métod para inicializar y configurar los componentes
        initComponents();

        // Se asegura de que la aplicación se cierre al cerrar la ventana
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setTitle("Procedimientos Almacenados");
        this.pack(); // Ajusta el tamaño de la ventana a sus componentes
        this.setVisible(true); // Hace visible la ventana
    }

    // Instancia de la clase GestorPersonas para manejar las operaciones de la base de datos.
    private final GestorPersonas gestor = new GestorPersonas();


    /**
     * Organiza la inicialización, creación y configuración de todos los componentes
     * de la interfaz de usuario en la ventana principal.
     * <p>
     * Este método central coordina el flujo de construcción de la GUI llamando a
     * métodos especializados para cada tarea:
     * <ul>
     * <li>Inicialización de componentes individuales.</li>
     * <li>Creación de los paneles izquierdo y derecho.</li>
     * <li>Agregación de los paneles a la ventana principal.</li>
     * <li>Configuración de los manejadores de eventos (event handlers).</li>
     * </ul>
     * </p>
     *
     * @see #initializeComponents()
     * @see #createLeftPanel()
     * @see #createRightPanel()
     */
    private void initComponents() {
        // 1. Inicializar los componentes individuales
        initializeComponents();

        // 2. Crear los paneles y definir el layout
        JPanel leftPanel = createLeftPanel(); // Panel izquierdo para la lista y botones de control
        JPanel rightPanel = createRightPanel(); // Panel derecho para los campos de texto y botón de registro

        // 3. Organizar los paneles en el panel principal
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 10, 10)); //panel principal para el layout

        // Agrega ambos paneles al panel principal
        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        // Agrega el panel principal al JFrame
        this.add(mainPanel);

        // 4. Agregar los ActionListeners
        addEventHandlers();
    }

    /**
     * Inicializa todos los componentes de la interfaz de usuario.
     * <p>
     * Este método se encarga de instanciar los botones, el área de texto y los
     * campos de texto, así como de establecer sus propiedades visuales y de tamaño
     * preferidas.
     * </p>
     *
     * @see javax.swing.JButton
     * @see javax.swing.JTextArea
     * @see javax.swing.JTextField
     * @see java.awt.Dimension
     */
    private void initializeComponents() {
        listarAlumnosButton = new JButton("Listar Alumnos");
        limpiarListaButton = new JButton("Limpiar");
        area = new JTextArea(30, 20);

        // Inicializa los nuevos componentes
        txtId = new JTextField(15);
        txtNombre = new JTextField(15);
        txtContrasenia = new JTextField(15);
        btnRegistrar = new JButton("Registrar");

        // Crea una dimensión para los campos de texto
        Dimension preferredSize = new Dimension(250, 30);
        txtId.setMaximumSize(preferredSize);
        txtNombre.setMaximumSize(preferredSize);
        txtContrasenia.setMaximumSize(preferredSize);
    }

    /**
     * Crea y configura el panel izquierdo de la interfaz.
     * <p>
     * Este panel contiene los botones de control (`Listar Alumnos` y `Limpiar`)
     * y el área de texto desplazable (`JTextArea`) que muestra los datos de los alumnos.
     * Utiliza un {@link javax.swing.BoxLayout} para organizar los componentes verticalmente.
     * </p>
     *
     * @return Un {@link javax.swing.JPanel} que representa el panel izquierdo de la GUI.
     * @see javax.swing.BoxLayout
     * @see javax.swing.JScrollPane
     */
    private JPanel createLeftPanel() {
        JScrollPane scrollPane = new JScrollPane(area);

        JPanel controlPanel = new JPanel(new FlowLayout());
        controlPanel.add(listarAlumnosButton);
        controlPanel.add(limpiarListaButton);

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS)); //Apila los componentes verticalmente
        leftPanel.add(controlPanel);
        leftPanel.add(scrollPane);

        return leftPanel;
    }

    /**
     * Crea y configura el panel derecho de la interfaz.
     * <p>
     * Este panel contiene las etiquetas y los campos de texto para ingresar los
     * datos de un nuevo alumno (`ID`, `Usuario`, `Contraseña`), así como el
     * botón de registro. Los componentes se apilan verticalmente utilizando
     * un {@link javax.swing.BoxLayout}.
     * </p>
     *
     * @return Un {@link javax.swing.JPanel} que representa el panel derecho de la GUI.
     * @see javax.swing.BoxLayout
     * @see javax.swing.JLabel
     */
    private JPanel createRightPanel() {
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        // Etiquetas para los campos de texto
        rightPanel.add(new JLabel("ID:"));
        rightPanel.add(txtId);
        rightPanel.add(new JLabel("Usuario:"));
        rightPanel.add(txtNombre);
        rightPanel.add(new JLabel("Contraseña:"));
        rightPanel.add(txtContrasenia);

        JPanel registrarPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        registrarPanel.add(btnRegistrar);
        rightPanel.add(registrarPanel);

        return rightPanel;
    }

    /**
     * Configura los manejadores de eventos (ActionListeners) para los botones de la interfaz.
     * <p>
     * Cada botón se asocia con un método de la clase que gestiona su funcionalidad:
     * <ul>
     * <li>`listarAlumnosButton` llama a {@link #listarAlumnos()}.</li>
     * <li>`limpiarListaButton` llama a {@link #limpiarLista()}.</li>
     * <li>`btnRegistrar` llama a {@link #registrarPersonas()}.</li>
     * </ul>
     * </p>
     *
     * @see java.awt.event.ActionListener
     */
    private void addEventHandlers() {
        listarAlumnosButton.addActionListener(e -> listarAlumnos());
        limpiarListaButton.addActionListener(e -> limpiarLista());
        btnRegistrar.addActionListener(e -> registrarPersonas());
    }

    /**
     * Ejecuta el procedimiento almacenado 'listarpersonas' para obtener todos los registros de la base de datos.
     * <p>
     * Los resultados de la consulta se formatean y se añaden al área de texto. En caso de error SQL,
     * se muestra un mensaje de diálogo al usuario.
     * </p>
     *
     * @see java.sql.CallableStatement#executeQuery()
     */
    private void listarAlumnos() {

        try {
            // Limpia el área de texto antes de agregar nuevos datos
            area.setText("");
            area.append("ID | Usuario | Contraseña\n");
            area.append("-----------------------------\n");

            for (Persona p : gestor.listarPersonas()) {
                area.append(p.toString() + "\n");
            }

        } catch (SQLException e) {
            // Usa una ventana de diálogo para mostrar los errores al usuario
            JOptionPane.showMessageDialog(this, "Error de base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.err.println("Error: " + e);
        }
    }

    /**
     * Limpia el contenido del área de texto que muestra los registros.
     * <p>
     * Establece el texto del {@link JTextArea} a una cadena vacía, borrando la lista visible.
     * </p>
     */
    private void limpiarLista() {
        area.setText("");
    }

    /**
     * Registra una nueva persona en la base de datos a través del procedimiento almacenado 'insertarPersonas'.
     * <p>
     * Obtiene los valores de los campos de texto y construye una sentencia SQL {@code CALL} para
     * ejecutar el procedimiento. Utiliza un {@link java.sql.Statement} para evitar problemas
     * de compatibilidad con el controlador JDBC de PostgreSQL.
     * </p>
     *
     * @see java.sql.Statement#execute(String)
     */
    private void registrarPersonas() {

        try {
            // Validar que los campos no estén vacíos
            if (txtId.getText().isEmpty() || txtNombre.getText().isEmpty() || txtContrasenia.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int id = Integer.parseInt(txtId.getText());
            Persona nuevaPersona = new Persona(id, txtNombre.getText(), txtContrasenia.getText());
            gestor.insertarPersona(nuevaPersona);

            JOptionPane.showMessageDialog(this, "El registro se ha realizado con éxito. ✔");

            //Limpiar los campos de texto después del registro
            txtId.setText("");
            txtNombre.setText("");
            txtContrasenia.setText("");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número válido.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error de base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.err.println("Error: " + e);
        }
    }


    /*

                FLUJO CREACIÓN INTERFAZ DE USUARIO
        1. Inicializar Componentes: Primero, se crean los componentes básicos de la GUI, como botones (JButton), cuadros
        de texto (JTextField) y áreas de texto (JTextArea).
        2. Crear y Configurar Paneles: Después, se configuran los paneles (JPanel) que servirán para agrupar y organizar
        los componentes. Cada panel tiene un propósito específico y un sistema de diseño (layout) definido.
        3. Organizar y Agregar Componentes a Paneles: Los componentes inicializados se añaden a los paneles correspondientes.
        A su vez, los paneles más pequeños se agrupan en paneles más grandes para estructurar la interfaz.
        4. Añadir el Panel Principal al JFrame: Una vez que toda la estructura de paneles y componentes está completa,
        se "monta" en la ventana principal (JFrame).
        5. Configurar Manejadores de Eventos: Por último, se asignan los "ActionListeners" a los botones para que respondan
        a las interacciones del usuario, lo que hace la interfaz interactiva.


             +------------------------------------+
            |             JFrame                 |
            |                                    |
            |  1. Inicialización de Componentes  |
            |     (JButton, JTextArea, etc.)     |
            |                                    |
            |  +------------------------------+  |
            |  |       JPanel (mainPanel)     |  |
            |  |                              |  |
            |  |  +------------------------+  |  |
            |  |  |      JPanel (leftPanel)  |  |
            |  |  |                        |  |  |
            |  |  | 2. Creación de Paneles |  |  |
            |  |  |                        |  |  |
            |  |  | +-------------------+  |  |  |
            |  |  | | JPanel (controlPanel)|  |  |
            |  |  | +-------------------+  |  |  |
            |  |  | 3. Adición de Componentes | |
            |  |  |                        |  |  |
            |  |  +------------------------+  |  |
            |  |                              |  |
            |  |  +------------------------+  |  |
            |  |  |     JPanel (rightPanel)  |  |
            |  |  |                        |  |  |
            |  |  | 2. Creación de Paneles |  |  |
            |  |  |                        |  |  |
            |  |  | +-------------------+  |  |  |
            |  |  | | JPanel (regPanel) |  |  |  |
            |  |  | +-------------------+  |  |  |
            |  |  | 3. Adición de Componentes | |
            |  |  |                        |  |  |
            |  |  +------------------------+  |  |
            |  +------------------------------+  |
            |                                    |
            | 4. Adición del Panel Principal     |
            |    al JFrame                       |
            |                                    |
            | 5. Configuración de ActionListeners|
            +------------------------------------+

    */

}