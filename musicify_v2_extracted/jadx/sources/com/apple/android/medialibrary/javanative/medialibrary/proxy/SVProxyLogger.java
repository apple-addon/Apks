package com.apple.android.medialibrary.javanative.medialibrary.proxy;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVProxyLogger.h"}, link = {"androidappmusic"})
@Namespace("")
public class SVProxyLogger {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVProxyLogger"})
    public static class SVProxyLoggerNative extends Pointer {
        public static native void setLoggerEnabled(boolean z10);
    }
}
