package com.practice.services.file.sorting.strategy;

import java.util.List;
import com.practice.model.FileInfo;

public interface FileSortStrategy {
    // サイズが小さい順に並び替え
    void sort(List<FileInfo> files);
}
