package com.example.memory;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Arrays;
import java.util.List;

public class MemoryController {
    @FXML
    private Button bt0;
    @FXML
    private Button bt1;
    @FXML
    private Button bt2;
    @FXML
    private Button bt3;
    @FXML
    private Button bt4;
    @FXML
    private Button bt5;
    @FXML
    private Button bt6;
    @FXML
    private Button bt7;
    @FXML
    private Button bt8;
    @FXML
    private Button bt9;
    @FXML
    private Button bt10;
    @FXML
    private Button bt11;

    Button[] buttons1 = new Button[12];
    List<Button> buttons;

    public void initialize() { // Or inside your start(Stage stage) method
        Image back = new Image(getClass().getResourceAsStream("cardImages/backImage.png"));
        ImageView imageView = new ImageView(back);
        imageView.setFitWidth(80);
        imageView.setFitHeight(100);
        imageView.setPreserveRatio(false);
        buttons1 = new Button[] {bt0, bt1, bt2, bt3, bt4, bt5, bt6, bt7, bt8, bt9, bt10, bt11};
        buttons = Arrays.asList(buttons1);
        for (int i = 0; i < 12; i++){
            Button gumb = buttons.get(i);
            gumb.setGraphic(imageView);
        }
    }
}