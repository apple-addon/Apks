package com.apple.android.music.model.rooms;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface MultiRoomBlock {
    public static final int BUTTON_BUTTON = 14;
    public static final int BUTTON_LINK = 13;

    @SerializedName("Default")
    public static final int DEFAULT = 5;

    @SerializedName(alternate = {"Default+Copy"}, value = "Default+ShortCopy")
    public static final int DEFAULT_COPY = 6;

    @SerializedName("Exclusive")
    public static final int EXCLUSIVE = 7;

    @SerializedName(alternate = {"Exclusive+Copy"}, value = "Exclusive+ShortCopy")
    public static final int EXCLUSIVE_COPY = 8;

    @SerializedName("Grid")
    public static final int GRID = 3;

    @SerializedName(alternate = {"Grid+Copy"}, value = "Grid+ShortCopy")
    public static final int GRID_COPY = 4;
    public static final int PAGE_DESCRIPTION = 12;
    public static final int PAGE_HEADER = 10;

    @SerializedName("SmallStack")
    public static final int SMALL_STACK = 9;

    @SerializedName("Spotlight")
    public static final int SPOTLIGHT = 1;

    @SerializedName(alternate = {"Spotlight+Copy"}, value = "Spotlight+ShortCopy")
    public static final int SPOTLIGHT_COPY = 2;
    public static final int TEXT = 15;
}
