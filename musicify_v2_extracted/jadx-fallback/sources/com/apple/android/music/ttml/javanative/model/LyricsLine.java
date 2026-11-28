package com.apple.android.music.ttml.javanative.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Lyrics/model/LyricsLine.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class LyricsLine {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"LyricsLine"})
    public static class LyricsLineNative extends com.apple.android.music.ttml.javanative.model.LyricsTiming {
        public LyricsLineNative(java.lang.String r2, int r3, int r4) {
                r1 = this;
                com.apple.android.music.ttml.javanative.model.LyricsWordVector r0 = new com.apple.android.music.ttml.javanative.model.LyricsWordVector
                r0.<init>()
                r1.<init>(r2, r0, r3, r4)
                return
        }

        public LyricsLineNative(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const java.lang.String r1, com.apple.android.music.ttml.javanative.model.LyricsWordVector r2, int r3, int r4) {
                r0 = this;
                r0.<init>(r3, r4)
                return
        }

        public com.apple.android.music.ttml.javanative.model.LyricsWordVector getBackgroundWords() {
                r1 = this;
                r0 = 1
                com.apple.android.music.ttml.javanative.model.LyricsWordVector r1 = r1.getBackgroundWords(r0)
                return r1
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.music.ttml.javanative.model.LyricsWordVector getBackgroundWords(boolean r1);

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getHtmlBackgroundVocalsLineText();

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getHtmlLineText();

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getHtmlPronunciationBackgroundVocalsLineText();

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getHtmlPronunciationLineText();

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getHtmlTranslatedBackgroundVocalsLineText();

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getHtmlTranslationLineText();

        public native boolean getKeepParenthesis();

        public native int getLineId();

        public com.apple.android.music.ttml.javanative.model.LyricsWordVector getPronunciationBackgroundWords() {
                r1 = this;
                r0 = 1
                com.apple.android.music.ttml.javanative.model.LyricsWordVector r1 = r1.getPronunciationBackgroundWords(r0)
                return r1
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.music.ttml.javanative.model.LyricsWordVector getPronunciationBackgroundWords(boolean r1);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.music.ttml.javanative.model.LyricsWordVector getPronunciationWords();

        public com.apple.android.music.ttml.javanative.model.LyricsWordVector getTranslatedBackgroundWords() {
                r1 = this;
                r0 = 1
                com.apple.android.music.ttml.javanative.model.LyricsWordVector r1 = r1.getTranslatedBackgroundWords(r0)
                return r1
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.music.ttml.javanative.model.LyricsWordVector getTranslatedBackgroundWords(boolean r1);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.music.ttml.javanative.model.LyricsWordVector getWords();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<LyricsLine>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class LyricsLinePtr extends org.bytedeco.javacpp.Pointer {
        public LyricsLinePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.ttml.javanative.model.LyricsLine.LyricsLineNative get();
    }

    public LyricsLine() {
            r0 = this;
            r0.<init>()
            return
    }
}
