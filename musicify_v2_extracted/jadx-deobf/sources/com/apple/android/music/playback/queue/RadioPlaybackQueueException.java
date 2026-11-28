package com.apple.android.music.playback.queue;

import com.apple.android.music.model.RadioStation;
import p118F9.C1357c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RadioPlaybackQueueException extends RuntimeException {
    public static final int ERROR_CODE_CONTENT_NOT_AVAILABLE_IN_COUNTRY_OR_REGION = 141;
    public static final int ERROR_CODE_CONTENT_RESTRICTIONS = 125;
    public static final int ERROR_CODE_SUBSCRIPTION_REQUIRED = 140;
    private int errorCode;
    private final RadioStation radioStation;

    public RadioPlaybackQueueException(int i10, RadioStation radioStation) {
        super(C1357c.m2282a(i10, "Error playing radio: "));
        this.errorCode = i10;
        this.radioStation = radioStation;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public RadioStation getRadioStation() {
        return this.radioStation;
    }
}
