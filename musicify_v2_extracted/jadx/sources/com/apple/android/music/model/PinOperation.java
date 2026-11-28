package com.apple.android.music.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface PinOperation {
    public static final int ADD = 1;
    public static final int DELETE = 3;
    public static final int INVALID = 0;
    public static final int MOVE = 2;
    public static final int UPDATE = 4;
}
