package com.apple.android.music.ttml.javanative.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Lyrics/model/LyricsSection.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class LyricsSection {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"LyricsSection"})
    public static class LyricsSectionNative extends com.apple.android.music.ttml.javanative.model.LyricsTiming {
        public LyricsSectionNative(com.apple.android.music.ttml.javanative.model.LyricsLineVector r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r2, r3)
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.music.ttml.javanative.model.LyricsLineVector getLines();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<LyricsSection>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class LyricsSectionPtr extends org.bytedeco.javacpp.Pointer {
        public LyricsSectionPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.ttml.javanative.model.LyricsSection.LyricsSectionNative get();
    }

    public LyricsSection() {
            r0 = this;
            r0.<init>()
            return
    }
}
