package ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import model.Credentials;
import ui.components.HomepageView;
import ui.components.NavigationBar;
import utils.PortalColorPalette;
import utils.PortalDimension;

public class MainPage extends JFrame {
    PortalDimension dimension = PortalDimension.INSTANCE;
    private final Credentials currentUser;
    private JPanel contentPanel;
    private CardLayout cardLayout;
    
    public MainPage(Credentials user) {
        this.currentUser = user;
        setupLayout();
        setVisible(true);
    }
    
    private void setupLayout() {
        setTitle("MotorPH - Home");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //setUndecorated(true); //Ito ang nag tatangal ng title bar
        /*setSize(
                dimension.fullscreenWidth(),
                dimension.fullscreenHeight()
        );*/
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());
        
        // Navigation Bar
        NavigationBar navigationBar = new NavigationBar();
        add(navigationBar, BorderLayout.WEST);
        
        // Cards Layout
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(PortalColorPalette.PRIMARY_COLOR.getColor());
        
        // Cards View
        contentPanel.add(new HomepageView(Integer.parseInt(currentUser.getId())), "HOMEPAGE");
        contentPanel.add(createProfileView(), "PROFILE");
        add(contentPanel, BorderLayout.CENTER);
        
        // Button Actions
        navigationBar.onHomepageClick(e -> cardLayout.show(contentPanel, "HOMEPAGE"));
        navigationBar.onProfileClick(e -> cardLayout.show(contentPanel, "PROFILE"));
    }
    
    private JPanel createHomepageView() {
        JPanel panel = new JPanel();
        panel.setBackground(PortalColorPalette.SECONDARY_COLOR.getColor());
        panel.add(new JLabel("Homepage View"));
        return panel;
    }
    
    private JPanel createProfileView() {
        JPanel panel = new JPanel();
        panel.setBackground(PortalColorPalette.PRIMARY_COLOR.getColor());
        panel.add(new JLabel("Profile View"));
        return panel;
    }
}
