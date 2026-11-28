package com.apple.android.music.foothill.javanative;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Platform(include = {"SVFootHillPExchangeData.h"}, link = {"androidappmusic"})
public class SVFootHillPExchangeDataJNI {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVFootHillPExchangeData"})
    public static class SVFootHillPExchangeData extends Pointer {
        @Cast({"int32_t"})
        public native int errorCode();

        @ByVal
        @StdString
        public native String extras();

        @ByVal
        @StdString
        public native String movieId();

        @ByVal
        @StdString
        public native String spc();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVFootHillPExchangeData>"})
    public static class SVFootHillPExchangeDataPtr extends Pointer {
        public native SVFootHillPExchangeData get();
    }
}
