package com.practice;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import com.practice.model.FileInfo;
import com.practice.repositories.FileRepository;
import com.practice.services.file.sorting.strategy.FileSortStrategy;
import com.practice.services.file.sorting.strategy.SizeSortStrategy;

public class Main {
    public static void main(String[] args) {
        // 1. プログラムが「今どこにいる」と思っているか確認
        String currentPath = new File(".").getAbsolutePath();
        System.out.println("--- デバッグ情報 ---");
        System.out.println("現在の実行パス: " + currentPath);

        // 2. 指定したフォルダが「存在」するか確認
        File testDir = new File("test_files");
        System.out.println("test_filesフォルダは存在するか？: " + testDir.exists());

        // 3. もし存在していたら、中身が見えるか確認
        if (testDir.exists()) {
            String[] files = testDir.list();
            System.out.println("中身の数: " + (files != null ? files.length : 0));
            System.out.println("ファイル一覧: " + Arrays.toString(files));
        }
        System.out.println("------------------\n");

        FileRepository repo = new FileRepository();
        List<FileInfo> files = repo.getFilesFromDir("test_files");

        if (files.isEmpty()) {
            System.out.println("ファイルが見つかりません。");
        }

        System.out.println("実行したい処理を選んでください。");
        System.out.println("1:サイズ順ソート(SizeSortStrategy)");
        System.out.println("2:実装予定");
        System.out.print("選択 > ");

        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        FileSortStrategy strategy;
        switch (input) {
            case "1":
                strategy = new SizeSortStrategy();
                break;
            default:
                System.out.println("無効な選択です。デフォルトでサイズ順を適用します。");
                strategy = new SizeSortStrategy();
                break;
        }

        System.out.println(strategy.getClass().getSimpleName() + "を実行します...");
        strategy.sort(files);

        files.forEach(f -> System.out.println(
                String.format("%-20s : %10d bytes", f.name(), f.size())));
        scanner.close();
    }
}