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
@Platform(include = {"Lyrics/model/LyricsSection.hpp"}, link = {"androidappmusic"})
@Name({"std::vector<LyricsSection::Ptr>"})
@Namespace("")
public class LyricsSectionVector extends Pointer {
    public LyricsSectionVector(LyricsSection.LyricsSectionPtr... lyricsSectionPtrArr) {
        this();
        put(lyricsSectionPtrArr);
    }

    private native void allocate();

    @ByVal
    @Name({"operator[]"})
    public native LyricsSection.LyricsSectionPtr get(@Cast({"size_t"}) long j10);

    @Name({"empty"})
    public native boolean isEmpty();

    @Name({"push_back"})
    public native void pushBack(@ByRef @Const LyricsSection.LyricsSectionPtr lyricsSectionPtr);

    public LyricsSectionVector put(LyricsSection.LyricsSectionPtr... lyricsSectionPtrArr) {
        for (LyricsSection.LyricsSectionPtr lyricsSectionPtr : lyricsSectionPtrArr) {
            pushBack(lyricsSectionPtr);
        }
        return this;
    }

    public native long size();

    public LyricsSectionVector() {
        allocate();
    }

    public LyricsSectionVector(Pointer pointer) {
        super(pointer);
    }
}
