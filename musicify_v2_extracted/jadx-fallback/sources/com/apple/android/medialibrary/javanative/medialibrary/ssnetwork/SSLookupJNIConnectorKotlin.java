package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class SSLookupJNIConnectorKotlin extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "SSLookupJNIConnectorKotlin";
    private final com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.b ssLookupInterface;

    public SSLookupJNIConnectorKotlin(com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.b r1) {
            r0 = this;
            r0.<init>()
            r0.ssLookupInterface = r1
            r0.allocate()
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    public com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin.NetworkResponseKotlinNative call(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByVal boolean r4) {
            r0 = this;
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.b r0 = r0.ssLookupInterface
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin$NetworkResponseKotlinNative r0 = r0.a(r1, r2, r3, r4)
            return r0
    }
}
