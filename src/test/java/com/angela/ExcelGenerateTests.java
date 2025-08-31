package com.angela;


import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.util.ListUtils;
import com.github.javafaker.Faker;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;

@Slf4j
public final class ExcelGenerateTests {


    private final int writeNum = 5000;
    private final Faker faker = new Faker(Locale.CHINA);
    private final String excelPath = Paths.get("").toAbsolutePath() + "/src/main/resources/gendata";

    @Test
    public void testExcelGenerate() {
        if (!FileUtil.exist(excelPath)) {
            FileUtil.mkdir(excelPath);
        }
        String fileName = excelPath + "/gen-data.xlsx";
        EasyExcel.write(fileName, ExcelGenerateDemoData.class).sheet("user-list").doWrite(data());
        log.info("生成数据成功，文件路径：{}", fileName);
    }

    private List<ExcelGenerateDemoData> data() {
        List<ExcelGenerateDemoData> list = ListUtils.newArrayList();
        for (int i = 0; i < writeNum; i++) {
            ExcelGenerateDemoData data = ExcelGenerateDemoData.builder()
                    .name(faker.name().fullName())                  // 随机姓名
                    .age(faker.number().numberBetween(18, 60))      // 随机年龄 18-60
                    .phone(faker.phoneNumber().cellPhone())         // 随机手机号
                    .build();
            list.add(data);
        }
        return list;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    static class ExcelGenerateDemoData {

        @ExcelProperty("name")
        private String name;

        @ExcelProperty("age")
        private Integer age;

        @ExcelProperty("phone")
        private String phone;
    }
}