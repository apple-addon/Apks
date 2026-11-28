package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class SSLookupJNIConnectorKotlin extends FunctionPointer {
    private static final String TAG = "SSLookupJNIConnectorKotlin";
    private final InterfaceC10493b ssLookupInterface;

    public SSLookupJNIConnectorKotlin(InterfaceC10493b interfaceC10493b) {
        this.ssLookupInterface = interfaceC10493b;
        allocate();
    }

    private native void allocate();

    @ByVal
    public NetworkResponseKotlin.NetworkResponseKotlinNative call(@ByVal @StdString String str, @ByVal @StdString String str2, @ByVal @StdString String str3, @ByVal boolean z10) {
        return this.ssLookupInterface.mo15058a(str, str2, str3, z10);
    }
}
