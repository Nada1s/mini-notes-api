package com.nada.mini_notes_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateNoteRequest {

    @NotBlank(message = "title is required")
    @Size(max = 80, message = "title must be <= 80 characters")
    private String title;

    @Size(max = 500, message = "content must be <= 500 characters")
    private String content;

    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public String getContent(){
        return content;
    }

    public void setContent(String content){
        this.content = content;
    }
}
