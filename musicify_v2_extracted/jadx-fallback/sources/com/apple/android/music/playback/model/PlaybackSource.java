package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
public @interface PlaybackSource {
    public static final java.lang.String CACHED = "cached";
    public static final java.lang.String CACHE_WITH_MINISINF = "cached-mini-sinf";
    public static final java.lang.String DOWNLOADED = "downloaded";
    public static final java.lang.String HLS_PROGRESSIVE_DOWNLOAD = "hls-progressive-download";
    public static final java.lang.String HLS_STREAMING = "hls-streaming";
    public static final java.lang.String M3U_STREAMING = "m3u-streaming";
    public static final java.lang.String PLS_STREAMING = "pls-streaming";
    public static final java.lang.String PROGRESSIVE_DOWNLOAD = "progressive-download";
    public static final java.lang.String PROGRESSIVE_DOWNLOAD_WITH_MINISINF = "progressive-download-mini-sinf";
    public static final java.lang.String UNKNOWN = "unknown";
    public static final java.lang.String URL_STREAMING = "url-streaming";
}
