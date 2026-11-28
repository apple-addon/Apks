package com.apple.android.music.playback.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface InsertionNotificationMode {
    public static final int NOTIFY_ALL = 2;
    public static final int NOTIFY_NONE = 0;
    public static final int NOTIFY_QUEUE_UPDATED = 1;
}
