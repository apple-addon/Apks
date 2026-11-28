package com.apple.android.music.playback.model;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/playback/model/HTTPErrorException;", "Ljava/io/IOException;", "msg", "", "httpStatus", "", "<init>", "(Ljava/lang/String;I)V", "getHttpStatus", "()I", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class HTTPErrorException extends IOException {
    private final int httpStatus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HTTPErrorException(String msg, int i10) {
        super(msg);
        C19981l.m26525g(msg, "msg");
        this.httpStatus = i10;
    }

    public final int getHttpStatus() {
        return this.httpStatus;
    }
}
