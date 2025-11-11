package co.edu.uniquindio.preparcial3.Controller;

import co.edu.uniquindio.preparcial3.Model.Cliente;
import co.edu.uniquindio.preparcial3.Model.Producto;
import co.edu.uniquindio.preparcial3.Model.Venta;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class VentasController {

    @FXML
    private Button btnGuardar;

    @FXML
    private ComboBox<Cliente> cBCliente;

    @FXML
    private ComboBox<Producto> cBProducto;

    @FXML
    private TableColumn<Venta, Integer> colCantidad;

    @FXML
    private TableColumn<Venta, Cliente> colCliente;

    @FXML
    private TableColumn<Venta, Date> colFecha;

    @FXML
    private TableColumn<Venta, Double> colPrecio;

    @FXML
    private TableColumn<Venta, Producto> colProducto;

    @FXML
    private TableColumn<Venta, Double> colSubtotal;

    @FXML
    private TableView<Venta> tableVenta;

    @FXML
    private TextField txtCantidad;

    @FXML
    private TextField txtFecha;



    private ObservableList<Venta> listaVentas = FXCollections.observableArrayList();

    @FXML
    private void initialize() {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        txtFecha.setText(sdf.format(new Date()));
        txtFecha.setEditable(false);

        colSubtotal.setCellValueFactory(cellData ->
                      new SimpleObjectProperty<>(
                        cellData.getValue().getCantidad() * cellData.getValue().getProducto().getPrecio()
                )
        );

        cBCliente.setItems(ClientesController.listaCliente);
        cBProducto.setItems(ProductosController.listaProductos);
        colFecha.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getFecha()));
        colCliente.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getCliente()));
        colProducto.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getProducto()));
        colCantidad.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getCantidad()));
        colPrecio.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getProducto().getPrecio()));
        colSubtotal.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getCantidad() * cellData.getValue().getProducto().getPrecio()));

        tableVenta.setItems(listaVentas);

    }

    @FXML
    private void guardar() {
        String fechaTexto = txtFecha.getText();
        Cliente cliente = cBCliente.getValue();
        Producto producto = cBProducto.getValue();
        int cantidad = 0;


        if (!fechaTexto.isEmpty() && cliente != null && producto != null && !txtCantidad.getText().isEmpty()) {
            try {
                cantidad = Integer.parseInt(txtCantidad.getText());
            } catch (NumberFormatException e) {
                mostrarAlerta("Error", "La cantidad debe ser un número válido", Alert.AlertType.ERROR);
                return;
            }
            if (cantidad <= 0) {
                mostrarAlerta("Error", "La cantidad debe ser mayor que 0", Alert.AlertType.ERROR);
                return;
            }

            Date fecha = parseFecha(txtFecha.getText());
            Venta venta = new Venta(fecha, cliente, producto, cantidad);
            listaVentas.add(venta);
            txtCantidad.clear();
            cBCliente.getSelectionModel().clearSelection();
            cBProducto.getSelectionModel().clearSelection();
            mostrarAlerta("Éxito", "Venta guardada correctamente", Alert.AlertType.INFORMATION);
        } else {
            mostrarAlerta("Error", "Todos los campos deben ser completados correctamente", Alert.AlertType.ERROR);
        }
    }


    private Date parseFecha(String fechaTexto) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            return sdf.parse(fechaTexto);
        } catch (ParseException e) {
            mostrarAlerta("Error", "La fecha no tiene el formato correcto. Use yyyy-MM-dd", Alert.AlertType.ERROR);
            return null;
        }
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

}
