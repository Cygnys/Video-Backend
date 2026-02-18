package com.myapp.repo.service;

import com.myapp.entity.Video;
import com.myapp.pojo.VideoReq;
import com.myapp.pojo.VideoResponse;
import java.util.List;

public interface VideoService {

    Video uploadVideo(VideoReq video);

    List<VideoResponse> getAllVideo();

    VideoResponse getVideoById(Integer id);

    List<VideoResponse> findvideoByCategores(Integer categoryId);

    Integer deleteVideo(Integer id);

    Integer editVideo(VideoReq video, Integer id);

    Video likeVideo(Integer id);

    Video disLikeVideo(Integer id);

    List<VideoResponse> fetchAllVideoBasedOnTitle(String title);

}
