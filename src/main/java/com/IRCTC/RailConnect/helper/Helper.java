package com.IRCTC.RailConnect.helper;

import java.util.UUID;

public class Helper {
    public static String getFilePathName(String folder, String originalFileName) {
        if (originalFileName == null){
            originalFileName = UUID.randomUUID().toString() + ".jpg";
        }
        return folder + "/" + System.currentTimeMillis() + "_" + originalFileName.replaceAll(" ", "_");
    }
}
