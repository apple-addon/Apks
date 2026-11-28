package com.apple.android.music.ttml.javanative.model;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"Lyrics/model/LyricsTiming.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class LyricsTiming extends Pointer {
    public LyricsTiming(int i10, int i11) {
        allocate(i10, i11);
    }

    private native void allocate(int i10, int i11);

    @StdString
    public native String getAgent();

    public native int getBegin();

    public native int getDuration();

    public native int getEnd();
}
