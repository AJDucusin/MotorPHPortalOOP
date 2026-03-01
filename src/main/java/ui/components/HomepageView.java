package ui.components;

import java.awt.FlowLayout;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import utils.ImageRegistry;
import utils.PortalColorPalette;

public class HomepageView extends JPanel {
    
    public HomepageView(int userId) {
        String imagePath = ImageRegistry.getImageById(userId);
        
        setLayout(new FlowLayout(FlowLayout.LEFT, 20, 20));
        setBackground(PortalColorPalette.PRIMARY_COLOR.getColor());
        JLabel profilePictureLabel = new JLabel();
        profilePictureLabel.setIcon(createScaledIcon(imagePath, 200, 200));
        add(profilePictureLabel);
    }
    
    private ImageIcon createScaledIcon(String path, int width, int height) {
        ImageIcon sourceIcon = new ImageIcon(path);
        Image sourceImage = sourceIcon.getImage();
        Image scaledImage = sourceImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        
        return new ImageIcon(scaledImage);
    }
}
