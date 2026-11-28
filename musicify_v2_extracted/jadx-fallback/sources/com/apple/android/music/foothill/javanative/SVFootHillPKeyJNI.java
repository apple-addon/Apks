package com.apple.android.music.foothill.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVFootHillPKey.h"}, link = {"androidappmusic"})
public class SVFootHillPKeyJNI {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVFootHillPKey"})
    public static class SVFootHillPKey extends org.bytedeco.javacpp.Pointer {
        public SVFootHillPKey() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"ckc"})
        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String contextKey();

        @org.bytedeco.javacpp.annotation.Cast({"int32_t"})
        public native int errorCode();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String extras();

        public native boolean hasValidKey();

        public native boolean isOfflineKey();

        public native long renewAfter();

        public native long status();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVFootHillPKey>"})
    public static class SVFootHillPKeyPtr extends org.bytedeco.javacpp.Pointer {
        public SVFootHillPKeyPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.foothill.javanative.SVFootHillPKeyJNI.SVFootHillPKey get();
    }

    public SVFootHillPKeyJNI() {
            r0 = this;
            r0.<init>()
            return
    }
}
