package utils;

public enum ImageRegistry {
    DEFAULT_PROFILE_IMAGE(1, "src/main/java/image/1.jpg"),
    PROFILE_IMAGE_1(2, "src/main/java/image/2.jpg"),
    PROFILE_IMAGE_2(3, "src/main/java/image/3.jpg");
    
    private final int imageId;
    private final String imagePath;
    
    ImageRegistry(int imageId, String imagePath) {
        this.imageId = imageId;
        this.imagePath = imagePath;
    }
    
    public int getImageId() {
        return imageId;
    }
    public String getImagePath() {
        return imagePath;
    }
    public static String getImageById(int imageId) {
        ImageRegistry[] images = ImageRegistry.values();
        for (int i = 0; i < images.length; i++) {
            ImageRegistry image = images[i];
            if (image.getImageId() == imageId) {
                return image.getImagePath();
            }
        }
        return DEFAULT_PROFILE_IMAGE.getImagePath();
    }
}
