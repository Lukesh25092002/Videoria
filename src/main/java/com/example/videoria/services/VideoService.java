package com.example.videoria.services;

import com.example.videoria.dtos.VideoController.CreateVideoRequest;
import com.example.videoria.dtos.VideoController.UpdateVideoRequest;
import com.example.videoria.exceptions.VideoNotFoundException;
import com.example.videoria.models.Video;
import com.example.videoria.repositories.VideoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoService {
    private final VideoRepository videoRepository;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    public Video createVideo(CreateVideoRequest dto) {
        Video video = new Video(dto.title, dto.director, dto.genre);
        return videoRepository.save(video);
    }

    public List<Video> fetchAllVideos() {
        return videoRepository.findAll();
    }

    public Video fetchVideo(Long videoId) {
        return videoRepository.findById(videoId).orElseThrow(() -> new VideoNotFoundException("User not found: " + videoId));
    }


    public Video updateVideo(Long videoId, UpdateVideoRequest dto) {
        Video video = videoRepository.findById(videoId).orElseThrow(() -> new VideoNotFoundException("User not found: " + videoId));
        video.setTitle(dto.title);
        video.setDirector(dto.director);
        video.setGenre(dto.genre);

        return videoRepository.save(video);
    }

    public void deleteVideo(Long videoId) {
        videoRepository.deleteById(videoId);
    }
}
