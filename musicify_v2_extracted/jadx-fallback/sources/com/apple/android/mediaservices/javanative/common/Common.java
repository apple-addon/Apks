package com.apple.android.mediaservices.javanative.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Common.h"}, link = {"mediaplatform"})
@org.bytedeco.javacpp.annotation.Namespace("mediaplatform")
public class Common {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"TimeInterval"})
    public static class TimeInterval extends org.bytedeco.javacpp.Pointer {
        public TimeInterval(double r1) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1)
                return
        }

        private native void allocate(double r1);
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public Common() {
            r0 = this;
            r0.<init>()
            return
    }
}
