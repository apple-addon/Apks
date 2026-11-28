package com.apple.android.music.playback.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface UserSubscriptionStatus {
    public static final int DISABLED = 0;
    public static final int ENABLED = 1;
    public static final int UNLINKED = 2;
}
