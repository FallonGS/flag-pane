import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class FlagPane extends Application {

    @Override
    public void start(Stage primaryStage) {
        //create a GridPane
        GridPane pane = new GridPane();

        //load images
        ImageView img1 = new ImageView(new Image("flag1.gif"));
        ImageView img2 = new ImageView(new Image("flag2.gif"));
        ImageView img3 = new ImageView(new Image("flag6.gif"));
        ImageView img4 = new ImageView(new Image("flag7.gif"));

        //add images to grid
        pane.add(img1, 0, 0);
        pane.add(img2, 1, 0);
        pane.add(img3, 0, 1);
        pane.add(img4, 1, 1);

        //create scene, set stage
        Scene scene = new Scene(pane, 400, 300);
        primaryStage.setTitle("Exercise 14.1 — Display Images");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
