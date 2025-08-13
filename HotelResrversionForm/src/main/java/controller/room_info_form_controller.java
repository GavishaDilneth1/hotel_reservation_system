package controller;

import com.jfoenix.controls.*;
import com.sun.javafx.charts.Legend;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Roominfo;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class room_info_form_controller implements Initializable{
    public Button btncancelLoad;
    public TableView <Roominfo> tbleRoomInfo;
    public JFXTextField txtRoomId;
    public JFXTextField txtpricenight;
    public JFXTextArea txtdescripyion;
    public JFXRadioButton radiobtnavailibiliity;
    public JFXComboBox <String> combotype;
    public JFXComboBox <String> comboguest;
    public JFXComboBox <String> combofloor;
    public JFXButton btnADD;
    public JFXButton btnUpdate;
    public JFXButton btnDeletee;
    public JFXRadioButton radiobtnunvailibility;
    ObservableList<Roominfo> roomInfos = FXCollections.observableArrayList();


    public Button btnLoadTable;

    @FXML
    private TableColumn<?, ?> ColRoom;

    @FXML
    private TableColumn<?, ?> colMax;

    @FXML
    private TableColumn<?, ?> colPrice;

    @FXML
    private TableColumn<?, ?> colType;

    @FXML
    private TableColumn<?, ?> colavail;

    @FXML
    private TableColumn<?, ?> coldescript;

    @FXML
    private TableColumn<?, ?> colfloor;


    @FXML
    void btnLoadTableOnAction(javafx.event.ActionEvent actionEvent) {

        Connection connection;
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_reservation_system", "root", "1234");
            String SQL = "SELECT * FROM rooms;";

            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()){
                Roominfo roomInfo = new Roominfo(
                        resultSet.getString("room_id"),
                        resultSet.getString("type"),
                        resultSet.getString("description"),
                        resultSet.getDouble("price_per_night"),
                        resultSet.getInt("max_guests"),
                        resultSet.getBoolean("availability"),
                        resultSet.getInt("floor")
                );
                System.out.println(roomInfo);
                roomInfos.add(roomInfo);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }



        ColRoom.setCellValueFactory(new PropertyValueFactory<>("roomId"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("pricePerNight"));
        colMax.setCellValueFactory(new PropertyValueFactory<>("maxGuest"));
        colavail.setCellValueFactory(new PropertyValueFactory<>("availability"));
        coldescript.setCellValueFactory(new PropertyValueFactory<>("description"));
        colfloor.setCellValueFactory(new PropertyValueFactory<>("floor"));

        tbleRoomInfo.setItems(roomInfos);
    }

    public void btncancelLoadOnAction(ActionEvent actionEvent) {
    }

    public void btnADDOnAction(ActionEvent actionEvent) {
        String roomid = txtRoomId.getText();
        String type = combotype.getValue();
        double pricePerNight = Double.parseDouble(txtpricenight.getText());
        int maxGuest = Integer.parseInt( comboguest.getValue());
        boolean availability = checkavailability();
        String description = txtdescripyion.getText();
        int floor = Integer.parseInt( combofloor.getValue());



        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_reservation_system" , "root", "1234");

            String SQL = "INSERT INTO rooms VALUES(?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);

            preparedStatement.setObject(1,roomid);
            preparedStatement.setObject(2,type);
            preparedStatement.setObject(3,pricePerNight);
            preparedStatement.setObject(4,maxGuest);
            preparedStatement.setObject(5,availability);
            preparedStatement.setObject(6,description);
            preparedStatement.setObject(7,floor);

            preparedStatement.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void btnUpdateOnAction(ActionEvent actionEvent) {
    }

    public void btnDeleteeOnAction(ActionEvent actionEvent) {
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        combotype.setItems(FXCollections.observableArrayList("Single", "Double", "Suite"));
        comboguest.setItems(FXCollections.observableArrayList("1", "2", "3", "4", "5", "10"));
        combofloor.setItems(FXCollections.observableArrayList("1", "2", "3", "4", "5", "6"));
     //   Radio Button Action Control;

        ToggleGroup toggleGroup = new ToggleGroup();
        radiobtnavailibiliity.setToggleGroup(toggleGroup);
        radiobtnunvailibility.setToggleGroup(toggleGroup);
    }

    public boolean checkavailability() {
       if (radiobtnavailibiliity.isSelected()){
           return true;
       }else {
           return false;
       }
    }
}
