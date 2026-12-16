package com.duoc.barrio_sneakers.view;

import com.duoc.barrio_sneakers.controller.DatabaseConnection;
import com.duoc.barrio_sneakers.model.Running;
import com.duoc.barrio_sneakers.model.Urbana;
import com.duoc.barrio_sneakers.model.Zapatilla;
import javafx.application.Application;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Registrar extends Application {

    private void cargar(ObservableList<Zapatilla> lista) {
        lista.clear();
        try (Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement pst = con.prepareStatement("select * from zapatilla");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                if (rs.getString("tipo").equals("Running")) {
                    lista.add(new Running(
                            rs.getString("sku"), rs.getString("marca"), rs.getString("modelo"),
                            rs.getInt("talla"), rs.getInt("precio_base"), rs.getString("estado"), rs.getInt("cantidad"),
                            rs.getString("pisada"), rs.getString("amortiguacion"), rs.getString("terreno")));
                } else {
                    lista.add(new Urbana(
                            rs.getString("sku"), rs.getString("marca"), rs.getString("modelo"),
                            rs.getInt("talla"), rs.getInt("precio_base"), rs.getString("estado"), rs.getInt("cantidad"),
                            rs.getString("material"), rs.getString("cana")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void start(Stage stage) {
        ObservableList<Zapatilla> listaZapatillas = FXCollections.observableArrayList();
        TableView<Zapatilla> tabla = new TableView<>();

        TableColumn<Zapatilla, String> colSku = new TableColumn<>("SKU");
        colSku.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getSku()));

        TableColumn<Zapatilla, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));

        TableColumn<Zapatilla, String> colMarca = new TableColumn<>("Marca");
        colMarca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMarca()));

        TableColumn<Zapatilla, String> colModelo = new TableColumn<>("Modelo");
        colModelo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getModelo()));

        TableColumn<Zapatilla, Integer> colTalla = new TableColumn<>("Talla");
        colTalla.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getTalla()));

        TableColumn<Zapatilla, Integer> colPrecioBase = new TableColumn<>("Precio base");
        colPrecioBase.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getPrecioBase()));

        TableColumn<Zapatilla, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));

        TableColumn<Zapatilla, Integer> colCantidad = new TableColumn<>("Cantidad");
        colCantidad.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getCantidad()));

        tabla.getColumns().addAll(colSku, colTipo, colMarca, colModelo, colTalla, colPrecioBase, colEstado, colCantidad);
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        cargar(listaZapatillas);
        tabla.setItems(listaZapatillas);


        ComboBox<String> cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("Running", "Urbana");
        cmbTipo.setValue("Running");
        TextField txtSku = new TextField();
        TextField txtMarca = new TextField();
        TextField txtModelo = new TextField();
        TextField txtTalla = new TextField();
        TextField txtPrecioBase = new TextField();
        TextField txtEstado = new TextField();
        TextField txtCantidad = new TextField();

        ComboBox<String> cmbPisada = new ComboBox<>();
        cmbPisada.getItems().addAll("Neutra", "Pronadora", "Supinadora");
        cmbPisada.setValue("Neutra");
        ComboBox<String> cmbAmortiguacion = new ComboBox<>();
        cmbAmortiguacion.getItems().addAll("Baja", "Media", "Alta");
        cmbAmortiguacion.setValue("Baja");
        ComboBox<String> cmbTerreno = new ComboBox<>();
        cmbTerreno.getItems().addAll("Asfalto", "Trail", "Pista");
        cmbTerreno.setValue("Asfalto");
        VBox boxRunning = new VBox(5, new Label("pisada"), cmbPisada, new Label("amortiguación"), cmbAmortiguacion,
                new Label("terreno"), cmbTerreno);


        ComboBox<String> cmbMaterial = new ComboBox<>();
        cmbMaterial.getItems().addAll("Cuero", "Gamuza", "Lona", "Sintético");
        cmbMaterial.setValue("Cuero");
        ComboBox<String> cmbCana = new ComboBox<>();
        cmbCana.getItems().addAll("Baja", "Media", "Alta");
        cmbCana.setValue("Baja");
        VBox boxUrbana = new VBox(5, new Label("material"), cmbMaterial, new Label("caña"), cmbCana);

        cmbTipo.setOnAction(event -> {
            boolean running = cmbTipo.getValue().equals("Running");
            boxRunning.setVisible(running);
            boxRunning.setManaged(running);
            boxUrbana.setVisible(!running);
            boxUrbana.setManaged(!running);
        });
        boxUrbana.setVisible(false);
        boxUrbana.setManaged(false);

        Button btnGuardar = new Button("Agregar");
        VBox boxForm = new VBox(5, new Label("tipo"), cmbTipo, new Label("sku"), txtSku, new Label("marca"), txtMarca,
                new Label("modelo"), txtModelo, new Label("talla"), txtTalla, new Label("precio base"), txtPrecioBase,
                new Label("estado"), txtEstado, new Label("cantidad"), txtCantidad, boxRunning, boxUrbana, btnGuardar);
        boxForm.setPadding(new Insets(35));

        tabla.setOnMouseClicked(event -> {
            Zapatilla z = tabla.getSelectionModel().getSelectedItem();
            if (z == null) return;
            cmbTipo.setValue(z.getTipo());
            txtSku.setText(z.getSku());
            txtMarca.setText(z.getMarca());
            txtModelo.setText(z.getModelo());
            txtTalla.setText(String.valueOf(z.getTalla()));
            txtPrecioBase.setText(String.valueOf(z.getPrecioBase()));
            txtEstado.setText(z.getEstado());
            txtCantidad.setText(String.valueOf(z.getCantidad()));
            if (z instanceof Running) {
                Running r = (Running) z;
                cmbPisada.setValue(r.getPisada());
                cmbAmortiguacion.setValue(r.getAmortiguacion());
                cmbTerreno.setValue(r.getTerreno());
            } else {
                Urbana u = (Urbana) z;
                cmbMaterial.setValue(u.getMaterial());
                cmbCana.setValue(u.getCana());
            }
        });

        Button btnUpdate = new Button("Actualizar");
        Button btnDelete = new Button("Eliminar");

        btnDelete.setOnAction(event -> {
            try (Connection con = DatabaseConnection.getConnection()) {
                PreparedStatement pst = con.prepareStatement("delete from zapatilla where sku = ?");
                pst.setString(1, txtSku.getText());
                pst.executeUpdate();
                cargar(listaZapatillas);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

        btnGuardar.setOnAction(event -> {
            boolean running = cmbTipo.getValue().equals("Running");
            try (Connection con = DatabaseConnection.getConnection()) {
                if (running) {
                    new Running(txtSku.getText(), txtMarca.getText(), txtModelo.getText(),
                            Integer.parseInt(txtTalla.getText()), Integer.parseInt(txtPrecioBase.getText()), txtEstado.getText(),
                            Integer.parseInt(txtCantidad.getText()),
                            cmbPisada.getValue(), cmbAmortiguacion.getValue(), cmbTerreno.getValue());
                } else {
                    new Urbana(txtSku.getText(), txtMarca.getText(), txtModelo.getText(),
                            Integer.parseInt(txtTalla.getText()), Integer.parseInt(txtPrecioBase.getText()), txtEstado.getText(),
                            Integer.parseInt(txtCantidad.getText()),
                            cmbMaterial.getValue(), cmbCana.getValue());
                }
                String sql = "insert into zapatilla(sku,tipo,marca,modelo,talla,precio_base,estado,pisada,amortiguacion,terreno,material,cana,cantidad) values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, txtSku.getText());
                pst.setString(2, cmbTipo.getValue());
                pst.setString(3, txtMarca.getText());
                pst.setString(4, txtModelo.getText());
                pst.setString(5, txtTalla.getText());
                pst.setString(6, txtPrecioBase.getText());
                pst.setString(7, txtEstado.getText());
                pst.setString(8, running ? cmbPisada.getValue() : null);
                pst.setString(9, running ? cmbAmortiguacion.getValue() : null);
                pst.setString(10, running ? cmbTerreno.getValue() : null);
                pst.setString(11, running ? null : cmbMaterial.getValue());
                pst.setString(12, running ? null : cmbCana.getValue());
                pst.setString(13, txtCantidad.getText());
                pst.executeUpdate();
                cargar(listaZapatillas);
            } catch (NumberFormatException e) {
                System.out.println("Talla, precio y cantidad deben ser números.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (SQLException e) {
                System.out.println("No se pudo guardar. Revisa el SKU.");
            }
        });

        btnUpdate.setOnAction(event -> {
            boolean running = cmbTipo.getValue().equals("Running");
            try (Connection con = DatabaseConnection.getConnection()) {
                if (running) {
                    new Running(txtSku.getText(), txtMarca.getText(), txtModelo.getText(),
                            Integer.parseInt(txtTalla.getText()), Integer.parseInt(txtPrecioBase.getText()), txtEstado.getText(),
                            Integer.parseInt(txtCantidad.getText()),
                            cmbPisada.getValue(), cmbAmortiguacion.getValue(), cmbTerreno.getValue());
                } else {
                    new Urbana(txtSku.getText(), txtMarca.getText(), txtModelo.getText(),
                            Integer.parseInt(txtTalla.getText()), Integer.parseInt(txtPrecioBase.getText()), txtEstado.getText(),
                            Integer.parseInt(txtCantidad.getText()),
                            cmbMaterial.getValue(), cmbCana.getValue());
                }
                String sql = "update zapatilla set tipo = ?,marca = ?,modelo = ?,talla = ?,precio_base = ?,estado = ?,pisada = ?,amortiguacion = ?,terreno = ?,material = ?,cana = ?,cantidad = ? where sku = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, cmbTipo.getValue());
                pst.setString(2, txtMarca.getText());
                pst.setString(3, txtModelo.getText());
                pst.setString(4, txtTalla.getText());
                pst.setString(5, txtPrecioBase.getText());
                pst.setString(6, txtEstado.getText());
                pst.setString(7, running ? cmbPisada.getValue() : null);
                pst.setString(8, running ? cmbAmortiguacion.getValue() : null);
                pst.setString(9, running ? cmbTerreno.getValue() : null);
                pst.setString(10, running ? null : cmbMaterial.getValue());
                pst.setString(11, running ? null : cmbCana.getValue());
                pst.setString(12, txtCantidad.getText());
                pst.setString(13, txtSku.getText());
                pst.executeUpdate();
                cargar(listaZapatillas);
            } catch (NumberFormatException e) {
                System.out.println("Talla, precio y cantidad deben ser números.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (SQLException e) {
                System.out.println("No se pudo actualizar.");
            }
        });

        HBox boxBotones = new HBox(btnUpdate, btnDelete);
        VBox container = new VBox(tabla, boxBotones);
        HBox root = new HBox(30, container, boxForm);
        Scene scene = new Scene(root, 960, 650);
        stage.setTitle("Registrar");
        stage.setScene(scene);
        stage.show();
    }
}
