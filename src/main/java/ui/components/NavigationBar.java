package ui.components;

import java.awt.Component;
import java.awt.event.ActionListener;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import utils.PortalColorPalette;
import utils.PortalDimension;

public class NavigationBar extends JPanel {
    private final JButton homepageButton;
    private final JButton profileButton;
    
    private final PortalDimension dimension = PortalDimension.INSTANCE;
    
    public NavigationBar() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(PortalColorPalette.SECONDARY_COLOR.getColor());
        setPreferredSize(dimension.navigationBarDimensions());
        homepageButton = buttonCreator("Homepage");
        profileButton = buttonCreator("Profile");
        add(Box.createVerticalStrut(40));
        add(homepageButton);
        add(Box.createVerticalStrut(10));
        add(profileButton);
    }
    
    private JButton buttonCreator(String buttonText) {
        JButton button = new JButton(buttonText);
        
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(dimension.navigationButtonDimensions());
        button.setBackground(PortalColorPalette.PRIMARY_COLOR.getColor());
        button.setForeground(PortalColorPalette.TEXT_PRIMARY_COLOR.getColor());
        button.setFocusPainted(false);
        
        return button;
    }
    
    public void onHomepageClick(ActionListener listener) {
        homepageButton.addActionListener(listener);
    }
    public void onProfileClick(ActionListener listener) {
        profileButton.addActionListener(listener);
    }
}
