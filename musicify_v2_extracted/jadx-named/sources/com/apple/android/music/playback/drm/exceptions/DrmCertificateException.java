package com.apple.android.music.playback.drm.exceptions;

import com.apple.mediaservices.amskit.AMSException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/playback/drm/exceptions/DrmCertificateException;", "Ljava/io/IOException;", "errorCode", "", AMSException.ErrorDescription, "", "errorCause", "", "<init>", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "getErrorCode", "()I", "getDescription", "()Ljava/lang/String;", "getErrorCause", "()Ljava/lang/Throwable;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DrmCertificateException extends IOException {
    private final String description;
    private final Throwable errorCause;
    private final int errorCode;

    public DrmCertificateException() {
        this(0, null, null, 7, null);
    }

    public final String getDescription() {
        return this.description;
    }

    public final Throwable getErrorCause() {
        return this.errorCause;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public /* synthetic */ DrmCertificateException(int i10, String str, Throwable th2, int i11, C19976g c19976g) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? null : th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrmCertificateException(int i10, String description, Throwable th2) {
        super(description, th2);
        C19981l.m26525g(description, "description");
        this.errorCode = i10;
        this.description = description;
        this.errorCause = th2;
    }
}
