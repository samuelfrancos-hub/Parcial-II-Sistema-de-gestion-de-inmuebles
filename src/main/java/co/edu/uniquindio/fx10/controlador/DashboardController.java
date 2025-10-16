package co.edu.uniquindio.fx10.controlador;

import co.edu.uniquindio.fx10.App;
import co.edu.uniquindio.fx10.modelo.Inmueble;
import co.edu.uniquindio.fx10.repositorio.InmuebleRepository;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.io.IOException;

/**
 * Controlador para el Dashboard principal
 */
public class DashboardController {

    @FXML
    private VBox contenedorPrincipal;

    @FXML
    private Label lblTitulo;

    @FXML
    private TableView<Inmueble> tablaInmuebles;

    @FXML
    private TableColumn<Inmueble, String> colTipo;

    @FXML
    private TableColumn<Inmueble, String> colCiudad;

    @FXML
    private TableColumn<Inmueble, String> colHabitaciones;

    @FXML
    private TableColumn<Inmueble, String> colPisos;

    @FXML
    private TableColumn<Inmueble, Double> colPrecio;

    @FXML
    private Button btnRegistrarInmueble;

    @FXML
    private Button btnEliminar;

    private InmuebleRepository inmuebleRepository;
    private ObservableList<Inmueble> listaInmuebles;

    @FXML
    public void initialize() {
        inmuebleRepository = InmuebleRepository.getInstancia();
        
        // Configurar las columnas de la tabla
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colCiudad.setCellValueFactory(new PropertyValueFactory<>("ciudad"));
        colHabitaciones.setCellValueFactory(new PropertyValueFactory<>("habitaciones"));
        colPisos.setCellValueFactory(new PropertyValueFactory<>("pisos"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        // Formatear la columna de precio
        colPrecio.setCellFactory(column -> new TableCell<Inmueble, Double>() {
            @Override
            protected void updateItem(Double precio, boolean empty) {
                super.updateItem(precio, empty);
                if (empty || precio == null) {
                    setText(null);
                } else {
                    setText(String.format("$%.2f", precio));
                }
            }
        });

        // Cargar los productos
        cargarInmuebles();
    }

    /**
     * Carga los productos en la tabla
     */
    public void cargarInmuebles() {
        listaInmuebles = FXCollections.observableArrayList(InmuebleRepository.getInstancia().getInmuebles());
        tablaInmuebles.setItems(listaInmuebles);
    }

    /**
     * Maneja el evento de click en el botón "Crear Producto"
     */
    @FXML
    private void onRegistrarInmueble() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/co/edu/uniquindio/fx10/vista/FormularioProducto.fxml"));
            Parent formulario = loader.load();
            
            // Obtener el controlador del formulario
            FormularioProductoController controller = loader.getController();
            controller.setDashboardController(this);
            
            // Reemplazar el contenido del contenedor principal
            contenedorPrincipal.getChildren().clear();
            contenedorPrincipal.getChildren().add(formulario);
            
        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo cargar el formulario", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    /**
     * Maneja el evento de click en el botón "Eliminar"
     */
    @FXML
    private void onEliminar() {
        Inmueble inmuebleSeleccionado = tablaInmuebles.getSelectionModel().getSelectedItem();
        
        if (inmuebleSeleccionado == null) {
            mostrarAlerta("Advertencia", "Por favor seleccione un inmueble para eliminar", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar el inmueble?");
        confirmacion.setContentText("Inmueble: " + inmuebleSeleccionado.getTipo());

        confirmacion.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                inmuebleRepository.eliminarInmueble(inmuebleSeleccionado);
                cargarInmuebles();
                mostrarAlerta("Éxito", "Inmueble eliminado correctamente", Alert.AlertType.INFORMATION);
            }
        });
    }

    /**
     * Restaura la vista del dashboard
     */
    public void restaurarVista() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/co/edu/uniquindio/fx10/vista/Dashboard.fxml"));
            Parent dashboard = loader.load();
            
            contenedorPrincipal.getChildren().clear();
            contenedorPrincipal.getChildren().add(dashboard);
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Muestra una alerta al usuario
     */
    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public VBox getContenedorPrincipal() {
        return contenedorPrincipal;
    }
}

