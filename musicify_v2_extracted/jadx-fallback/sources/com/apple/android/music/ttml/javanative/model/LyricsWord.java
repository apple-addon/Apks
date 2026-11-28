package com.apple.android.music.ttml.javanative.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Lyrics/model/LyricsWord.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class LyricsWord {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"LyricsWord"})
    public static class LyricsWordNative extends com.apple.android.music.ttml.javanative.model.LyricsTiming {
        public LyricsWordNative(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r2, r3)
                r0.allocate(r1, r2, r3)
                return
        }

        private native void allocate(java.lang.String r1, int r2, int r3);

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getHtmlLineText();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.music.ttml.javanative.model.LyricsLine.LyricsLinePtr getLyricsLine();

        public native int getWordId();

        public native boolean isWhitespace();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<LyricsWord>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class LyricsWordPtr extends org.bytedeco.javacpp.Pointer {
        public LyricsWordPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.apple.android.music.ttml.javanative.model.LyricsWord.LyricsWordPtr create(java.lang.String r0, int r1, int r2) {
                com.apple.android.music.ttml.javanative.model.LyricsWord$LyricsWordPtr r0 = createSharedPtr(r0, r1, r2)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<LyricsWord>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.music.ttml.javanative.model.LyricsWord.LyricsWordPtr createSharedPtr(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0, int r1, int r2);

        public native com.apple.android.music.ttml.javanative.model.LyricsWord.LyricsWordNative get();
    }

    public LyricsWord() {
            r0 = this;
            r0.<init>()
            return
    }
}
