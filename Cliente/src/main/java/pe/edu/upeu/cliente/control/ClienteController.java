package pe.edu.upeu.cliente.control;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.util.Callback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import pe.edu.upeu.cliente.enums.TipoCliente;
import pe.edu.upeu.cliente.modelo.Cliente;
import pe.edu.upeu.cliente.servicio.ClienteServicioI;

@Controller
public class ClienteController {

    @FXML
    private ComboBox<TipoCliente> cbxTipoCliente;

    @FXML
    private TextField txtNombres, txtApellidos, txtDni, txtGmail, txtRuc, txtDireccion, txtTelefono;

    @FXML
    private TableView<Cliente> tableRegCliente;

    ObservableList<Cliente> clientes;

    @Autowired
    ClienteServicioI clienteServicio;

    TableColumn<Cliente, String> dniCol, nombreCol, apellidoCol, gmailCol, rucCol, direccionCol, telefonoCol, tipoClienteCol;
    TableColumn<Cliente, Void> opcCol;

    int indexEdit = -1;

    @FXML
    public void initialize() {
        cbxTipoCliente.getItems().addAll(TipoCliente.values());
        definirColumnas();
        listarClientes();
    }

    public void limpiarFormulario() {
        txtNombres.setText("");
        txtApellidos.setText("");
        txtDni.setText("");
        txtGmail.setText("");
        txtRuc.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        cbxTipoCliente.getSelectionModel().clearSelection();
    }

    @FXML
    public void registrarCliente() {
        Cliente c = new Cliente();
        c.setDni(new SimpleStringProperty(txtDni.getText()));
        c.setNombre(new SimpleStringProperty(txtNombres.getText()));
        c.setApellidos(new SimpleStringProperty(txtApellidos.getText()));
        c.setGmail(new SimpleStringProperty(txtGmail.getText()));
        c.setRuc(new SimpleStringProperty(txtRuc.getText()));
        c.setDireccion(new SimpleStringProperty(txtDireccion.getText()));
        c.setTelefono(new SimpleStringProperty(txtTelefono.getText()));
        c.setTipoCliente(cbxTipoCliente.getSelectionModel().getSelectedItem());

        if (indexEdit == -1) {
            clienteServicio.save(c);
        } else {
            clienteServicio.update(c, indexEdit);
            indexEdit = -1;
        }

        limpiarFormulario();
        listarClientes();
    }

    public void definirColumnas() {
        dniCol = new TableColumn<>("DNI");
        nombreCol = new TableColumn<>("Nombre");
        apellidoCol = new TableColumn<>("Apellido");
        gmailCol = new TableColumn<>("Gmail");
        rucCol = new TableColumn<>("RUC");
        direccionCol = new TableColumn<>("Dirección");
        telefonoCol = new TableColumn<>("Teléfono");
        tipoClienteCol = new TableColumn<>("Tipo Cliente");
        opcCol = new TableColumn<>("Opciones");
        opcCol.setPrefWidth(200);

        tableRegCliente.getColumns().addAll(dniCol, nombreCol, apellidoCol, gmailCol, rucCol, direccionCol, telefonoCol, tipoClienteCol, opcCol
        );
    }

    public void listarClientes() {
        dniCol.setCellValueFactory(cellData -> cellData.getValue().getDni());
        nombreCol.setCellValueFactory(cellData -> cellData.getValue().getNombre());
        apellidoCol.setCellValueFactory(cellData -> cellData.getValue().getApellidos());
        gmailCol.setCellValueFactory(cellData -> cellData.getValue().getGmail());
        rucCol.setCellValueFactory(cellData -> cellData.getValue().getRuc());
        direccionCol.setCellValueFactory(cellData -> cellData.getValue().getDireccion());
        telefonoCol.setCellValueFactory(cellData -> cellData.getValue().getTelefono());
        tipoClienteCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTipoCliente().toString()));
        agregarAccionesButton();
        clientes = FXCollections.observableList(clienteServicio.findAll());
        tableRegCliente.setItems(clientes);
    }

    public void eliminarCliente(int index) {
        clienteServicio.delete(index);
        listarClientes();
    }

    public void editarCliente(Cliente c, int index) {
        txtDni.setText(c.getDni().getValue());
        txtNombres.setText(c.getNombre().getValue());
        txtApellidos.setText(c.getApellidos().getValue());
        txtGmail.setText(c.getGmail().getValue());
        txtRuc.setText(c.getRuc().getValue());
        txtDireccion.setText(c.getDireccion().getValue());
        txtTelefono.setText(c.getTelefono().getValue());
        cbxTipoCliente.getSelectionModel().select(c.getTipoCliente());
        indexEdit = index;
    }

    public void agregarAccionesButton() {
        Callback<TableColumn<Cliente, Void>, TableCell<Cliente, Void>> cellFactory = param -> new TableCell<>() {
            private final Button btnEdit = new Button("Editar");
            private final Button btnDelet = new Button("Eliminar");

            {
                btnEdit.setOnAction(event -> {
                    Cliente c = getTableView().getItems().get(getIndex());
                    editarCliente(c, getIndex());
                });
                btnDelet.setOnAction(event -> eliminarCliente(getIndex()));
            }

            @Override
            public void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    HBox hbox = new HBox(btnEdit, btnDelet);
                    hbox.setSpacing(10);
                    setGraphic(hbox);
                }
            }
        };
        opcCol.setCellFactory(cellFactory);
    }
}
