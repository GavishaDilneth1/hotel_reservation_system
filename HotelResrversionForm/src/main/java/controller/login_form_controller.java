package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class login_form_controller{

    public PasswordField txtPassword;
    public TextField txtUsername;
    public Button btnLogin;
    public Button btnCancell;

    Stage stage = new Stage();

    public void btnLoginOnAction(ActionEvent actionEvent) {
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/customer_dashboard_form.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        stage.show();
        System.out.println("Login sucesfully!!!");
    }

    public void btnCancelOnAction(ActionEvent actionEvent) {
        txtUsername.setText("");;
        txtPassword.setText("");
    }

}
