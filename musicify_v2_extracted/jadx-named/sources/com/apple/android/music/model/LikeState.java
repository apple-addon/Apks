package com.apple.android.music.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface LikeState {
    public static final int DISLIKED = 3;
    public static final int LIKED = 2;
    public static final int NONE = 1;
    public static final int UNKNOWN = 0;
}
