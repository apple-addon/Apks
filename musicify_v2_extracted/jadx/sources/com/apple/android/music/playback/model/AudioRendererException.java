package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioRendererException extends Exception {
    private final int componentErrorCode;
    private final int errorCode;

    public AudioRendererException(String str, int i10, int i11) {
        super(str);
        this.errorCode = i10;
        this.componentErrorCode = i11;
    }

    public int getComponentErrorCode() {
        return this.componentErrorCode;
    }

    public int getErrorCode() {
        return this.errorCode;
    }
}
