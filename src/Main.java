package org.example;

// ====== IMPORTS (Importera alla verktyg vi behöver) ======
// Dessa är som att "låna" färdiga verktyg från JavaFX-biblioteket

import javafx.application.Application;     // Huvudklassen för alla JavaFX-program
import javafx.geometry.Insets;              // För att lägga till mellanrum (padding)
import javafx.geometry.Pos;                 // För att centrera saker
import javafx.scene.Scene;                  // "Scenen" där allt visas
import javafx.scene.control.Button;         // Knappar som man kan klicka på
import javafx.scene.control.Label;          // Text som visas på skärmen
import javafx.scene.control.TextField;      // Textrutor där användaren kan skriva
import javafx.scene.layout.GridPane;        // Layout som ordnar saker i ett rutnät
import javafx.scene.layout.HBox;            // Layout som ordnar saker horisontellt (från vänster till höger)
import javafx.scene.layout.VBox;            // Layout som ordnar saker vertikalt (uppifrån och ner)
import javafx.stage.Stage;                  // Fönstret själv
import javafx.animation.Timeline;           // För att köra kod upprepade gånger (tidtagaruret)
import javafx.animation.KeyFrame;           // En "nyckelram" i tiden
import javafx.util.Duration;                // För att ange tid (sekunder, minuter osv)


// ====== HUVUDKLASSEN ======
// Alla JavaFX-program måste ärva från "Application"
public class MedlemsFormularNybörjare extends Application {

    // ====== VARIABLER FÖR TIDTAGARURET ======
    // Dessa variabler håller koll på hur mycket tid som gått
    private int sekunder = 0;     // Startar på 0 sekunder
    private int minuter = 0;      // Startar på 0 minuter
    private int timmar = 0;       // Startar på 0 timmar

    // Timeline är en "tidslinje" som kör kod varje sekund
    private Timeline timeline;

    // Label som visar tiden på skärmen
    private Label tidLabel;


