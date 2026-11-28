package com.apple.android.medialibrary.javanative.medialibrary.proxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVProxyLogger.h"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVProxyLogger {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVProxyLogger"})
    public static class SVProxyLoggerNative extends org.bytedeco.javacpp.Pointer {
        public SVProxyLoggerNative() {
                r0 = this;
                r0.<init>()
                return
        }

        public static native void setLoggerEnabled(boolean r0);
    }

    public SVProxyLogger() {
            r0 = this;
            r0.<init>()
            return
    }
}
