package cse213.miniiras;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;

import java.io.File;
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
        /*
        //NO Exception Handling Mechanism deployed (NO try-catch-finally is used)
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
            System.out.println("Wrong input!");
            // custom code related to recovery from imput mismatch
        }
        catch(ArithmeticException e){
            System.out.println("Oops! Div by Zero.");
            // custom code related to handling arithmetic exception
        }
        catch(Exception e){
            System.out.println(e.toString());
            // generic code to perform some generic task such as
            // notifying user about the exception,
            // make some log entry for future analytics
        }

        System.out.println("Good buy");

    }

    @javafx.fxml.FXML
    public void readFromTextFileButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void createNewTextFileButtonOnAction(ActionEvent actionEvent) {
      try{
            String fileContentStr = inputTextArea.getText();
            //FileWriter fw = new FileWriter("sample.txt");
            //fw.write(fileContentStr);
            File f = new File("sample.txt");
            FileWriter fw = new FileWriter(f);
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

        try {
            String fileContentStr = inputTextArea.getText();
            FileWriter fw = null;
            FileChooser fc = new FileChooser();
            File userGivenFile = fc.showSaveDialog(null);
            if (userGivenFile!=null){
                if(userGivenFile.exists())
                    fw = new FileWriter(userGivenFile, true);
                else
                    fw = new FileWriter(userGivenFile);
                fw.write(fileContentStr);
            }
            else{
                //alert
            }


            fw.close();
        }
        catch(Exception e){
            //
        }
        finally{

        }
    }
}