package com.apple.android.music.ttml.javanative.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Lyrics/model/LyricsSection.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"std::vector<LyricsSection::Ptr>"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class LyricsSectionVector extends org.bytedeco.javacpp.Pointer {
    public LyricsSectionVector() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public LyricsSectionVector(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public LyricsSectionVector(com.apple.android.music.ttml.javanative.model.LyricsSection.LyricsSectionPtr... r1) {
            r0 = this;
            r0.<init>()
            r0.put(r1)
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"operator[]"})
    public native com.apple.android.music.ttml.javanative.model.LyricsSection.LyricsSectionPtr get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

    @org.bytedeco.javacpp.annotation.Name({"empty"})
    public native boolean isEmpty();

    @org.bytedeco.javacpp.annotation.Name({"push_back"})
    public native void pushBack(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.music.ttml.javanative.model.LyricsSection.LyricsSectionPtr r1);

    public com.apple.android.music.ttml.javanative.model.LyricsSectionVector put(com.apple.android.music.ttml.javanative.model.LyricsSection.LyricsSectionPtr... r4) {
            r3 = this;
            int r0 = r4.length
            r1 = 0
        L2:
            if (r1 >= r0) goto Lc
            r2 = r4[r1]
            r3.pushBack(r2)
            int r1 = r1 + 1
            goto L2
        Lc:
            return r3
    }

    public native long size();
}
