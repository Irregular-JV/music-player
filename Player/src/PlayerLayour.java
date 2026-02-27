import jaco.mp3.player.MP3Player;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.AudioFileIO;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.Tag;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.HashMap;
import java.util.Map;


public class PlayerLayour extends JFrame {

    public MP3Player player;
    public Map<Integer, Musica> musicas = new HashMap<>();
    int qtd_music = 0;
    int cont = 0;
    private JLabel nome_musica;
    private File pastaMusica;

    public PlayerLayour() {
        super("Music Player");
        pastaMusica = new File("/home/joao/Área de trabalho/musicas");
        configMusicas();
        this.getContentPane().setBackground(Color.white);
        configurarJanela();
    }
//    Configurações da janela do player
    public void configurarJanela() {
        this.setSize(400,200);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); //Centraliza a interface na tela do usuario
        this.setLayout(new FlowLayout());
        adicionarComponentes();
        this.setVisible(true);
    }

    public void adicionarComponentes() {
        JButton btn = Componentes.criarButao("\u25B6");
        JButton btn_next = Componentes.criarButao("\u23ED");
        JButton btn_skipDown = Componentes.criarButao("\u23EE");
        JButton diretorio = Componentes.criarButao("procurar");
        nome_musica = Componentes.criarLabel(" ");


        playMusica(btn);
        nextMusic(btn_next);
        DownMusic(btn_skipDown);
        procurarMusicas(diretorio, btn);

        this.add(btn_skipDown);
        this.add(btn);
        this.add(btn_next);
        this.add(diretorio);
        this.add(nome_musica);
    }

    public void configMusicas() {
        File file = pastaMusica;
        player = new MP3Player();
        File [] files_list = file.listFiles();
        if (files_list != null) {
            qtd_music = files_list.length;
                for(int i = 0; i < files_list.length; i++) {
                    String title = "Nome desconecido";
                    try {
                        AudioFile f = AudioFileIO.read(files_list[i]);
                        Tag tag = f.getTag();
                        title = tag.getFirst(FieldKey.TITLE);
                    } catch (Exception err) {
                        System.out.println(err);
                    }
                    Musica m = new Musica(title, 0, null,files_list[i]);
                    musicas.put(i, m);
                    player.addToPlayList(musicas.get(i).getPath());
                }
                player.setRepeat(true);
        }
        player.setMusicFinishedListener(() -> {

            SwingUtilities.invokeLater(() -> {

                if (cont < qtd_music - 1) {
                    cont++;
                } else {
                    cont = 0;
                }

                String nome = musicas.get(cont).getName();
                nome_musica.setText(nome);
            });

        });
    }




    public void playMusica(JButton btn) {
        String nome = musicas.get(cont).getName();
        nome_musica.setText(nome);
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(player.isStopped()) {
                    player.play();
                    btn.setText("\u23F8");
                }
                else if(player.isPaused()) {
                    player.play();
                    btn.setText("\u23F8");

                } else {
                    player.pause();
                    btn.setText("\u25B6");

                }
            }
        });
    }

    public void nextMusic(JButton btn) {
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(cont < qtd_music -1) {
                    cont++;
                } else {
                    cont = 0;
                }
                player.skipForward();
                String nome = musicas.get(cont).getName();
                nome_musica.setText(nome);
            }
        });
    }

    public void DownMusic(JButton btn) {
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(cont > 0) {
                    cont--;
                } else {
                    cont = qtd_music -1;
                }
                player.skipBackward();
                String nome = musicas.get(cont).getName();
                nome_musica.setText(nome);
            }
        });
    }

    public void procurarMusicas(JButton btn, JButton btn1) {
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fc = new JFileChooser();
                fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                int selecionado = fc.showOpenDialog(null);
                if(selecionado == JFileChooser.APPROVE_OPTION) {
                    File direct = fc.getSelectedFile();
                    pastaMusica = direct;
                    cont = 0;
                    player.stop();
                    configMusicas();
                    nome_musica.setText(musicas.get(cont).getName());
                    btn1.setText("\u25B6");
                    System.out.println(direct);
                }
            }
        });
    }

}
