package com.apple.android.music.ttml.javanative.model;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"Lyrics/model/LyricsLine.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class LyricsLine {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"LyricsLine"})
    public static class LyricsLineNative extends LyricsTiming {
        public LyricsLineNative(String str, int i10, int i11) {
            this(str, new LyricsWordVector(), i10, i11);
        }

        public LyricsWordVector getBackgroundWords() {
            return getBackgroundWords(true);
        }

        @ByVal
        @Const
        public native LyricsWordVector getBackgroundWords(boolean z10);

        @StdString
        public native String getHtmlBackgroundVocalsLineText();

        @StdString
        public native String getHtmlLineText();

        @StdString
        public native String getHtmlPronunciationBackgroundVocalsLineText();

        @StdString
        public native String getHtmlPronunciationLineText();

        @StdString
        public native String getHtmlTranslatedBackgroundVocalsLineText();

        @StdString
        public native String getHtmlTranslationLineText();

        public native boolean getKeepParenthesis();

        public native int getLineId();

        public LyricsWordVector getPronunciationBackgroundWords() {
            return getPronunciationBackgroundWords(true);
        }

        @ByVal
        @Const
        public native LyricsWordVector getPronunciationBackgroundWords(boolean z10);

        @ByVal
        @Const
        public native LyricsWordVector getPronunciationWords();

        public LyricsWordVector getTranslatedBackgroundWords() {
            return getTranslatedBackgroundWords(true);
        }

        @ByVal
        @Const
        public native LyricsWordVector getTranslatedBackgroundWords(boolean z10);

        @ByVal
        @Const
        public native LyricsWordVector getWords();

        public LyricsLineNative(@ByRef @Const String str, LyricsWordVector lyricsWordVector, int i10, int i11) {
            super(i10, i11);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<LyricsLine>"})
    @Namespace("")
    public static class LyricsLinePtr extends Pointer {
        public native LyricsLineNative get();
    }
}
