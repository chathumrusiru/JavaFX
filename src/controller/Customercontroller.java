package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Customer;

import java.util.ArrayList;

public class Customercontroller {
    public TextField txtname;
    public TextField txtcity;
    public TableView tblcustomerview;
    public TableColumn colName;
    public TableColumn colcity;

    ArrayList<Customer> customerArrayList = new ArrayList();

    public void btnAddonAction(ActionEvent actionEvent) {
        String username = txtname.getText();
        System.out.println(username);

        String usercity = txtcity.getText();
        System.out.println(usercity);

        Customer customer = new Customer(username, usercity);
        customerArrayList.add(customer);
        System.out.println("object array" + customer);
        System.out.println("ArrayList" + customerArrayList);

    }

    public void btnLoadonAction(ActionEvent actionEvent) {
    loadTable();
    }
    private void loadTable(){
        colName.setCellValueFactory((new PropertyValueFactory<>("name")));
        colcity.setCellValueFactory((new PropertyValueFactory<>("city")));

        ObservableList<Customer> customerObservableList = FXCollections.observableArrayList();

        customerArrayList.forEach((Customer customer)-> {
            customerObservableList.add(customer);
        });

        tblcustomerview.setItems(customerObservableList);

    }
}
