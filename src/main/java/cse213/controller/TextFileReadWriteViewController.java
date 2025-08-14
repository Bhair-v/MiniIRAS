package cse213.controller;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.io.FileWriter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TextFileReadWriteViewController
{
    @javafx.fxml.FXML
    private Label outputLabel;
    @javafx.fxml.FXML
    private TextArea inputTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        /*  //NO Exception Handling Mechanism deployed (NO try-catch-finally is used)
        int a,b;
        float c;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a:"); a = s.nextInt();
        System.out.print("Enter b:"); b = s.nextInt();
        System.out.println("a = "+ a +" , b = " + b);
        c = (float) a / b;
        System.out.println("c = " + c);
        */
        try{
            int a,b;
            float c;
            Scanner s = new Scanner(System.in);
            System.out.print("Enter a:"); a = s.nextInt();
            System.out.print("Enter b:"); b = s.nextInt();
            System.out.println("a = "+ a +" , b = " + b);
            c = (float) a / b;
            System.out.println("c = " + c);
        }
        catch(InputMismatchException e){
            // custom code related to recovery from imput mismatch
        }
        catch(ArithmeticException e){
            // custom code related to handling arithmetic exception
        }
        catch(Exception e){
            // generic code to perform some generic task such as
            // notifying user about the exception,
            // make some log entry for future analytics
        }

        // rest of 

    }

    @javafx.fxml.FXML
    public void readFromTextFileButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void createNewTextFileButtonOnAction(ActionEvent actionEvent) {
        try {
            String fileContentStr = inputTextArea.getText();
            FileWriter fw = new FileWriter("sample.txt");
            fw.write(fileContentStr);
            fw.close();
        }
        catch(Exception e){
            //
        }
        finally{

        }
    }

    @javafx.fxml.FXML
    public void appendContentToTextFileButtonOnAction(ActionEvent actionEvent) {
    }
}