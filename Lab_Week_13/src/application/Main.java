package application;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.Hashtable;
import java.util.ArrayList;

public class Main extends Application {

    Hashtable<Integer, ArrayList<Integer>> results = new Hashtable<>();
    int completed = 0;
    
    public void start(Stage stage) {
        TextArea output = new TextArea();
        output.setEditable(false);
        Button button = new Button("Generate Lotto");
       
        button.setOnAction(e -> {
            results.clear();
            completed = 0;
            output.clear();
            button.setDisable(true);
            for (int i = 1; i <= 5; i++) {
                int run = i;

                Thread thread = new Thread(() -> {
                    ArrayList<Integer> numbers = LottoGenerator.generate();
                    results.put(run, numbers);
                    LottoDatabase.save(run, numbers);
                    Platform.runLater(() -> {
                        output.appendText("Run " + run + ": " + numbers + "\n");
                        completed++;
                        if (completed == 5) {
                            output.appendText("\nFinal Result: " + results.get(5));
                            button.setDisable(false);
                        }
                    });
                });
                thread.start();}
        });

        VBox root = new VBox(10, button, output);
        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("Lotto Generator");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
