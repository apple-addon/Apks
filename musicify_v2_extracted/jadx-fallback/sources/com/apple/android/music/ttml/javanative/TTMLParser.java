package com.apple.android.music.ttml.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Lyrics/TTMLParser.hpp"}, link = {"androidappmusic"})
public class TTMLParser {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"TTMLParser"})
    public static class TTMLParserNative extends org.bytedeco.javacpp.Pointer {
        public TTMLParserNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private native void allocate();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr songInfoFromTTML(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<TTMLParser>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class TTMLParserPtr extends org.bytedeco.javacpp.Pointer {
        public TTMLParserPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.ttml.javanative.TTMLParser.TTMLParserNative get();
    }

    public TTMLParser() {
            r0 = this;
            r0.<init>()
            return
    }
}