    // ====== START-METODEN ======
    // Detta är "hjärtat" i programmet - här bygger vi vårt fönster!
    // Metoden körs automatiskt när programmet startar
    @Override
    public void start(Stage primaryStage) {

        // ========================================
        // DEL 1: MEDLEMSFORMULÄR
        // ========================================

        // ------ Skapa Labels (Text som förklarar vad varje fält är) ------
        Label fornamnLabel = new Label("Förnamn:");
        // new Label("text") skapar en ny textetikett
        // "Förnamn:" är texten som visas

        Label efternamnLabel = new Label("Efternamn:");
        Label telefonLabel = new Label("Telefonnummer:");
        Label adressLabel = new Label("Adress:");


        // ------ Skapa TextFields (Textrutor där användaren skriver) ------
        TextField fornamnField = new TextField();
        // new TextField() skapar en tom textruta
        // Användaren kan klicka här och skriva sitt förnamn

        TextField efternamnField = new TextField();
        TextField telefonField = new TextField();
        TextField adressField = new TextField();


        // ------ Skapa en Knapp ------
        Button sparaButton = new Button("Spara medlem");
        // new Button("text") skapar en klickbar knapp
        // "Spara medlem" är texten på knappen


        // ------ Label för att visa sparad information ------
        Label sparadInfoLabel = new Label("");
        // Börjar med tom text ("")
        // Här visas informationen efter man klickat "Spara"

        // Gör texten grön och fet
        sparadInfoLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: green;");


        // ------ GridPane (Ordnar allt i ett fint rutnät) ------
        GridPane formularGrid = new GridPane();
        // GridPane är som en tabell - du kan placera saker i rader och kolumner

        // Sätt avstånd mellan kolumnerna (horisontellt)
        formularGrid.setHgap(10);  // 10 pixlar mellanrum

        // Sätt avstånd mellan raderna (vertikalt)
        formularGrid.setVgap(10);

        // Lägg till mellanrum runt hela rutnätet
        formularGrid.setPadding(new Insets(20));
        // Insets(20) = 20 pixlar mellanrum på alla sidor


        // ------ Lägg till allt i GridPane ------
        // .add(komponent, kolumn, rad)
        // Kolumner börjar på 0 från vänster
        // Rader börjar på 0 från toppen

        formularGrid.add(fornamnLabel, 0, 0);    // Rad 0, kolumn 0 (längst upp till vänster)
        formularGrid.add(fornamnField, 1, 0);    // Rad 0, kolumn 1 (bredvid "Förnamn:")

        formularGrid.add(efternamnLabel, 0, 1);  // Rad 1, kolumn 0
        formularGrid.add(efternamnField, 1, 1);  // Rad 1, kolumn 1

        formularGrid.add(telefonLabel, 0, 2);    // Rad 2, kolumn 0
        formularGrid.add(telefonField, 1, 2);    // Rad 2, kolumn 1

        formularGrid.add(adressLabel, 0, 3);     // Rad 3, kolumn 0
        formularGrid.add(adressField, 1, 3);     // Rad 3, kolumn 1

        formularGrid.add(sparaButton, 1, 4);     // Rad 4, kolumn 1 (knappen)

        // sparadInfoLabel tar upp 2 kolumner (från kolumn 0 till 1)
        formularGrid.add(sparadInfoLabel, 0, 5, 2, 1);
        // add(komponent, startKolumn, startRad, antalKolumner, antalRader)


        // ------ Vad händer när knappen klickas? ------
        sparaButton.setOnAction(e -> {
            // setOnAction = "när knappen klickas, kör denna kod"
            // e -> { ... } är en lambda-funktion (enkel funktion)

            // Hämta texten från alla textfält
            String fornamn = fornamnField.getText();
            // .getText() hämtar texten som användaren har skrivit

            String efternamn = efternamnField.getText();
            String telefon = telefonField.getText();
            String adress = adressField.getText();

            // Skapa en text med all information
            String sparadText = "Sparad: " + fornamn + " " + efternamn +
                    ", " + telefon + ", " + adress;
            // + används för att sätta ihop textsträngar

            // Visa texten i sparadInfoLabel
            sparadInfoLabel.setText(sparadText);
            // .setText("text") ändrar vad som visas i Label
        });


        // ========================================
        // DEL 2: TIDTAGARUR
        // ========================================

        // ------ Label som visar tiden ------
        tidLabel = new Label("00:00:00");
        // Startar med 00:00:00 (timmar:minuter:sekunder)

        // Gör texten stor och fet
        tidLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");


        // ------ Knappar för Start och Stop ------
        Button startButton = new Button("Start");
        Button stopButton = new Button("Stop");


        // ------ HBox för knapparna (lägger knappar bredvid varandra) ------
        HBox tidtagarKnappar = new HBox(10);
        // HBox = Horizontal Box (horisontell låda)
        // (10) = 10 pixlar mellanrum mellan knappar

        // Centrera knapparna
        tidtagarKnappar.setAlignment(Pos.CENTER);

        // Lägg till båda knapparna
        tidtagarKnappar.getChildren().addAll(startButton, stopButton);
        // .getChildren() = få alla komponenter i HBox
        // .addAll(...) = lägg till flera komponenter på en gång


        // ------ VBox för hela tidtagarur-sektionen ------
        VBox tidtagarBox = new VBox(10);
        // VBox = Vertical Box (vertikal låda)
        // (10) = 10 pixlar mellanrum mellan komponenter

        tidtagarBox.setAlignment(Pos.CENTER);  // Centrera allt
        tidtagarBox.setPadding(new Insets(20)); // Mellanrum runt kanterna

        // Lägg till en ram runt tidtagaruret
        tidtagarBox.setStyle("-fx-border-color: black; -fx-border-width: 1;");

        // Lägg till alla komponenter i tidtagarBox
        tidtagarBox.getChildren().addAll(
                new Label("Tidtagarur:"),  // Rubrik
                tidLabel,                   // Tiden
                tidtagarKnappar            // Start och Stop-knapparna
        );


        // ------ Timeline (uppdatera tiden varje sekund) ------
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            // Timeline är en "tidslinje" som kör kod upprepade gånger
            // KeyFrame = en "nyckelram" - saker som händer vid en viss tidpunkt
            // Duration.seconds(1) = varje sekund
            // e -> { ... } = kod som körs varje sekund

            // Öka sekunder med 1
            sekunder++;

            // Om sekunder blir 60, nollställ och öka minuter
            if (sekunder == 60) {
                sekunder = 0;    // Tillbaka till 0 sekunder
                minuter++;       // Öka minuter med 1
            }

            // Om minuter blir 60, nollställ och öka timmar
            if (minuter == 60) {
                minuter = 0;     // Tillbaka till 0 minuter
                timmar++;        // Öka timmar med 1
            }

            // Uppdatera vad som visas på skärmen
            uppdateraTidLabel();
        }));

        // Kör Timeline oändligt många gånger
        timeline.setCycleCount(Timeline.INDEFINITE);
        // INDEFINITE = oändligt


        // ------ Vad händer när Start-knappen klickas? ------
        startButton.setOnAction(e -> {
            timeline.play();  // Starta tidtagaruret
            // .play() = börja köra Timeline
        });


        // ------ Vad händer när Stop-knappen klickas? ------
        stopButton.setOnAction(e -> {
            timeline.stop();  // Stoppa tidtagaruret
            // .stop() = pausa Timeline
        });


        // ========================================
        // DEL 3: SÄTT IHOP ALLT
        // ========================================

        // ------ VBox för hela programmet ------
        VBox huvudLayout = new VBox(20);
        // En vertikal låda som håller både formuläret och tidtagaruret
        // (20) = 20 pixlar mellanrum mellan dem

        huvudLayout.setPadding(new Insets(20));  // Mellanrum runt kanterna

        // Lägg till formuläret och tidtagaruret
        huvudLayout.getChildren().addAll(formularGrid, tidtagarBox);


        // ------ Skapa scenen ------
        Scene scene = new Scene(huvudLayout, 400, 500);
        // Scene är allt som visas i fönstret
        // huvudLayout = allt innehåll
        // 400 = bredd i pixlar
        // 500 = höjd i pixlar


        // ------ Konfigurera fönstret (Stage) ------
        primaryStage.setTitle("Medlemsformulär med Tidtagarur");
        // .setTitle("text") = texten i fönstrets titelrad

        primaryStage.setScene(scene);
        // Sätt scenen i fönstret

        primaryStage.show();
        // Visa fönstret! (utan denna syns ingenting!)
    }


    // ====== HJÄLPMETOD FÖR ATT UPPDATERA TIDEN ======
    // Denna metod formaterar tiden och visar den
    private void uppdateraTidLabel() {
        // String.format formaterar text på ett fint sätt
        // %02d = ett tal med minst 2 siffror (lägg till 0 framför om det behövs)
        // Exempel: 5 blir 05, 12 blir 12
        String tid = String.format("%02d:%02d:%02d", timmar, minuter, sekunder);

        // Uppdatera texten i tidLabel
        tidLabel.setText(tid);
    }


    // ====== MAIN-METODEN ======
    // Detta är där programmet börjar!
    // Java letar alltid efter main-metoden först
    public static void main(String[] args) {
        launch(args);
        // launch() startar JavaFX och anropar start()-metoden
        // args är eventuella kommandoradsargument
    }
}