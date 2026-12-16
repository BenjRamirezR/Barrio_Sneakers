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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Venta extends Application {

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

        TableColumn<Zapatilla, Double> colPrecioFinal = new TableColumn<>("Precio final");
        colPrecioFinal.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().calcularPrecioFinal()));

        TableColumn<Zapatilla, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));

        TableColumn<Zapatilla, Integer> colCantidad = new TableColumn<>("Cantidad");
        colCantidad.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getCantidad()));

        tabla.getColumns().addAll(colSku, colTipo, colMarca, colModelo, colTalla, colPrecioBase, colPrecioFinal, colEstado, colCantidad);
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        cargar(listaZapatillas);
        tabla.setItems(listaZapatillas);

        TextField txtSku = new TextField();
        TextField txtCantidad = new TextField();
        Button btnVender = new Button("Vender");

        btnVender.setOnAction(event -> {
            Zapatilla z = null;
            for (Zapatilla zapatilla : listaZapatillas) {
                if (zapatilla.getSku().equals(txtSku.getText().trim())) {
                    z = zapatilla;
                }
            }
            if (z == null) {
                System.out.println("SKU no encontrado.");
                return;
            }

            int cantidad;
            try {
                cantidad = Integer.parseInt(txtCantidad.getText().trim());
            } catch (NumberFormatException e) {
                System.out.println("La cantidad debe ser un número entero.");
                return;
            }
            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor que cero.");
                return;
            }
            if (!z.verificarAptitudVenta()) {
                System.out.println("No apta para venta.");
                return;
            }

            try (Connection con = DatabaseConnection.getConnection()) {
                PreparedStatement pst = con.prepareStatement(
                        "update zapatilla set cantidad = cantidad - ? where sku = ? and cantidad >= ?");
                pst.setInt(1, cantidad);
                pst.setString(2, z.getSku());
                pst.setInt(3, cantidad);

                int filas = pst.executeUpdate();
                if (filas == 0) {
                    System.out.println("Stock insuficiente.");
                    return;
                }

                int total = (int) (z.calcularPrecioFinal() * cantidad);
                System.out.println("Venta realizada. Total: $" + total);
                cargar(listaZapatillas);
            } catch (SQLException e) {
                System.out.println("No se pudo realizar la venta.");
            }
        });

        HBox boxVenta = new HBox(10, new Label("sku"), txtSku,
                new Label("cantidad"), txtCantidad, btnVender);
        VBox root = new VBox(10, tabla, boxVenta);
        root.setPadding(new Insets(20));
        Scene scene = new Scene(root, 900, 450);
        stage.setTitle("Venta");
        stage.setScene(scene);
        stage.show();
    }
}
