package cse213.controller;

import java.net.URL;
import java.util.ResourceBundle;

import cse213.miniiras.MainApplicationClass;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class CommonDashBoardViewController {

    @FXML    private BorderPane commonDashBoardBorderPane;
    @FXML
    private MenuBar dashBoardMenuBar;

    @FXML
    void initialize() {

    }

    @FXML
    void loadCourseSpecificWithdrwalChartOnAction(ActionEvent event) {
        loadFxmlParentToBorderPaneCenter("CourseSpecificWithdrawalChartView.fxml");
    }

    @FXML
    void loadUserSpecificGenderRatioChartOnAction(ActionEvent event) {
        loadFxmlParentToBorderPaneCenter("UserSpecificGenderRatioChartView.fxml");
    }

    @FXML
    public void loadAddNewUserViewMenuItemOnAction(ActionEvent actionEvent) {
        loadFxmlParentToBorderPaneCenter("AddNewUserView.fxml");
    }

    @FXML
    public void loadPdfGenerationViewMenuItemOnAction(ActionEvent actionEvent) {

    }

    @FXML
    public void loadAddNewCourseViewMenuItemOnAction(ActionEvent actionEvent) {
        loadFxmlParentToBorderPaneCenter("AddNewCourseView.fxml");
    }

    @FXML
    public void loadCourseInfoFromFileViewMenuItemOnAction(ActionEvent actionEvent) {
        loadFxmlParentToBorderPaneCenter("LoadCourseInfoFromFileView.fxml");
    }

    private void loadFxmlParentToBorderPaneCenter(String fxmlName){
        try {
            FXMLLoader nextFxmlLoader = new FXMLLoader(MainApplicationClass.class.getResource(fxmlName));
            commonDashBoardBorderPane.setCenter(nextFxmlLoader.load());
        }
        catch(Exception e){
            //
        }
    }

    @FXML
    public void loadLoginViewMenuOnAction(ActionEvent actionEvent) {
        //Menu m = (Menu)actionEvent.getSource();
        //Stage localStage = (Stage)(Node)m.getScene().getWindow();
        Stage localStage = (Stage)dashBoardMenuBar.getScene().getWindow();

    }
}
