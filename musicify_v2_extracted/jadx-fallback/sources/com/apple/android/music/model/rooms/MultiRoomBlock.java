package com.apple.android.music.model.rooms;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
public @interface MultiRoomBlock {
    public static final int BUTTON_BUTTON = 14;
    public static final int BUTTON_LINK = 13;

    @com.google.gson.annotations.SerializedName("Default")
    public static final int DEFAULT = 5;

    @com.google.gson.annotations.SerializedName(alternate = {"Default+Copy"}, value = "Default+ShortCopy")
    public static final int DEFAULT_COPY = 6;

    @com.google.gson.annotations.SerializedName("Exclusive")
    public static final int EXCLUSIVE = 7;

    @com.google.gson.annotations.SerializedName(alternate = {"Exclusive+Copy"}, value = "Exclusive+ShortCopy")
    public static final int EXCLUSIVE_COPY = 8;

    @com.google.gson.annotations.SerializedName("Grid")
    public static final int GRID = 3;

    @com.google.gson.annotations.SerializedName(alternate = {"Grid+Copy"}, value = "Grid+ShortCopy")
    public static final int GRID_COPY = 4;
    public static final int PAGE_DESCRIPTION = 12;
    public static final int PAGE_HEADER = 10;

    @com.google.gson.annotations.SerializedName("SmallStack")
    public static final int SMALL_STACK = 9;

    @com.google.gson.annotations.SerializedName("Spotlight")
    public static final int SPOTLIGHT = 1;

    @com.google.gson.annotations.SerializedName(alternate = {"Spotlight+Copy"}, value = "Spotlight+ShortCopy")
    public static final int SPOTLIGHT_COPY = 2;
    public static final int TEXT = 15;
}
