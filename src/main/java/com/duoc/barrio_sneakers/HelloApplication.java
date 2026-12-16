package com.duoc.barrio_sneakers;

import com.duoc.barrio_sneakers.controller.DatabaseConnection;
import com.duoc.barrio_sneakers.view.Registrar;
import com.duoc.barrio_sneakers.view.Venta;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        Login(stage);
    }

    private void Login(Stage stage) {
        Label lblTitulo = new Label("Inicio de Sesión");

        Label lblUsuario = new Label("Usuario:");
        TextField txtUsuario = new TextField();

        Label lblPassword = new Label("Contraseña:");
        PasswordField txtPassword = new PasswordField();

        Button btnIngresar = new Button("Ingresar");
        Label lblLoginMsg = new Label();

        btnIngresar.setOnAction(event -> {
            String sql = "SELECT * FROM usuario WHERE usuario = ? AND contrasena = ?";

            try (Connection con = DatabaseConnection.getConnection();
                 PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, txtUsuario.getText().trim());
                pst.setString(2, txtPassword.getText());

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    abrirVentanaPrincipal(stage);
                } else {
                    lblLoginMsg.setText("Credenciales incorrectas.");
                }

            } catch (Exception ex) {
                lblLoginMsg.setText(ex.getMessage());
            }
        });

        VBox loginBox = new VBox(10, lblTitulo, lblUsuario,
                txtUsuario, lblPassword, txtPassword,
                btnIngresar, lblLoginMsg);

        loginBox.setPadding(new Insets(30));

        Scene loginScene = new Scene(loginBox, 360, 260);

        stage.setTitle("Login");
        stage.setScene(loginScene);
        stage.show();
    }

    private void abrirVentanaPrincipal(Stage stage) {
        Label titulo = new Label("Barrio Sneakers");
        titulo.setFont(new Font("Arial", 16));
        titulo.setLayoutX(98);
        titulo.setLayoutY(60);

        Button btnRegistrar = new Button("Registrar");
        btnRegistrar.setLayoutX(125);
        btnRegistrar.setLayoutY(107);
        btnRegistrar.setOnAction(event -> new Registrar().start(new Stage()));

        Button btnVender = new Button("Venta");
        btnVender.setLayoutX(134);
        btnVender.setLayoutY(147);
        btnVender.setOnAction(event -> new Venta().start(new Stage()));

        Pane container = new Pane(titulo, btnRegistrar, btnVender);
        Scene scene = new Scene(container, 320, 240);
        stage.setTitle("Barrio Sneakers");
        stage.setScene(scene);
        stage.show();
    }
}