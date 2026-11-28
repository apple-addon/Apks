package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class SSAccountJNIConnectorKotlin extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "SSAccountJNIConnectorKotlin";
    private final p512z6.c ssAccountInterface;

    public SSAccountJNIConnectorKotlin(p512z6.c r1) {
            r0 = this;
            r0.<init>()
            r0.ssAccountInterface = r1
            r0.allocate()
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.Cast({"", "std::string"})
    @org.bytedeco.javacpp.annotation.StdString
    public java.lang.String call(@org.bytedeco.javacpp.annotation.ByVal int r1) {
            r0 = this;
            z6.c r0 = r0.ssAccountInterface
            java.lang.String r0 = r0.a(r1)
            return r0
    }
}
