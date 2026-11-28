package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class SSNetworkJNIConnectorKotlin extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "SSNetworkJNIConnectorKotlin";
    private final com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.c ssNetworkInterface;

    public SSNetworkJNIConnectorKotlin(com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.c r1) {
            r0 = this;
            r0.<init>()
            r0.ssNetworkInterface = r1
            r0.allocate()
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    public com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin.NetworkResponseKotlinNative call(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r4, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.Data.DataPtr r5, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative r6, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative r7, @org.bytedeco.javacpp.annotation.ByVal int r8, @org.bytedeco.javacpp.annotation.ByVal boolean r9) {
            r1 = this;
            r6.size()
            r7.size()
            com.apple.android.mediaservices.javanative.common.Data$DataNative r0 = r5.get()
            r0.toString()
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.c r1 = r1.ssNetworkInterface
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin$NetworkResponseKotlinNative r1 = r1.a(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
    }
}
