package co.edu.uniquindio.preparcial3.Controller;

import co.edu.uniquindio.preparcial3.Model.Cliente;
import co.edu.uniquindio.preparcial3.Model.Producto;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class ProductosController {

    @FXML
    private Button btnActualizar;

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnGuardar;

    @FXML
    private TableColumn<Producto, String> colDescripcion;

    @FXML
    private TableColumn<Producto, String> colId;

    @FXML
    private TableColumn<Producto, Double> colPrecio;

    @FXML
    private TableView<Producto> tableProductos;
    @FXML
    private TextField txtDescripcion;

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtPrecio;

    @FXML
    private void initialize() throws IOException {
        colDescripcion.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDescripcion()));
        colId.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getId()));
        colPrecio.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().getPrecio()).asObject());
        tableProductos.setItems(listaProductos);
    }
    public static ObservableList<Producto> listaProductos = FXCollections.observableArrayList();


    @FXML
    void actualizar(ActionEvent event) {
        Producto seleccionado = tableProductos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            seleccionado.setDescripcion(txtDescripcion.getText());
            seleccionado.setId(txtId.getText());
            seleccionado.setPrecio(Double.parseDouble(txtPrecio.getText()));
            tableProductos.refresh();
            mostrarAlerta("Éxito", "Producto actualizado correctamente", Alert.AlertType.INFORMATION);
        } else {
            mostrarAlerta("Error", "No se ha seleccionado ningún producto para actualizar", Alert.AlertType.ERROR);
        }
    }
    @FXML
    void eliminar(ActionEvent event) {

        Producto seleccionado = tableProductos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            listaProductos.remove(seleccionado);
            System.out.println("Producto eliminado: " + seleccionado);
        } else {
            System.out.println("No se ha seleccionado ningún producto para eliminar.");
        }
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }


    @FXML
    void guardar(ActionEvent event) {
        String descripcion = txtDescripcion.getText();
        String id = txtId.getText();
        double precio = Double.parseDouble(txtPrecio.getText());


        if (!descripcion.isEmpty() && !id.isEmpty() && (precio >0)) {
            Producto producto = new Producto(descripcion, id, precio);
            listaProductos.add(producto);

            txtDescripcion.clear();
            txtId.clear();
            txtPrecio.clear();
            mostrarAlerta("Exito", "producto guardado corrrectamente", Alert.AlertType.INFORMATION);
        }

        else{
            mostrarAlerta("Error", "No se pudo guardar el producto", Alert.AlertType.ERROR);
        }
    }

}
