package cse213.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.input.MouseEvent;

public class UserSpecificGenderRatioChartViewController {

    @FXML    private ResourceBundle resources;
    @FXML    private URL location;
    @FXML    private PieChart genderRatioPieChart;
    @FXML    private ComboBox<String> userTypeComboBox;

    Alert dataAlert = new Alert(Alert.AlertType.INFORMATION);

    private ObservableList<PieChart.Data> list
            = FXCollections.observableArrayList();
    //private ObservableList<PieChart.Data> list2 = new ArrayList<PieChart.Data>();

    @FXML
    void loadGenderRatioPieChartButtonOnAction(ActionEvent event) {
        list.clear();
        if(userTypeComboBox.getValue().equals("Student")) {

            //code to open Student.bin file. Then
            try {
                // while(true){
                //S = (Student) ois.readObject();
                //if(s.getGender().equals("Male") maleCount++;
                //else frmaleCount++;
                //}
            }
            catch(Exception e){
                //list.add( new PieChart.Data("Male-Student",maleCount) );
                //list.add( new PieChart.Data("Female-Student",femaleCount) );
            }
            finally{
                //close ois
            }

            //code to open Student.bin and calculate 2 counts based on gender using getter
            list.add( new PieChart.Data("Male-Student",7000) );
            list.add( new PieChart.Data("Female-Student",5400) );
            genderRatioPieChart.setData(list);
            //genderRatioPieChart.getData().add(new PieChart.Data("Others-Student",25));
        }
        else if(userTypeComboBox.getValue().equals("Faculty")){
            //list.add( new PieChart.Data("Male-Faculty",250) );
            //list.add( new PieChart.Data("Female-Faculty",160) );
            //genderRatioPieChart.setData(list);
            //genderRatioPieChart.getData().add(new PieChart.Data("Others",2));

            genderRatioPieChart.getData().clear();
            genderRatioPieChart.getData().add(new PieChart.Data("Male-Faculty",250));
            genderRatioPieChart.getData().add(new PieChart.Data("Female-Faculty",160));


        }

        //genderRatioPieChart.setData(list);
        //genderRatioPieChart.getData().add(new PieChart.Data("Others",20));
        /*
        list.clear();
        genderRatioPieChart.getData().add(new PieChart.Data("Java",50));
        genderRatioPieChart.getData().add(new PieChart.Data("C++",40));
        genderRatioPieChart.getData().add(new PieChart.Data("Python",30));
        genderRatioPieChart.getData().add(new PieChart.Data("C#",10));
        genderRatioPieChart.getData().add(new PieChart.Data("C",15));
        */

        for(PieChart.Data data: genderRatioPieChart.getData()){

            data.getNode().addEventHandler(MouseEvent.MOUSE_CLICKED,
                    new EventHandler<MouseEvent>(){
                        @Override
                        public void handle(MouseEvent event) {

                            dataAlert.setContentText(
                                    "No of "
                                            + data.getName() + " user is: "
                                            + data.getPieValue()
                            );

                            /*
                            dataAlert.setContentText(
                                    "No of students enrolled for "
                                    + data.getName() + " training is: "
                                    + data.getPieValue()
                            );
                            */

                            dataAlert.showAndWait();
                            //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
                        }
                    }
            );

        }
    }

    @FXML
    void initialize() {
        String[] users = {"Faculty", "Student", "Accountant"};
        //CASE-1:
        //userTypeComboBox.getItems().addAll(users);

        //CASE-2:
        ObservableList<String> myUserList;
        //myUserList = new ArrayList<String>(); //Error: NO is-a relationship
        myUserList = FXCollections.observableArrayList();
        myUserList.addAll(users);
        //myUserList.addAll("Faculty", "Student", "Accountant");
        userTypeComboBox.setItems(myUserList);


    }
}