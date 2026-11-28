package com.apple.android.mediaservices.javanative.utils;

import com.apple.android.mediaservices.javanative.callback.ErrorReporterCallback;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVErrorReporter.h"})
@Namespace("androidmediaservices")
public class SVErrorReporter {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVErrorReporter"})
    public static class SVErrorReporterNative extends Pointer {
        public native void logError(@StdString String str);

        public native void setErrorReporterCallback(@ByVal ErrorReporterCallback errorReporterCallback);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<androidmediaservices::SVErrorReporter>"})
    @Namespace("")
    public static class SVErrorReporterPtr extends Pointer {
        public native SVErrorReporterNative get();
    }
}
