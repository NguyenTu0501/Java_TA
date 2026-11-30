package B8;

import B8.swing.LoginFrame;

import javax.swing.*;

public class Main {
    void main(){
        SwingUtilities.invokeLater(() ->{
            new LoginFrame().setVisible(true);
        });
    }
}
