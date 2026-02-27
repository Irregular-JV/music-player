import javax.swing.*;
import java.awt.*;

public class Componentes {
    public static JButton criarButao(String nome) {
        JButton btn = new JButton(nome);
        btn.setFont(new Font("SansSerif", Font.BOLD, 16));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setForeground(Color.black);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(147, 220, 225), 1, true),
                BorderFactory.createEmptyBorder(7,20,7,20)
        ));
        btn.setFocusPainted(false);
        btn.setBackground(Color.white);
        return btn;
    }

    public static JLabel criarLabel(String nome) {
        JLabel label = new JLabel(nome);
        label.setFont(new Font("SansSerif", Font.BOLD, 16));
        label.setForeground(Color.black);
        return label;
    }
}
