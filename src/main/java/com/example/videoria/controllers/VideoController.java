package com.example.videoria.controllers;

import com.example.videoria.dtos.VideoController.CreateVideoRequest;
import com.example.videoria.dtos.VideoController.UpdateVideoRequest;
import com.example.videoria.exceptions.UserNotFoundException;
import com.example.videoria.exceptions.VideoNotFoundException;
import com.example.videoria.models.Video;
import com.example.videoria.services.VideoService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/videos")
@EnableMethodSecurity(prePostEnabled = true)
public class VideoController {
    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @PostMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Video> createVideo(@RequestBody CreateVideoRequest dto) {

        Video video = videoService.createVideo(dto);
        System.out.println(video);
        return new ResponseEntity<>(video, HttpStatus.CREATED);
    }

    @GetMapping("")
    public List<Video> fetchAllVideos() {
        return videoService.fetchAllVideos();
    }

    @GetMapping("/{videoId}")
    public ResponseEntity<Video> fetchVideo(@PathVariable Long videoId) {
        Video video = videoService.fetchVideo(videoId);
        return new ResponseEntity<>(video, HttpStatus.OK);
    }

    @PutMapping("/{videoId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Video> updateVideo(@PathVariable Long videoId, @RequestBody UpdateVideoRequest dto) {
        Video video = videoService.updateVideo(videoId, dto);
        return new ResponseEntity<>(video, HttpStatus.OK);
    }

    @DeleteMapping("/{videoId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteVideo(@PathVariable Long videoId) {
        videoService.deleteVideo(videoId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(VideoNotFoundException.class)
    public String handleVideoNotFound(VideoNotFoundException ex) {
        return ex.getMessage();
    }
}
