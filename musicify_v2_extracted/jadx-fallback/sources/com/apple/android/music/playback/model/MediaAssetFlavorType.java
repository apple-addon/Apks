package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
public @interface MediaAssetFlavorType {
    public static final java.lang.String[] AUDIO_FLAVORS_SORTED = null;
    public static final java.lang.String FLAVOR_TYPE_AUDIO_HIGH_BITRATE = "HQ";
    public static final java.lang.String FLAVOR_TYPE_AUDIO_HIGH_BITRATE_LIGHTWEIGHT = "LWHQ";
    public static final java.lang.String FLAVOR_TYPE_AUDIO_HLS = "HLS";
    public static final java.lang.String FLAVOR_TYPE_AUDIO_LOW_BITRATE = "LW";
    public static final java.lang.String FLAVOR_TYPE_AUDIO_ULTRA_LOW_BITRATE = "SLW";
    public static final java.lang.String FLAVOR_TYPE_VIDEO_1080P = "1080p";
    public static final java.lang.String FLAVOR_TYPE_VIDEO_480P = "480p";
    public static final java.lang.String FLAVOR_TYPE_VIDEO_720P = "720p";
    public static final java.lang.String FLAVOR_TYPE_VIDEO_HD_MUSIC_VIDEO = "hdmv";
    public static final java.lang.String FLAVOR_TYPE_VIDEO_SD_MUSIC_VIDEO = "sdmv";
    public static final java.lang.String[] VIDEO_FLAVORS_SORTED = null;

    static {
            java.lang.String r0 = "LW"
            java.lang.String r1 = "SLW"
            java.lang.String r2 = "HLS"
            java.lang.String r3 = "HQ"
            java.lang.String r4 = "LWHQ"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r4, r0, r1}
            com.apple.android.music.playback.model.MediaAssetFlavorType.AUDIO_FLAVORS_SORTED = r0
            java.lang.String r0 = "480p"
            java.lang.String r1 = "sdmv"
            java.lang.String r2 = "1080p"
            java.lang.String r3 = "720p"
            java.lang.String r4 = "hdmv"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r4, r0, r1}
            com.apple.android.music.playback.model.MediaAssetFlavorType.VIDEO_FLAVORS_SORTED = r0
            return
    }
}
