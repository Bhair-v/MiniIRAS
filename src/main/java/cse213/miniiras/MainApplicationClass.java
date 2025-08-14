package cse213.miniiras;

import cse213.user.Student;
import cse213.utility.MyRandom;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

import cse213.user.Employee;
import cse213.user.Faculty;

public class MainApplicationClass extends Application {
    @Override
    public void start(Stage defaultStage) throws IOException {
        /*
        Scanner s = new Scanner(System.in);
        MyRandom r = new MyRandom();
        System.out.println(r.nextInt());
        System.out.println(r.nextInt(100));
        System.out.println(r.nextInt(400,700));
        int x=0,y=0,z=0;
        try {
            x = 10; y = 0;
            z = x / y;
        }
        catch(ArithmeticException e){
            System.out.println("Opps! " + e.toString());
        }
        System.out.println("x="+x+", y="+y+", z="+z);
        */
        FXMLLoader myFxmlLoader = new FXMLLoader(MainApplicationClass.class.getResource("CommonDashBoardView.fxml"));
        //FXMLLoader myFxmlLoader = new FXMLLoader(MainApplicationClass.class.getResource("ChartsView.fxml"));
        //FXMLLoader myFxmlLoader = new FXMLLoader(MainApplicationClass.class.getResource("CreateNewBookView.fxml"));
        //FXMLLoader myFxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LoadBookInfoFromFileView.fxml"));
        //FXMLLoader myFxmlLoader = new FXMLLoader(MainApplicationClass.class.getResource("TextFileReadWriteView.fxml"));
        //FXMLLoader myFxmlLoader = new FXMLLoader(MainApplicationClass.class.getResource("BinaryFileReadWriteView.fxml"));
        //Scene defaultScene = new Scene(myFxmlLoader.load(), 320, 240);
        Scene defaultScene = new Scene(myFxmlLoader.load());
        defaultStage.setTitle("MiniIRAS");
        defaultStage.setScene(defaultScene);
        defaultStage.show();


        Student stud = new Student();
        System.out.println("University Name of the student: " + Student.getUniName());
        Student.setUniName("Independent University, Bangladesh");
        System.out.println("University Name of the student: " + Student.getUniName());

        Student stud2 = new Student();

        System.out.println(stud.toString());
        System.out.println(stud2.toString());


    }

    public static void main(String[] args) {
        String str = "Hello World";
        String str2 = str.toLowerCase();
        //Stage s = new Stage();
        //start(s);
        launch();
    }
}