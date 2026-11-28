package com.apple.android.music.ttml.javanative.model;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"Lyrics/model/LyricsSection.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class LyricsSection {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"LyricsSection"})
    public static class LyricsSectionNative extends LyricsTiming {
        public LyricsSectionNative(LyricsLineVector lyricsLineVector, int i10, int i11) {
            super(i10, i11);
        }

        @ByVal
        @Const
        public native LyricsLineVector getLines();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<LyricsSection>"})
    @Namespace("")
    public static class LyricsSectionPtr extends Pointer {
        public native LyricsSectionNative get();
    }
}
