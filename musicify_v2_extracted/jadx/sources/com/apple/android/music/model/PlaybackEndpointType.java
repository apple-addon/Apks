package com.apple.android.music.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface PlaybackEndpointType {
    public static final int MATCH = 2;
    public static final int PURCHASE = 1;
    public static final int SUBSCRIPTION = 3;
    public static final int UNKNOWN = 0;
}
