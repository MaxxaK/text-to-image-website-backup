package com.example.renderer.service;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import javax.imageio.ImageIO;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.renderer.core.CharImageRender;
import com.example.renderer.core.ImageProcessors;
import com.example.renderer.core.ImageRenderer;
import com.example.renderer.core.TextImageRender;
import com.example.renderer.core.TextLoader;
import com.example.renderer.model.ColorMode;
import com.example.renderer.model.RenderMode;

@Service
public class RenderService {

    //private final TextImageRender renderer = new TextImageRender();

    public byte[] render(MultipartFile file, String text, RenderMode renderMode, ColorMode colorMode) {
        try {
            BufferedImage input = ImageIO.read(file.getInputStream());
            if (input == null) {
                throw new IllegalArgumentException("Uploaded file is not a valid image");
            }

            BufferedImage sourceImage =
                (colorMode == ColorMode.COLOR)
                    ? input
                    : ImageProcessors.convertGray(input);

            if (text == null || text.isBlank()) {
                throw new IllegalArgumentException("Text must not be empty");
            }

            List<String> tokens = switch (renderMode) {
                case BY_WORD -> TextLoader.byWord(text);
                case BY_CHARACTER -> TextLoader.byCharacter(text);
            };

            //ImageRenderer renderer;
            //List<String> words = new ArrayList<>();
            //BufferedImage grayImage = ImageProcessors.convertGray(input);

            ImageRenderer renderer = switch (renderMode) {
                case BY_WORD -> new TextImageRender(sourceImage, tokens, 22);
                case BY_CHARACTER -> new CharImageRender(sourceImage, tokens, 14);
            };

            /*
            ImageRenderer renderer = switch(renderMode){
                case BY_WORD -> new TextImageRender(
                    input,
                    text.lines().toList(),
                    22
                );
                case BY_CHARACTER -> new CharImageRender(
                    input,
                    TextLoader.loadInputTextAsChar(text),
                    14
                );
            };
            */

            //final TextImageRender renderer = new TextImageRender(input, text.lines().toList());
            BufferedImage output = renderer.render();

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(output, "png", baos);

            return baos.toByteArray();

        } catch (IOException e) {
            throw new RuntimeException("Failed to process image", e);
        }
    }
}

