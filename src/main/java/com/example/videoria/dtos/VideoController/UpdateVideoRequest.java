package com.example.videoria.dtos.VideoController;

import lombok.Data;
import lombok.ToString;

@ToString
public class UpdateVideoRequest {
    public String title;
    public String director;
    public String genre;
}
