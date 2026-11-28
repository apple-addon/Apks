package com.apple.android.music.ttml.javanative.model;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"Lyrics/model/LyricsLine.hpp"}, link = {"androidappmusic"})
@Name({"std::vector<LyricsLine::Ptr>"})
@Namespace("")
public class LyricsLineVector extends Pointer {
    public LyricsLineVector(LyricsLine.LyricsLinePtr... lyricsLinePtrArr) {
        this();
        put(lyricsLinePtrArr);
    }

    private native void allocate();

    @ByVal
    @Name({"operator[]"})
    public native LyricsLine.LyricsLinePtr get(@Cast({"size_t"}) long j10);

    @Name({"empty"})
    public native boolean isEmpty();

    @Name({"push_back"})
    public native void pushBack(@ByRef @Const LyricsLine.LyricsLinePtr lyricsLinePtr);

    public LyricsLineVector put(LyricsLine.LyricsLinePtr... lyricsLinePtrArr) {
        for (LyricsLine.LyricsLinePtr lyricsLinePtr : lyricsLinePtrArr) {
            pushBack(lyricsLinePtr);
        }
        return this;
    }

    public native long size();

    public LyricsLineVector() {
        allocate();
    }

    public LyricsLineVector(Pointer pointer) {
        super(pointer);
    }
}
