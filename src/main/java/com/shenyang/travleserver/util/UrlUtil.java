package com.shenyang.travleserver.util;

public class UrlUtil {
    public static final String AvatarPart1 = "http://139.199.70.159:8099";

    public static String fillUrl(String url) {
        if (url == null || url.isEmpty()) {
            return "";
        }

        return AvatarPart1 + url;
    }
}
