package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVError.h"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"SVError"})
public class SVError extends org.bytedeco.javacpp.Pointer {
    public SVError() {
            r0 = this;
            r0.<init>()
            return
    }

    public native int componentErrorCode();

    @org.bytedeco.javacpp.annotation.Cast({"int32_t"})
    public native int errorCode();

    @org.bytedeco.javacpp.annotation.StdString
    public native java.lang.String errorDescription();
}
