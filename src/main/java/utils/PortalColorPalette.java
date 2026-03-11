package utils;

import java.awt.Color;

public enum PortalColorPalette {
    PRIMARY_COLOR(0x12202b),
    SECONDARY_COLOR(0x192734),
    ACCENT_COLOR(0x22303c),
    TEXT_PRIMARY_COLOR(0xffffff),
    TEXT_SECONDARY_COLOR(0x8899a6),
    INPUT_TEXT_COLOR(0x28231d);
    
    private final Color color;
    
    PortalColorPalette(int hex) {
    this.color = new Color(hex);
    }
    
    public Color getColor() {
        return color;
    }
}