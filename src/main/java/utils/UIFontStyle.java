package utils;

import java.awt.Font;

public enum UIFontStyle {
    HEADER(new Font("Sans Serif", Font.BOLD, 20)),
    MAIN(new Font("Sans Serif", Font.PLAIN, 16)),
    SECONDARY(new Font("Sans Serif", Font.PLAIN, 14));
    
    //Ito ang variable na magho-hold ng mga values ng font.
    private final Font font;
    
    //Ito ang constructor ng enum class na ito.
    UIFontStyle(Font font) {
        this.font = font;
    }
    
    //Ito ang getter method, para ma-retrieve ang mga fonts.
    public Font getFont() {
        return font;
    }
}