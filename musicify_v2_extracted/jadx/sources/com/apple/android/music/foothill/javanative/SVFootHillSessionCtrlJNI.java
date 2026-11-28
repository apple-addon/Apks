package com.apple.android.music.foothill.javanative;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Platform(include = {"SVFootHillSessionCtrl.h"}, link = {"androidappmusic"})
public class SVFootHillSessionCtrlJNI {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVFootHillSessionCtrl"})
    public static class SVFootHillSessionCtrlPtr extends Pointer {
        private SVFootHillSessionCtrlPtr() {
        }

        public static native void destroy();

        public static native SVFootHillSessionCtrlPtr instance();

        public native void clear(String str);

        @ByVal
        public native SVFootHillPKeyJNI.SVFootHillPKeyPtr createLicenseSessionData(@StdString String str, @StdString String str2, @StdString String str3, @StdString String str4, @StdString String str5);

        @ByVal
        public native SVFootHillPKeyJNI.SVFootHillPKeyPtr createLicenseSessionData(@StdString String str, @StdString String str2, @StdString String str3, @StdString String str4, @StdString String str5, boolean z10);

        @ByVal
        public native SVFootHillPExchangeDataJNI.SVFootHillPExchangeDataPtr createServerPlaybackContext(@StdString String str, @StdString String str2, @StdString String str3, @StdString String str4);

        public native boolean isCertificateValid(@StdString String str, @StdString String str2);

        public native boolean isLicenseSessionDataAvailable(@StdString String str, @StdString String str2, @StdString String str3);
    }
}
