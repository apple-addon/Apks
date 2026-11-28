package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RadioPlaybackQueueException extends java.lang.RuntimeException {
    public static final int ERROR_CODE_CONTENT_NOT_AVAILABLE_IN_COUNTRY_OR_REGION = 141;
    public static final int ERROR_CODE_CONTENT_RESTRICTIONS = 125;
    public static final int ERROR_CODE_SUBSCRIPTION_REQUIRED = 140;
    private int errorCode;
    private final com.apple.android.music.model.RadioStation radioStation;

    public RadioPlaybackQueueException(int r2, com.apple.android.music.model.RadioStation r3) {
            r1 = this;
            java.lang.String r0 = "Error playing radio: "
            java.lang.String r0 = F9.c.a(r2, r0)
            r1.<init>(r0)
            r1.errorCode = r2
            r1.radioStation = r3
            return
    }

    public int getErrorCode() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }

    public com.apple.android.music.model.RadioStation getRadioStation() {
            r0 = this;
            com.apple.android.music.model.RadioStation r0 = r0.radioStation
            return r0
    }
}
