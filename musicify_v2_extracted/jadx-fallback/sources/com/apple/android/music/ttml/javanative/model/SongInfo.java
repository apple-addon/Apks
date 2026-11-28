package com.apple.android.music.ttml.javanative.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Lyrics/model/SongInfo.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SongInfo {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SongInfo"})
    public static class SongInfoNative extends org.bytedeco.javacpp.Pointer {
        public SongInfoNative(com.apple.android.music.ttml.javanative.model.LyricsSectionVector r1) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1)
                return
        }

        private native void allocate(@org.bytedeco.javacpp.annotation.ByRef com.apple.android.music.ttml.javanative.model.LyricsSectionVector r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative generateLegacyLyricsLines();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative generateLegacyLyricsLines(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative generateLegacyLyricsLinesTranslations(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative generateLegacyLyricsLinesTranslations(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

        public native long getAdamId();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.music.ttml.javanative.model.LyricsAgent.LyricsAgentPtr getAgent(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.music.ttml.javanative.model.LyricsAgentVector getAgents();

        public Dk.a getAvailableTiming() {
                r2 = this;
                long r0 = r2.getTiming()
                Dk.a[] r2 = Dk.a.values()
                int r0 = (int) r0
                r2 = r2[r0]
                return r2
        }

        public native int getDuration();

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getLanguage();

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getLyricsId();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative getPronunciationLanguages();

        public native long getQueueId();

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getScript();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative getScriptLanguages();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.music.ttml.javanative.model.LyricsSectionVector getSections();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative getSongwriter(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, long r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative getSongwriters(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native long getTiming();

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getTranslation();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative getTranslationLanguages();

        @org.bytedeco.javacpp.annotation.ByVal
        public native boolean hasPronunciation(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native boolean hasScript(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native boolean hasTranslation(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native boolean isPronunciationAutomaticallyCreated();

        @org.bytedeco.javacpp.annotation.ByVal
        public native boolean isTranslationAutomaticallyCreated();

        public native void setAdamId(long r1);

        public native void setLanguage(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native void setLyricsId(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native boolean setPronunciation(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native void setQueueId(long r1);

        public native boolean setScript(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native boolean setTranslation(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String stringVectorToString(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SongInfo>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SongInfoPtr extends org.bytedeco.javacpp.Pointer {
        public SongInfoPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr create(com.apple.android.music.ttml.javanative.model.LyricsSectionVector r0) {
                com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = createSharedPtr(r0)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<SongInfo>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr createSharedPtr(@org.bytedeco.javacpp.annotation.ByRef com.apple.android.music.ttml.javanative.model.LyricsSectionVector r0);

        public native com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoNative get();
    }

    public SongInfo() {
            r0 = this;
            r0.<init>()
            return
    }
}
