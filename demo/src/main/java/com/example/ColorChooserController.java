package com.example;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.StringConverter;

public class ColorChooserController {

    @FXML private Slider redSlider;
    @FXML private Slider greenSlider;
    @FXML private Slider blueSlider;
    @FXML private Slider alphaSlider;
    @FXML private TextField redTextField;
    @FXML private TextField greenTextField;
    @FXML private TextField blueTextField;
    @FXML private TextField alphaTextField;
    @FXML private Rectangle colorRectangle;

    public void initialize() {
        // Bidirectional bindings: slider <-> text field, using converters so
        // typing in a TextField drives the Slider and vice versa.
        Bindings.bindBidirectional(
            redTextField.textProperty(), redSlider.valueProperty(), intConverter(redSlider));
        Bindings.bindBidirectional(
            greenTextField.textProperty(), greenSlider.valueProperty(), intConverter(greenSlider));
        Bindings.bindBidirectional(
            blueTextField.textProperty(), blueSlider.valueProperty(), intConverter(blueSlider));
        Bindings.bindBidirectional(
            alphaTextField.textProperty(), alphaSlider.valueProperty(), doubleConverter(alphaSlider));

        // Update the rectangle's fill whenever any slider value changes.
        redSlider.valueProperty().addListener((obs, o, n) -> updateColor());
        greenSlider.valueProperty().addListener((obs, o, n) -> updateColor());
        blueSlider.valueProperty().addListener((obs, o, n) -> updateColor());
        alphaSlider.valueProperty().addListener((obs, o, n) -> updateColor());
    }

    /** Converter for integer channel values (0–255). */
    private StringConverter<Number> intConverter(Slider slider) {
        return new StringConverter<Number>() {
            @Override
            public String toString(Number n) {
                return String.format("%.0f", n.doubleValue());
            }

            @Override
            public Number fromString(String s) {
                try {
                    int v = Integer.parseInt(s.trim());
                    // Clamp to the slider's valid range.
                    return Math.min((int) slider.getMax(), Math.max((int) slider.getMin(), v));
                } catch (NumberFormatException e) {
                    // Reason: keep the current value when the user types an incomplete/invalid number.
                    return slider.getValue();
                }
            }
        };
    }

    /** Converter for the decimal alpha channel (0.0–1.0). */
    private StringConverter<Number> doubleConverter(Slider slider) {
        return new StringConverter<Number>() {
            @Override
            public String toString(Number n) {
                return String.format("%.2f", n.doubleValue());
            }

            @Override
            public Number fromString(String s) {
                try {
                    double v = Double.parseDouble(s.trim());
                    return Math.min(slider.getMax(), Math.max(slider.getMin(), v));
                } catch (NumberFormatException e) {
                    return slider.getValue();
                }
            }
        };
    }

    /** Reads the current slider values and updates the rectangle's fill color. */
    private void updateColor() {
        int red   = (int) redSlider.getValue();
        int green = (int) greenSlider.getValue();
        int blue  = (int) blueSlider.getValue();
        double alpha = alphaSlider.getValue();
        colorRectangle.setFill(Color.rgb(red, green, blue, alpha));
    }
}
