package com.example.memory;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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
    @FXML
    private Button rstBt;

    Button[] buttons1 = new Button[12];
    List<Button> buttons;
    List<Image> frontImages = new ArrayList<>();
    Image backImage;
    private Button firstClicked = null;
    private Button secondClicked = null;

    @FXML
    public void initialize() {
        backImage = new Image(getClass().getResourceAsStream("cardImages/backImage2.png"));

        buttons1 = new Button[] {bt0, bt1, bt2, bt3, bt4, bt5, bt6, bt7, bt8, bt9, bt10, bt11};
        buttons = Arrays.asList(buttons1);

        String[] imageNames = {"image1.png", "image2.png", "image3.png", "image4.png", "image5.png", "image6.png"};
        for (String name : imageNames) {
            Image img = new Image(getClass().getResourceAsStream("cardImages/" + name));
            frontImages.add(img);
            frontImages.add(img);
        }

        Collections.shuffle(frontImages);
        for (int i = 0; i < 12; i++) {
            Button button = buttons.get(i);

            // Set the initial back image
            button.setGraphic(createCardView(backImage));

            // 3. Store the button's assigned front image directly inside the button
            button.setUserData(frontImages.get(i));

            // 4. Handle the click event
            button.setOnAction(event -> cardClick(button));
        }
    }
    private void cardClick(Button clickedButton) {
        Image frontImage = (Image) clickedButton.getUserData();
        clickedButton.setGraphic(createCardView(frontImage));
        if (!clickedButton.equals(rstBt)) {
            if (firstClicked == null) {
                firstClicked = clickedButton;
            } else if (secondClicked == null) {
                secondClicked = clickedButton;
            } else {
                if (!checkMatch(firstClicked, secondClicked)) {
                    firstClicked.setGraphic(createCardView(backImage));
                    secondClicked.setGraphic(createCardView(backImage));
                    firstClicked = clickedButton;
                    secondClicked = null;
                } else {
                    firstClicked = clickedButton;
                    secondClicked = null;
                }
            }
        }
        else{
            firstClicked = null;
            secondClicked = null;
        }
    }


    private ImageView createCardView(Image image) {
        ImageView view = new ImageView(image);
        view.setFitWidth(90);
        view.setFitHeight(90);
        view.setPreserveRatio(false);
        return view;
    }

    private boolean checkMatch(Button frst, Button scnd){
        if(frst.getUserData().equals(scnd.getUserData())){
            return true;
        }
        else{
            return false;
        }
    }

    @FXML
    private void restartButton(ActionEvent e){
        Collections.shuffle(frontImages);
        for (int i = 0; i < 12; i++) {
            Button button = buttons.get(i);

            button.setGraphic(createCardView(backImage));

            button.setUserData(frontImages.get(i));

            button.setOnAction(event -> cardClick(button));
        }
    }
}
