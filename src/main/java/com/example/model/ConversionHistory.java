package com.example.model;

public class ConversionHistory {

    private final String date;
    private final String typeBefore;
    private final String typeAfter;
    private String outputContent;


    public ConversionHistory(String date, String typeBefore, String typeAfter, String outputContent) {
    this.date = date;
    this.typeBefore = typeBefore;
    this.typeAfter = typeAfter;
    this.outputContent = outputContent;
    }   

    public String getDate() {
        return date;
    }

    public String getTypeBefore() {
    return typeBefore;
    }

    public String getTypeAfter() {
    return typeAfter;
    }
    
    public String getOutputContent() {
    return outputContent;
    }

}
