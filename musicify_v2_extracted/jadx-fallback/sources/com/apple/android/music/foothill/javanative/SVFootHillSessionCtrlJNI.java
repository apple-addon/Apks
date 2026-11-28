package com.apple.android.music.foothill.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVFootHillSessionCtrl.h"}, link = {"androidappmusic"})
public class SVFootHillSessionCtrlJNI {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVFootHillSessionCtrl"})
    public static class SVFootHillSessionCtrlPtr extends org.bytedeco.javacpp.Pointer {
        private SVFootHillSessionCtrlPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public static native void destroy();

        public static native com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr instance();

        public native void clear(java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.music.foothill.javanative.SVFootHillPKeyJNI.SVFootHillPKeyPtr createLicenseSessionData(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.StdString java.lang.String r4, @org.bytedeco.javacpp.annotation.StdString java.lang.String r5);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.music.foothill.javanative.SVFootHillPKeyJNI.SVFootHillPKeyPtr createLicenseSessionData(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.StdString java.lang.String r4, @org.bytedeco.javacpp.annotation.StdString java.lang.String r5, boolean r6);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.music.foothill.javanative.SVFootHillPExchangeDataJNI.SVFootHillPExchangeDataPtr createServerPlaybackContext(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.StdString java.lang.String r4);

        public native boolean isCertificateValid(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

        public native boolean isLicenseSessionDataAvailable(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3);
    }

    public SVFootHillSessionCtrlJNI() {
            r0 = this;
            r0.<init>()
            return
    }
}
