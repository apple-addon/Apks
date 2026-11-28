package com.apple.android.music.playback.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface MediaAssetEndpointType {
    public static final int ENDPOINT_TYPE_MATCH = 2;
    public static final int ENDPOINT_TYPE_PURCHASE = 1;
    public static final int ENDPOINT_TYPE_SUBSCRIPTION = 3;
    public static final int ENDPOINT_TYPE_UNKNOWN = 0;
}
