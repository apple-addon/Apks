package com.apple.android.music.foothill.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVFootHillPExchangeData.h"}, link = {"androidappmusic"})
public class SVFootHillPExchangeDataJNI {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVFootHillPExchangeData"})
    public static class SVFootHillPExchangeData extends org.bytedeco.javacpp.Pointer {
        public SVFootHillPExchangeData() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Cast({"int32_t"})
        public native int errorCode();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String extras();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String movieId();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String spc();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVFootHillPExchangeData>"})
    public static class SVFootHillPExchangeDataPtr extends org.bytedeco.javacpp.Pointer {
        public SVFootHillPExchangeDataPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.foothill.javanative.SVFootHillPExchangeDataJNI.SVFootHillPExchangeData get();
    }

    public SVFootHillPExchangeDataJNI() {
            r0 = this;
            r0.<init>()
            return
    }
}
