package com.apple.android.mediaservices.javanative.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVErrorReporterFactory.hpp"})
@org.bytedeco.javacpp.annotation.Name({"SVErrorReporterFactory"})
@org.bytedeco.javacpp.annotation.Namespace("androidmediaservices")
public class SVErrorReporterFactory extends org.bytedeco.javacpp.Pointer {
    public SVErrorReporterFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.android.mediaservices.javanative.utils.SVErrorReporter.SVErrorReporterPtr create(@org.bytedeco.javacpp.annotation.Cast({"androidmediaservices::SVErrorReporterFactory::SVErrorReporterType"}) int r0);
}
