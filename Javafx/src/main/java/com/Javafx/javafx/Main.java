package com.example.javafx;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;

public class Main extends Application {

    // Fält för formuläret
    private TextField fornamnField;
    private TextField efternamnField;
    private TextField telefonField;
    private TextField adressField;
    private Label sparadLabel; // här visar vi “Sparad: …”

    // Fält för tidtagaruret
    private Label tidLabel;
    private Button startButton;
    private Button stopButton;
    private Timeline timer;
    private int sekunder = 0; // räknare i sekunder

    //psvm så vi kan köra som ren Java
    public static void main(String[] args) {
        launch(args); // startar JavaFX, som anropar start(Stage)
    }

    @Override
    public void start(Stage stage) {
        // --- Formulärdel ---
        Label fornamnLabel = new Label("Förnamn:");
        fornamnField = new TextField();

        Label efternamnLabel = new Label("Efternamn:");
        efternamnField = new TextField();

        Label telefonLabel = new Label("Telefon:");
        telefonField = new TextField();

        Label adressLabel = new Label("Adress:");
        adressField = new TextField();

        Button sparaButton = new Button("Spara medlem");
        sparaButton.setOnAction(ignored -> sparaMedlem());

        // Grid för formulär: 2 kolumner (etikett + fält)
        GridPane formulartabell = new GridPane();
        formulartabell.setHgap(10);
        formulartabell.setVgap(10);
        formulartabell.add(fornamnLabel, 0, 0);
        formulartabell.add(fornamnField, 1, 0);
        formulartabell.add(efternamnLabel, 0, 1);
        formulartabell.add(efternamnField, 1, 1);
        formulartabell.add(telefonLabel, 0, 2);
        formulartabell.add(telefonField, 1, 2);
        formulartabell.add(adressLabel, 0, 3);
        formulartabell.add(adressField, 1, 3);
        formulartabell.add(sparaButton, 1, 4);


        sparadLabel = new Label("");

        // --- Tidtagarurdel ---
        tidLabel = new Label("00:00:00");

        startButton = new Button("Start");
        stopButton = new Button("Stop");
        stopButton.setDisable(true); // kan inte stoppa innan man startar


        timer = new Timeline(new KeyFrame(Duration.seconds(1), ignored -> {
            sekunder++;
            uppdateraTidLabel();
        }));
        timer.setCycleCount(Timeline.INDEFINITE);

        startButton.setOnAction(ignored -> {
            timer.play();
            startButton.setDisable(true);
            stopButton.setDisable(false);
        });

        stopButton.setOnAction(ignored -> {
            timer.stop();
            startButton.setDisable(false);
            stopButton.setDisable(true);
        });

        HBox klockKnappar = new HBox(10, startButton, stopButton);
        klockKnappar.setAlignment(Pos.CENTER_LEFT);

        VBox tidtagarurBox = new VBox(8,
                new Label("Tidtagarur:"),
                tidLabel,
                klockKnappar
        );

        // --- Rotlayout ---
        VBox rot = new VBox(15,
                new Label("Medlemsformulär"),
                formulartabell,
                sparadLabel,
                new Separator(),
                tidtagarurBox
        );
        rot.setPadding(new Insets(15));

        Scene scen = new Scene(rot, 420, 360);
        stage.setTitle("Medlemsformulär & Tidtagarur (JavaFX utan FXML)");
        stage.setScene(scen);
        stage.show();
    }

    private void sparaMedlem() {
        String fornamn = fornamnField.getText();
        String efternamn = efternamnField.getText();
        String telefon = telefonField.getText();
        String adress = adressField.getText();

        String text = "Sparad: " + fornamn + " " + efternamn + ", " + telefon + ", " + adress;
        sparadLabel.setText(text);
    }

    private void uppdateraTidLabel() {

        int timmar = sekunder / 3600;
        int resterande = sekunder - (timmar * 3600);
        int minuter = resterande / 60;
        int sek = resterande - (minuter * 60);


        String h = (timmar < 10) ? "0" + timmar : "" + timmar;
        String m = (minuter < 10) ? "0" + minuter : "" + minuter;
        String s = (sek < 10) ? "0" + sek : "" + sek;

        String text = h + ":" + m + ":" + s;
        tidLabel.setText(text);
    }
}
