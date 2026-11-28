package com.apple.android.mediaservices.javanative.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AndroidMediaServices.h"}, link = {"androidmediaservices"})
@org.bytedeco.javacpp.annotation.Namespace("std")
public class StdErrorCondition {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"error_condition"})
    public static class StdErrorConditionNative extends org.bytedeco.javacpp.Pointer {
        public StdErrorConditionNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public native void allocate();

        public java.lang.String getMessage() {
                r0 = this;
                int r0 = r0.getValue()
                java.lang.String r0 = java.lang.String.valueOf(r0)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"value"})
        public native int getValue();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"shared_ptr<std::error_condition>"})
    public static class StdErrorConditionPtr extends org.bytedeco.javacpp.Pointer {
        public StdErrorConditionPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.mediaservices.javanative.common.StdErrorCondition.StdErrorConditionNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public StdErrorCondition() {
            r0 = this;
            r0.<init>()
            return
    }
}
