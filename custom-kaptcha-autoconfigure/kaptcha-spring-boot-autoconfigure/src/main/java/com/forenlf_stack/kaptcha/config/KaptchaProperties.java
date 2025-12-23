package com.forenlf_stack.kaptcha.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "kaptcha")
public class KaptchaProperties {

    private int imageWidth = 100;
    private int imageHeigth = 40;
    private int textproducerFontSize = 32;
    private String textproducerFontColor = "0,0,0";
    private String textproducerCharString = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYAZ";
    private int textproducerCharLength = 4;
    private String noiseImpl = "com.google.code.kaptcha.impl.NoNoise";

    public int getImageWidth() {
        return imageWidth;
    }

    public void setImageWidth(int imageWidth) {
        this.imageWidth = imageWidth;
    }

    public int getImageHeigth() {
        return imageHeigth;
    }

    public void setImageHeigth(int imageHeigth) {
        this.imageHeigth = imageHeigth;
    }

    public int getTextproducerFontSize() {
        return textproducerFontSize;
    }

    public void setTextproducerFontSize(int textproducerFontSize) {
        this.textproducerFontSize = textproducerFontSize;
    }

    public String getTextproducerFontColor() {
        return textproducerFontColor;
    }

    public void setTextproducerFontColor(String textproducerFontColor) {
        this.textproducerFontColor = textproducerFontColor;
    }

    public String getTextproducerCharString() {
        return textproducerCharString;
    }

    public void setTextproducerCharString(String textproducerCharString) {
        this.textproducerCharString = textproducerCharString;
    }

    public int getTextproducerCharLength() {
        return textproducerCharLength;
    }

    public void setTextproducerCharLength(int textproducerCharLength) {
        this.textproducerCharLength = textproducerCharLength;
    }

    public String getNoiseImpl() {
        return noiseImpl;
    }

    public void setNoiseImpl(String noiseImpl) {
        this.noiseImpl = noiseImpl;
    }
}