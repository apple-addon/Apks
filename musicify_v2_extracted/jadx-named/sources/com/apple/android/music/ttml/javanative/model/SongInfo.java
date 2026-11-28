package com.apple.android.music.ttml.javanative.model;

import com.apple.android.mediaservices.javanative.common.StringVector;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import p086Dk.EnumC0910a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"Lyrics/model/SongInfo.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class SongInfo {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SongInfo"})
    public static class SongInfoNative extends Pointer {
        public SongInfoNative(LyricsSectionVector lyricsSectionVector) {
            allocate(lyricsSectionVector);
        }

        private native void allocate(@ByRef LyricsSectionVector lyricsSectionVector);

        @ByVal
        public native StringVector.StringVectorNative generateLegacyLyricsLines();

        @ByVal
        public native StringVector.StringVectorNative generateLegacyLyricsLines(@StdString String str);

        @ByVal
        public native StringVector.StringVectorNative generateLegacyLyricsLinesTranslations(@StdString String str);

        @ByVal
        public native StringVector.StringVectorNative generateLegacyLyricsLinesTranslations(@StdString String str, @StdString String str2);

        public native long getAdamId();

        @ByVal
        public native LyricsAgent.LyricsAgentPtr getAgent(@StdString String str);

        @ByVal
        @Const
        public native LyricsAgentVector getAgents();

        public EnumC0910a getAvailableTiming() {
            return EnumC0910a.values()[(int) getTiming()];
        }

        public native int getDuration();

        @StdString
        public native String getLanguage();

        @StdString
        public native String getLyricsId();

        @ByVal
        public native StringVector.StringVectorNative getPronunciationLanguages();

        public native long getQueueId();

        @StdString
        public native String getScript();

        @ByVal
        public native StringVector.StringVectorNative getScriptLanguages();

        @ByVal
        @Const
        public native LyricsSectionVector getSections();

        @ByVal
        public native StringVector.StringVectorNative getSongwriter(@StdString String str, long j10);

        @ByVal
        public native StringVector.StringVectorNative getSongwriters(@StdString String str);

        public native long getTiming();

        @StdString
        public native String getTranslation();

        @ByVal
        public native StringVector.StringVectorNative getTranslationLanguages();

        @ByVal
        public native boolean hasPronunciation(@StdString String str);

        @ByVal
        public native boolean hasScript(@StdString String str);

        @ByVal
        public native boolean hasTranslation(@StdString String str);

        @ByVal
        public native boolean isPronunciationAutomaticallyCreated();

        @ByVal
        public native boolean isTranslationAutomaticallyCreated();

        public native void setAdamId(long j10);

        public native void setLanguage(@StdString String str);

        public native void setLyricsId(@StdString String str);

        public native boolean setPronunciation(@StdString String str);

        public native void setQueueId(long j10);

        public native boolean setScript(@StdString String str);

        public native boolean setTranslation(@StdString String str);

        @StdString
        public native String stringVectorToString(@ByVal StringVector.StringVectorNative stringVectorNative);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SongInfo>"})
    @Namespace("")
    public static class SongInfoPtr extends Pointer {
        public static SongInfoPtr create(LyricsSectionVector lyricsSectionVector) {
            return createSharedPtr(lyricsSectionVector);
        }

        @ByVal
        @Name({"std::make_shared<SongInfo>"})
        @Namespace("")
        private static native SongInfoPtr createSharedPtr(@ByRef LyricsSectionVector lyricsSectionVector);

        public native SongInfoNative get();
    }
}
