package com.it.bigevent.controller;

import com.it.bigevent.dom.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
public class FileUploadController {

    @PostMapping("/upload")
    public Result<String> uploadFile(MultipartFile file) throws IOException {
//        把文件存储正在本地磁盘上，并返回存储的路径
        String originalFilename = file.getOriginalFilename(); // 获取文件名
//        保证文件名唯一
        String filename = UUID.randomUUID().toString() + originalFilename.substring(originalFilename.lastIndexOf("."));
        file.transferTo(new File("E:\\IDEA\\code\\big-event\\src\\main\\resources\\static\\imgs\\" + filename)); //        将文件存储到本地磁盘上

//        return Result.success("http://localhost:8080/files/" + filename);

        return Result.success("http://localhost:8080/imgs/"+filename);
    }
}
