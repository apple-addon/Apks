package com.apple.android.music.playback.queue.radio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LiveRadioConstants {
    public static java.lang.String AMR_4 = "ra.1740613859";
    public static java.lang.String AMR_5 = "ra.1740613864";
    public static java.lang.String AMR_6 = "ra.1740614260";
    public static java.lang.String APPLE_MUSIC_1_STATION_ID = "ra.978194965";
    public static java.lang.String APPLE_MUSIC_COUNTRY_STATION_ID = "ra.1498157166";
    public static java.lang.String APPLE_MUSIC_HITS_STATION_ID = "ra.1498155548";
    public static java.lang.String APPLE_MUSIC_WIDEVINE_DRM = "widevine";

    public LiveRadioConstants() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean isAppleMusicLiveRadio(java.lang.String r1) {
            java.lang.String r0 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.APPLE_MUSIC_1_STATION_ID
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L33
            java.lang.String r0 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.APPLE_MUSIC_COUNTRY_STATION_ID
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L33
            java.lang.String r0 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.APPLE_MUSIC_HITS_STATION_ID
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L33
            java.lang.String r0 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.AMR_4
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L33
            java.lang.String r0 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.AMR_5
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L33
            java.lang.String r0 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.AMR_6
            boolean r1 = r0.equalsIgnoreCase(r1)
            if (r1 == 0) goto L31
            goto L33
        L31:
            r1 = 0
            return r1
        L33:
            r1 = 1
            return r1
    }
}
