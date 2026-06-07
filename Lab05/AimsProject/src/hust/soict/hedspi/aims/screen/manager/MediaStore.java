package hust.soict.hedspi.aims.screen.manager;

import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.media.Playable;

import javax.swing.*;
import java.awt.*;

public class MediaStore extends JPanel {
    private Media media;

    public MediaStore(Media media) {
        this.media = media;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 15));
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel cost = new JLabel("" + media.getCost() + " $");
        cost.setAlignmentX(CENTER_ALIGNMENT);

        JPanel container = new JPanel();
        container.setLayout(new FlowLayout(FlowLayout.CENTER));

        if (media instanceof Playable) {
            JButton playButton = new JButton("Play");
            playButton.addActionListener(e -> {
                JDialog dialog = new JDialog();
                dialog.setTitle("Now Playing");
                dialog.setLayout(new FlowLayout());
                dialog.add(new JLabel("Playing: " + media.getTitle()));
                dialog.setSize(300, 100);
                dialog.setLocationRelativeTo(null);
                dialog.setVisible(true);
                try {
                    ((Playable) media).play();
                } catch (hust.soict.hedspi.aims.exception.PlayerException ex) {
                    JDialog err = new JDialog();
                    err.setTitle("Playback Error");
                    err.setLayout(new FlowLayout());
                    err.add(new JLabel("Cannot play media: " + media.getTitle()));
                    err.setSize(300, 100);
                    err.setLocationRelativeTo(null);
                    err.setVisible(true);
                }
            });
            container.add(playButton);
        }

        this.add(Box.createVerticalGlue());
        this.add(title);
        this.add(cost);
        this.add(Box.createVerticalGlue());
        this.add(container);

        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }
}