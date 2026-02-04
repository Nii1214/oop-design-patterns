package com.practice.repositories;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.practice.model.FileInfo;

public class FileRepository {
    public List<FileInfo> getFilesFromDir(String dirPath) {
        List<FileInfo> list = new ArrayList<>();
        File dir = new File(dirPath);

        // デバッグ用ログ
        System.out.println("Repository: " + dir.getAbsolutePath() + " を読み込み中...");

        File[] files = dir.listFiles();

        if (files != null) {
            // 隠しファイルを除外するためのチェック
            for (File f : files) {
                if (f.isFile()) {
                    list.add(new FileInfo(f.getName(), f.length(), f.toPath()));
                }
            }
        }
        return list;
    }

}
