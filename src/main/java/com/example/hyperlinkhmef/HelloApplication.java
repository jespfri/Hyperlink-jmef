package com.example.hyperlinkhmef;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;


import java.awt.*;
import java.io.IOException;
import java.net.URI;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        Scene scene = new Scene(grid, 300, 300);


        Hyperlink link = new Hyperlink("Publicidad");
        link.setOnAction(e ->
        {
            try {
                Desktop.getDesktop().browse(URI.create("https://romeo-is-a-dead-man.grasshopper.co.jp/en/"));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        Label lmal = new Label("¿Por que pondrías un hiperenlace de botón?");
        lmal.setVisible(false);
        Hyperlink link2 = new Hyperlink("Mal uso de un hiperenlace");
        link2.setOnAction(e ->
        {
            lmal.setVisible(true);
        });

        grid.add(lmal, 0, 2);
        grid.add(link, 0, 0);
        grid.add(link2, 0, 1);


        stage.setTitle("Hiperenlace");
        stage.setScene(scene);
        stage.show();
    }
}
