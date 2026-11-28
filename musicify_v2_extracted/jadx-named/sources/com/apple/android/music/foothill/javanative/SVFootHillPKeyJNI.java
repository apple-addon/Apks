package com.apple.android.music.foothill.javanative;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Platform(include = {"SVFootHillPKey.h"}, link = {"androidappmusic"})
public class SVFootHillPKeyJNI {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVFootHillPKey"})
    public static class SVFootHillPKey extends Pointer {
        @ByVal
        @Name({"ckc"})
        @StdString
        public native String contextKey();

        @Cast({"int32_t"})
        public native int errorCode();

        @ByVal
        @StdString
        public native String extras();

        public native boolean hasValidKey();

        public native boolean isOfflineKey();

        public native long renewAfter();

        public native long status();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVFootHillPKey>"})
    public static class SVFootHillPKeyPtr extends Pointer {
        public native SVFootHillPKey get();
    }
}
