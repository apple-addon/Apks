package com.apple.android.music.renderer.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVBuffer.h"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"SVBuffer"})
public class SVBuffer extends org.bytedeco.javacpp.Pointer {
    public SVBuffer(int r8, java.nio.ByteBuffer r9) {
            r7 = this;
            r7.<init>()
            int r5 = r9.limit()
            r6 = 0
            r2 = 0
            r0 = r7
            r1 = r8
            r4 = r9
            r0.allocate(r1, r2, r4, r5, r6)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint8_t"}) @org.bytedeco.javacpp.annotation.Const int r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint64_t"}) @org.bytedeco.javacpp.annotation.Const long r2, @org.bytedeco.javacpp.annotation.Cast({"const uint8_t*"}) java.nio.ByteBuffer r4, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r5, boolean r6);

    @org.bytedeco.javacpp.annotation.Cast({"uint8_t*"})
    @org.bytedeco.javacpp.annotation.Const
    public native org.bytedeco.javacpp.BytePointer buffer();

    public native long duration();

    public native int id();

    public native boolean isEOS();

    public native boolean isFull();

    public native int occupancy();

    public native boolean outputStreamChanged();

    public native int size();

    public native int state();

    public native long ts();
}
