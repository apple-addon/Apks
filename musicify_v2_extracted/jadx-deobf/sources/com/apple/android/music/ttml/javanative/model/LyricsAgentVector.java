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
@Platform(include = {"Lyrics/model/LyricsAgent.hpp"}, link = {"androidappmusic"})
@Name({"std::vector<LyricsAgent::Ptr>"})
@Namespace("")
public class LyricsAgentVector extends Pointer {
    public LyricsAgentVector(LyricsAgent.LyricsAgentPtr... lyricsAgentPtrArr) {
        this();
        put(lyricsAgentPtrArr);
    }

    private native void allocate();

    @ByVal
    @Name({"operator[]"})
    public native LyricsAgent.LyricsAgentPtr get(@Cast({"size_t"}) long j10);

    @Name({"empty"})
    public native boolean isEmpty();

    @Name({"push_back"})
    public native void pushBack(@ByRef @Const LyricsAgent.LyricsAgentPtr lyricsAgentPtr);

    public LyricsAgentVector put(LyricsAgent.LyricsAgentPtr... lyricsAgentPtrArr) {
        for (LyricsAgent.LyricsAgentPtr lyricsAgentPtr : lyricsAgentPtrArr) {
            pushBack(lyricsAgentPtr);
        }
        return this;
    }

    public native long size();

    public LyricsAgentVector() {
        allocate();
    }

    public LyricsAgentVector(Pointer pointer) {
        super(pointer);
    }
}
