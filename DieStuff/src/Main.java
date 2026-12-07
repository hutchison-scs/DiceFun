import javafx.application.Application;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.text.Font;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class Main extends Application {
    final static int WIDTH = 640;
    final static int HEIGHT = 480;

    Die die = new Die(); // Die object to be used

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) {
        Label title = new Label("Die Holder");
        Font bigFont = new Font("Arial",40);
        title.setFont(bigFont);

        VBox root = new VBox(20); // 20 pixels between nodes
        root.setAlignment(Pos.CENTER);

        HBox dieCreator = new HBox(20);
        dieCreator.setAlignment(Pos.CENTER);

        TextField inputNumSides = new TextField("");
        inputNumSides.setMaxWidth(150);
        inputNumSides.setFont(bigFont);

        Button btnCreate = new Button("Create Die");
        btnCreate.setFont(bigFont);

        dieCreator.getChildren().addAll(inputNumSides,btnCreate);
         

        Button btnRoll = new Button("Roll Die");
        btnRoll.setFont(bigFont);

        Label result = new Label("Result");
        result.setFont(bigFont);
        Label lblValue = new Label(); // output of results
        lblValue.setFont(bigFont);

        btnCreate.setOnAction(e-> {

        });

        btnRoll.setOnAction(e-> {
            die.roll();
            int value = die.getValue();
            lblValue.setText(String.valueOf(value));
        });

        // add the nodes to the layout
        root.getChildren().add(title);
        root.getChildren().add(dieCreator);
        root.getChildren().addAll(btnRoll,result, lblValue);

        // setup Scene and show
        Scene scene = new Scene(root, WIDTH, HEIGHT);
        stage.setScene(scene);
        stage.show();
    }
}