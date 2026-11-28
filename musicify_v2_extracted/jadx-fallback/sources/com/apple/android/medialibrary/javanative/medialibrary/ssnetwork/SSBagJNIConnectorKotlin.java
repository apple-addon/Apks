package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class SSBagJNIConnectorKotlin extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "SSBagJNIConnectorKotlin";
    private final p512z6.d ssBagInterface;

    public SSBagJNIConnectorKotlin(p512z6.d r1) {
            r0 = this;
            r0.<init>()
            r0.ssBagInterface = r1
            r0.allocate()
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.Cast({"", "std::string"})
    @org.bytedeco.javacpp.annotation.StdString
    public java.lang.String call(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2) {
            r1 = this;
            z6.d r1 = r1.ssBagInterface
            java.lang.String r1 = r1.a(r2)
            r1.getClass()
            java.lang.String r0 = "library-daap/base-url"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L13
            java.lang.String r1 = "https://librarydaap.itunes.apple.com/WebObjects/MZDaap.woa/daap"
        L13:
            return r1
    }
}
