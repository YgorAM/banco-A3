import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.*;

public class GhostText extends JTextField implements FocusListener {
    private String ghostText;
    private boolean showingGhost;

  //Definições do GhostText
    public GhostText(String ghostText) {
        this.ghostText = ghostText;
        this.showingGhost = true;
        setText(ghostText);
        setForeground(Color.GRAY);
        addFocusListener(this);
    }

    @Override
    public void focusGained(FocusEvent e) {
        if (showingGhost) {
            setText("");
            setForeground(Color.BLACK);
            showingGhost = false;
        }
    }

    @Override
    public void focusLost(FocusEvent e) {
        if (getText().isEmpty()) {
            setText(ghostText);
            setForeground(Color.GRAY);
            showingGhost = true;
        }
    }

    @Override
    public String getText() {
        return showingGhost ? "" : super.getText();
    }
}
