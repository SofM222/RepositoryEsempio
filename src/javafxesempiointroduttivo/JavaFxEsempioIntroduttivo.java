
package javafxesempiointroduttivo;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class JavaFxEsempioIntroduttivo extends Application {
    

    public void start(Stage stage) {

        // --- 1. Controlli base ---
        Label label = new Label("Inserisci il tuo nome:");
        TextField textField = new TextField();
        Button button = new Button("Saluta");
        
        //modifiche 
        Button button2;
        
        Button button5000;
        Button button500;
       
     
        
        
        // --- 2. Evento del bottone ---
        
        // definizione del(l'oggetto) gestore dell'evento tramite classe anonima:
        /*
        EventHandler<ActionEvent> gestoreEvento = new EventHandler<ActionEvent>()  {
                                                    public void handle(ActionEvent e) {
                                                        String nome = textField.getText();
                                                        if (nome.isEmpty()){
                                                            label.setText("inserisci un nome, per favore!");
                                                        }
                                                        else {label.setText("Ciao, "+ nome + "!");}
                                                    }
                                                };
        button.setOnAction(gestoreEvento);
        */
        // o equivalentemente
        EventHandler<ActionEvent> gestoreEvento = e -> {
                                            String nome = textField.getText();
                                            if(nome.isEmpty()) {
                                              label.setText("Inserisci un nome, per favore!");
                                            }
                                            else {label.setText("Ciao, "+ nome +"!");}    
                                        };
        button.setOnAction(gestoreEvento);
        
        /* o equivalentemente 
        button.setOnAction(e -> {
            String nome = textField.getText();
            if (nome.isEmpty()) {
                label.setText("Inserisci un nome, per favore!");
            } else {
                label.setText("Ciao, " + nome + "!");
            }
        });*/

        // --- 3. Layout dei nodi ---
        VBox layout = new VBox(10);      // spaziatura verticale di 10px
        layout.getChildren().add(label);
        layout.getChildren().add(textField);
        layout.getChildren().add(button);

        // --- 4. Creazione scena e stage ---
        Scene scene = new Scene(layout, 300, 150);
        stage.setScene(scene);
        stage.setTitle("Prima GUI JavaFX");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
    
}
