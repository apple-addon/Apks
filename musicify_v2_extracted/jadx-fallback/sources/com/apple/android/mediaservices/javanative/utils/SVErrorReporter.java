package com.apple.android.mediaservices.javanative.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVErrorReporter.h"})
@org.bytedeco.javacpp.annotation.Namespace("androidmediaservices")
public class SVErrorReporter {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVErrorReporter"})
    public static class SVErrorReporterNative extends org.bytedeco.javacpp.Pointer {
        public SVErrorReporterNative() {
                r0 = this;
                r0.<init>()
                return
        }

        public native void logError(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native void setErrorReporterCallback(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.callback.ErrorReporterCallback r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<androidmediaservices::SVErrorReporter>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVErrorReporterPtr extends org.bytedeco.javacpp.Pointer {
        public SVErrorReporterPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.mediaservices.javanative.utils.SVErrorReporter.SVErrorReporterNative get();
    }

    public SVErrorReporter() {
            r0 = this;
            r0.<init>()
            return
    }
}
