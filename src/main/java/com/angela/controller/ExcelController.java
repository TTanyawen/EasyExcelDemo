package com.angela.controller;

import com.alibaba.excel.EasyExcel;
import com.angela.entity.UserData;
import com.angela.listener.UserDataListener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/excel")
public class ExcelController {

    @PostMapping("/upload")
    public List<UserData> uploadExcel(@RequestParam("file") MultipartFile file) throws IOException {
        UserDataListener listener = new UserDataListener();
        EasyExcel.read(file.getInputStream(), UserData.class, listener).sheet().doRead();
        log.info("读取数据完成, 行数:{}",listener.getRowCount());
        return listener.getList();
    }
}
