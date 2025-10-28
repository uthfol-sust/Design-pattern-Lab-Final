package simplejavacalculator;

import javax.swing.*;

public class Parser {
    private JTextArea text;

    public Parser(JTextArea text) {
        this.text = text;
    }

    public JTextArea toBinary(){
        try {
            text.setText("" + Long.toBinaryString(Long.parseLong(text.getText())));
        } catch (NumberFormatException ex) {
            System.err.println("Error while parse to binary." + ex.toString());
        }
        return text;
    }
}
