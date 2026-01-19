package com.example.videoria.dtos.VideoController;

import lombok.ToString;

@ToString
public class CreateVideoRequest {
    public String title;
    public String director;
    public String genre;
}
