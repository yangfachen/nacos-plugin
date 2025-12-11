package com.alibaba.nacos.plugin.datasource.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.FormatStyle;

/**
 * @author LR
 * @version 1.0
 * @date 2023/8/4 11:01
 */
public class DateUtil {

    private static final DateTimeFormatter SIMPLE_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 获取安全系统时间  格式   yyyy-MM-dd HH:mm:ss
     * @return String 当前系统时间
     */
    public static String getCurrentTimeStr() {
        LocalDateTime localDateTime = LocalDateTime.now();
        return localDateTime.format(SIMPLE_DATE_FORMAT);
    }



}
