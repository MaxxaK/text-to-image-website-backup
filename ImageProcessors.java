package com.example.renderer.core;

//import java.awt.*;
import java.awt.Color;
import java.awt.image.BufferedImage;

public class ImageProcessors {
    public static BufferedImage convertGray(BufferedImage img){
        // BufferedImage grayscale = new BufferedImage(img.getWidth(), img.getHeight(), BufferedImage.TYPE_BYTE_GRAY);

        // Graphics g = grayscale.getGraphics();
        // g.drawImage(img, 0, 0, null);
        // g.dispose();

        // return grayscale;

        int width = img.getWidth();
        int height = img.getHeight();
        BufferedImage grayscale = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_GRAY);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = img.getRGB(x, y);
                int r = (rgb >> 16) & 0xFF;
                int g = (rgb >> 8) & 0xFF;
                int b = rgb & 0xFF;
                int grayLevel = (int)(0.299 * r + 0.587 * g + 0.114 * b); //luminance formula
                int grayRGB = (grayLevel << 16) | (grayLevel << 8) | grayLevel;
                grayscale.setRGB(x, y, grayRGB);
            }
        }
        return grayscale;
    }

    public static double getAvgBrightness(BufferedImage image, int startX, int startY, int blockSize){
        int endX = Math.min(startX + blockSize, image.getWidth());
        int endY = Math.min(startY + blockSize, image.getHeight());
        long sum = 0;
        int count = 0;

        for(int y = startY; y < endY; ++y){
            for(int x = startX; x < endX; ++x){
                int rgb = image.getRGB(x, y) & 0xFF;
                sum += rgb;
                ++count;
            }
        }
        return (double) sum / count;
    }

    public static Color getAvgColor(BufferedImage image, int x, int y, int blockSize){
        int width = image.getWidth();
        int height = image.getHeight();

        long sumR = 0, sumG = 0, sumB = 0;
        int count = 0;

        for (int i = x; i < x + blockSize && i < width; i++) {
            for (int j = y; j < y + blockSize && j < height; j++) {
                int rgb = image.getRGB(i, j);
                Color c = new Color(rgb);
                sumR += c.getRed();
                sumG += c.getGreen();
                sumB += c.getBlue();
                count++;
            }
        }
        if (count == 0) return Color.WHITE; // fallback
        return new Color((int)(sumR / count), (int)(sumG / count), (int)(sumB / count));
    }
}
