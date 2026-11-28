package com.apple.android.music.ttml.javanative.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Lyrics/model/LyricsTiming.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class LyricsTiming extends org.bytedeco.javacpp.Pointer {
    public LyricsTiming(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1, r2)
            return
    }

    private native void allocate(int r1, int r2);

    @org.bytedeco.javacpp.annotation.StdString
    public native java.lang.String getAgent();

    public native int getBegin();

    public native int getDuration();

    public native int getEnd();
}
