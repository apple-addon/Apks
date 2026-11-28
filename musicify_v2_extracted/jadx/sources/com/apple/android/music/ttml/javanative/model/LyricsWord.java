package com.apple.android.music.ttml.javanative.model;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"Lyrics/model/LyricsWord.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class LyricsWord {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"LyricsWord"})
    public static class LyricsWordNative extends LyricsTiming {
        public LyricsWordNative(String str, int i10, int i11) {
            super(i10, i11);
            allocate(str, i10, i11);
        }

        private native void allocate(String str, int i10, int i11);

        @StdString
        public native String getHtmlLineText();

        @ByVal
        public native LyricsLine.LyricsLinePtr getLyricsLine();

        public native int getWordId();

        public native boolean isWhitespace();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<LyricsWord>"})
    @Namespace("")
    public static class LyricsWordPtr extends Pointer {
        public static LyricsWordPtr create(String str, int i10, int i11) {
            return createSharedPtr(str, i10, i11);
        }

        @ByVal
        @Name({"std::make_shared<LyricsWord>"})
        @Namespace("")
        private static native LyricsWordPtr createSharedPtr(@StdString String str, int i10, int i11);

        public native LyricsWordNative get();
    }
}
