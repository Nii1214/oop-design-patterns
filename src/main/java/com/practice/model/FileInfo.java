package com.practice.model;

import java.nio.file.Path;

public record FileInfo(String name, long size, Path path) {

}