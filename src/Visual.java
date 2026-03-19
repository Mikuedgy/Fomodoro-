import javax.swing.*;
import java.awt.*;

public class Visual extends JFrame implements Ruler {

    // Labels
    private JLabel labelTotalWork;
    private JLabel labelTotalPause;
    private JLabel labelTime;
    private JLabel labelState;

    // Botones
    private JButton btnStart;
    private JButton btnPause;

    // Musica
    private JComboBox<String> musicSelector;

    public Visual() {
        // Configuracion de la ventana
        setTitle("Pomodoro");
        setSize(300, 500);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel de totales
        JPanel panelTotals = new JPanel(new GridLayout(2, 1));
        labelTotalWork  = new JLabel("Total trabajo: 00:00",  SwingConstants.LEFT);
        labelTotalPause = new JLabel("Total descanso: 00:00", SwingConstants.LEFT);
        panelTotals.add(labelTotalWork);
        panelTotals.add(labelTotalPause);
        panelTotals.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));


        // Panel central del tiempo
        JPanel panelTime = new JPanel(new GridLayout(2, 1));
        labelTime  = new JLabel("25:00",       SwingConstants.CENTER);
        labelState = new JLabel("TRABAJANDO",  SwingConstants.CENTER);
        labelTime.setFont(new Font("Monospaced", Font.BOLD, 48));
        panelTime.add(labelTime);
        panelTime.add(labelState);

        // Panel de botones
        JPanel panelButtons = new JPanel(new FlowLayout());
        btnStart = new JButton("INICIAR");
        btnPause = new JButton("PAUSAR");
        panelButtons.add(btnStart);
        panelButtons.add(btnPause);

        // Panel de musica
        JPanel panelMusic = new JPanel(new FlowLayout());
        String[] options = {"Sin musica", "Lofi", "Rain", "Forest"};
        musicSelector = new JComboBox<>(options);
        panelMusic.add(new JLabel("Musica: "));
        panelMusic.add(musicSelector);

        // Panel central que agrupa tiempo y botones
        JPanel panelCenter = new JPanel(new BorderLayout());
        panelCenter.add(panelTime,    BorderLayout.CENTER);
        panelCenter.add(panelButtons, BorderLayout.SOUTH);

        // Armar ventana
        add(panelTotals,  BorderLayout.NORTH);
        add(panelCenter,  BorderLayout.CENTER);
        add(panelMusic,   BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void update(int resec) {
        int min = resec / 60;
        int seg = resec % 60;
        labelTime.setText(String.format("%02d:%02d", min, seg));
    }

}
