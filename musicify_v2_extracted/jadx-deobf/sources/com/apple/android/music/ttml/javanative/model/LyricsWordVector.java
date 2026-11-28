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
@Platform(include = {"Lyrics/model/LyricsWord.hpp"}, link = {"androidappmusic"})
@Name({"std::vector<LyricsWord::Ptr>"})
@Namespace("")
public class LyricsWordVector extends Pointer {
    public LyricsWordVector(LyricsWord.LyricsWordPtr... lyricsWordPtrArr) {
        this();
        put(lyricsWordPtrArr);
    }

    private native void allocate();

    @ByVal
    @Name({"operator[]"})
    public native LyricsWord.LyricsWordPtr get(@Cast({"size_t"}) long j10);

    @Name({"empty"})
    public native boolean isEmpty();

    @Name({"push_back"})
    public native void pushBack(@ByRef @Const LyricsWord.LyricsWordPtr lyricsWordPtr);

    public LyricsWordVector put(LyricsWord.LyricsWordPtr... lyricsWordPtrArr) {
        for (LyricsWord.LyricsWordPtr lyricsWordPtr : lyricsWordPtrArr) {
            pushBack(lyricsWordPtr);
        }
        return this;
    }

    public native long size();

    public LyricsWordVector() {
        allocate();
    }

    public LyricsWordVector(Pointer pointer) {
        super(pointer);
    }
}
