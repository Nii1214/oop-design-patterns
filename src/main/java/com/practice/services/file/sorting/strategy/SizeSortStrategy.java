package com.practice.services.file.sorting.strategy;

import java.util.Comparator;
import java.util.List;

import com.practice.model.FileInfo;

public class SizeSortStrategy implements FileSortStrategy {
    @Override
    public void sort(List<FileInfo> files) {
        files.sort(Comparator.comparingLong(FileInfo::size));
    }
}
