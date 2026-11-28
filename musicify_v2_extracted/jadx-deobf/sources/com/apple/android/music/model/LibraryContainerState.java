package com.apple.android.music.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface LibraryContainerState {
    public static final int COMPLETE = 3;
    public static final int NONE = 1;
    public static final int PARTIAL = 2;
    public static final int UNKNOWN = 0;
}
