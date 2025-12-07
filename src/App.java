import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class App extends Application{
    public static void main(String args[]){
        launch(args);
    }
    public void start(Stage stage) throws Exception{
        
        //Creating of UI controls
        Text sceneTitle=new Text("Welcome");
        sceneTitle.setFont(Font.font("Tahoma",FontWeight.NORMAL,24));
        //Labels for the user name
        Label userName=new Label("User Name");
        TextField userTextField=new TextField();
        
        //Label for the user Password
        Label passWord=new Label("password");
        PasswordField userPassword=new PasswordField();

        //Creation of button
        Button btn=new Button("sign in");
        //setting a btn to MouseEvent
        //MousePressed
        btn.setOnMouseClicked(event->{
            if(btn.getText().equals("sign in")){
                btn.setText("Signned in");
            }
            else{
                btn.setText("sign in");
            }
        });

        //creating a grid pane for login app
        GridPane root =new GridPane();
        root.setAlignment(Pos.CENTER);
        root.setVgap(10);
        root.setHgap(10);
        root.setPadding(new Insets(25,25,25,25));

        
        //Add controls to the grid Pane
        root.add(sceneTitle,0,0,2,1);
        root.add(userName,0,1);
        root.add(userTextField,1,1);
        root.add(passWord,0,2);
        root.add(userPassword,1,2);
        root.add(btn,1,4);

        //creating of scene and set scene to stage
        Scene scene=new Scene(root,500,500);
        stage.setScene(scene);
        //display the stage using stage.show()method
        stage.show();
        
    }
}