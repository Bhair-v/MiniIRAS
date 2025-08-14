package cse213.miniiras;

import cse213.nonuser.Assignment;
import cse213.utility.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;

public class BinaryFileReadWriteViewController
{
    @javafx.fxml.FXML
    private TableView<Assignment> assignmentTableView;
    @javafx.fxml.FXML
    private TextArea assignmentContentTextArea;
    @javafx.fxml.FXML
    private TextField creatorIdTextField;
    @javafx.fxml.FXML
    private TableColumn<Assignment, LocalDate> durDateTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Assignment, Integer> creatorIdTableColumn;
    @javafx.fxml.FXML
    private DatePicker dueDateDatePicker;
    @javafx.fxml.FXML
    private TableColumn<Assignment, LocalDate> dateOfCreationTableColumn;
    @javafx.fxml.FXML
    private TableColumn<Assignment, String> contentTableColumn;
    @javafx.fxml.FXML
    private DatePicker dateOfCreationDatePicker;

    @javafx.fxml.FXML
    public void initialize() {
        durDateTableColumn.setCellValueFactory(new PropertyValueFactory<Assignment, LocalDate>("dueDate"));
        contentTableColumn.setCellValueFactory(new PropertyValueFactory<Assignment, String>("content"));
        dateOfCreationTableColumn.setCellValueFactory(new PropertyValueFactory<Assignment, LocalDate>("dateOfCreation"));
        creatorIdTableColumn.setCellValueFactory(new PropertyValueFactory<Assignment, Integer>("creatorId"));
    }

    @javafx.fxml.FXML
    public void appendToBinFileOnAction(ActionEvent actionEvent) {

        File f = null;
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try{
            f = new File("Assignment.bin");
            if(f.exists()){
                fos = new FileOutputStream( f,true );
                oos = new AppendableObjectOutputStream( fos );

            }
            else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream( fos );
            }



            Assignment a =
                new Assignment(
                    Integer.parseInt(creatorIdTextField.getText()),
                    dateOfCreationDatePicker.getValue(),
                    assignmentContentTextArea.getText(),
                    dueDateDatePicker.getValue()
                );

            oos.writeObject(a);

            oos.writeObject(
                    new Assignment(
                    4444,
                    dateOfCreationDatePicker.getValue(),
                    "Do something",
                    dueDateDatePicker.getValue()
                    )
            );





            System.out.println(a.toString());


        }
        catch(Exception e){
            System.out.println(e);
            System.out.println("Failed to write object to file.....");
        }
        finally{
            try {
                if (oos != null) oos.close();
            }
            catch(Exception e){
                //
            }
        }

    }

    @javafx.fxml.FXML
    public void loadFromBinFileOnAction(ActionEvent actionEvent) {

        assignmentTableView.getItems().clear();

        File f = null;
        FileInputStream fis = null;
        ObjectInputStream ois = null;

        try{
            f = new File("Assignment.bin");
            fis = new FileInputStream( f );
            ois = new ObjectInputStream( fis );

            Assignment a = null;
            while(true){
                a = (Assignment) ois.readObject();

                //  If one/more columns are not from model model class
                //  instance returned by readObject(),
                //  we ned to use dummy table view class
                /*
                if(a.getOmuk()==... && a.getTomuk().equals(...) && a.gerSomuk()==...){
                    float curveScale = .....;
                    dummyTVObj = new DummyTableViewClass(
                            a.getField1(), a,getField3(), a.getField4(), curveScale)
                    );
                    assignmentTableView.getItems().add(dummyTVObj);
                }

                 */

                //IF Dummy class is not needed.
                // All columns value will come from
                // model class instance returned by readObject()
                assignmentTableView.getItems().add(a);
            }

            //ois.close();

        }
        catch(Exception e){
            //
        }
        finally{
            try {
                if (ois != null) ois.close();
            }
            catch(Exception e){
                //
            }
        }


    }
}