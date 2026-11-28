package com.apple.android.music.ttml.javanative;

import com.apple.android.music.ttml.javanative.model.SongInfo;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"Lyrics/TTMLParser.hpp"}, link = {"androidappmusic"})
public class TTMLParser {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"TTMLParser"})
    public static class TTMLParserNative extends Pointer {
        public TTMLParserNative() {
            allocate();
        }

        private native void allocate();

        @ByVal
        public native SongInfo.SongInfoPtr songInfoFromTTML(@StdString String str);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<TTMLParser>"})
    @Namespace("")
    public static class TTMLParserPtr extends Pointer {
        public native TTMLParserNative get();
    }
}
