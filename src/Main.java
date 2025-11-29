package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;

public class Main extends Application {

    private int sekunder = 0;


    private int minuter = 0;
    private int timmar = 0;
    private Timeline timeline;
    private Label tidLabel;

    public void start(Stage stage) {

        Label fornamnText = new Label("Förnamn:");
        Label efternamnText = new Label("Efternamn:");
        Label telefonText = new Label("Telefonnummer:");
        Label adressText = new Label("Adress:");

        TextField fornamn = new TextField();
        TextField efternamn = new TextField();
        TextField telefon = new TextField();
        TextField adress = new TextField();

        Button sparaButton = new Button("Spara medlem");
        Label visaMedlem = new Label(" ");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.add(fornamnText, 0, 0);
        grid.add(fornamn, 1, 0);
        grid.add(efternamnText, 0, 1);
        grid.add(efternamn, 1, 1);
        grid.add(telefonText, 0, 2);
        grid.add(telefon, 1, 2);
        grid.add(adressText, 0, 3);
        grid.add(adress, 1, 3);
        grid.add(sparaButton, 1, 4);
        grid.add(visaMedlem, 0, 5, 2, 1);

        sparaButton.setOnAction(e -> {
            String samladInfo = "Sparad medlem: " + fornamn.getText() + " " + efternamn.getText() + " " + telefon.getText() + " " + adress.getText();
            visaMedlem.setText(samladInfo);
        });

        tidLabel = new Label("00:00:00");

        Button startButton = new Button("Starta");
        Button stopButton = new Button("Stopp");

        HBox buttons = new HBox(10);
        buttons.setAlignment(Pos.CENTER);
        buttons.getChildren().addAll(startButton, stopButton);

        VBox vbox = new VBox(10);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(20));
        vbox.getChildren().addAll(new Label("Tid:"), tidLabel, buttons);

        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            sekunder++;
            if (sekunder == 60) {
                sekunder = 0;
                minuter++;
            }
            if (minuter == 60) {
                minuter = 0;
                timmar++;
            }

            String tid = "";
            if(timmar < 10) tid += "0";
            tid += timmar + ":";
            if(minuter < 10) tid += "0";
            tid += minuter + ":";
            if(sekunder < 10) tid += "0";
            tid += sekunder;
            tidLabel.setText(tid);
        }));


        timeline.setCycleCount(Timeline.INDEFINITE);

        startButton.setOnAction(e -> timeline.play());
        stopButton.setOnAction(e -> timeline.stop());

        VBox vbox2 = new VBox(20);

        vbox2.setPadding(new Insets(20));
        vbox2.getChildren().addAll(grid, vbox);

        Scene scene = new Scene(vbox2, 400, 500);
        stage.setTitle("Medlemsinfo + Tidtagarur");
        stage.setScene(scene);
        stage.show();
    }



    public static void main(String[] args) {
        launch(args);
    }
}