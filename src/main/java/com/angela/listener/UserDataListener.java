package com.angela.listener;


import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.angela.entity.UserData;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class UserDataListener extends AnalysisEventListener<UserData> {

    private List<UserData> list = new ArrayList<>();

    @Getter
    private int rowCount=0;
    @Override
    public void invoke(UserData data, AnalysisContext context) {
        // 每读取一行会调用一次
        rowCount++;
        list.add(data);
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        // 全部读取完成后的处理
        System.out.println("Excel 解析完成，总共 " + list.size() + " 行");
    }

    public List<UserData> getList() {
        return list;
    }
}