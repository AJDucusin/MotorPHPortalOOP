package utils;

import java.awt.Dimension;
import java.awt.Toolkit;

public enum PortalDimension {
    INSTANCE;
    
    private final Dimension fullScreenSize;
    private final int fullScreenWidth;
    private final int fullScreenHeight;
    private final double goldenRatio = 0.1618;
    
    PortalDimension() {
        fullScreenSize = Toolkit.getDefaultToolkit().getScreenSize();
        fullScreenWidth = fullScreenSize.width;
        fullScreenHeight = fullScreenSize.height;
    }

    // Body Content Dimensions
    public int bodyContentPageWidth() { return (int) (fullScreenHeight * goldenRatio) -fullScreenWidth; }
    public int bodyContentPageHeight() { return fullScreenHeight; }
    public int bodyContentTextWidth() { return bodyContentPageWidth() / 8; }
    public int bodyContentTextHeight() { return bodyContentPageHeight() / 16; }

    // Profile Page Dimensions
    public int profilePictureWidth() { return bodyContentPageWidth() / 4; }
    public int profilePictureHeight() { return (bodyContentPageHeight() / 8) * 4; }
    
    // Navigation Bar Dimensions
    public Dimension navigationBarDimensions() { 
        return new Dimension(
                (int) (fullScreenHeight * goldenRatio), //width
                fullScreenHeight                        //height
        );
    }
    public Dimension navigationButtonDimensions() {
        return new Dimension(
                (int) (fullScreenHeight * goldenRatio) -10, //width
                (int) ((fullScreenHeight * goldenRatio) /4)   //height
        );
    }
    public int navigationTopSpacing() { return 40; }
    public int navigationBottomSpacing() { return 10; }
}
