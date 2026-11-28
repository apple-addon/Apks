package com.apple.android.medialibrary.javanative.medialibrary.query.params;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVQueryRange.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"SVQueryRange"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVQueryRange extends org.bytedeco.javacpp.Pointer {
    public SVQueryRange(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1, r2)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r2);
}
