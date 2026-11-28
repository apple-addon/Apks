package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.mediaservices.javanative.common.StringVector;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class SSNetworkJNIConnectorKotlin extends FunctionPointer {
    private static final String TAG = "SSNetworkJNIConnectorKotlin";
    private final InterfaceC10494c ssNetworkInterface;

    public SSNetworkJNIConnectorKotlin(InterfaceC10494c interfaceC10494c) {
        this.ssNetworkInterface = interfaceC10494c;
        allocate();
    }

    private native void allocate();

    @ByVal
    public NetworkResponseKotlin.NetworkResponseKotlinNative call(@ByVal @StdString String str, @ByVal @StdString String str2, @ByVal @StdString String str3, @ByVal Data.DataPtr dataPtr, @ByVal StringVector.StringVectorNative stringVectorNative, @ByVal StringVector.StringVectorNative stringVectorNative2, @ByVal int i10, @ByVal boolean z10) {
        stringVectorNative.size();
        stringVectorNative2.size();
        dataPtr.get().toString();
        return this.ssNetworkInterface.mo15059a(str, str2, str3, dataPtr, stringVectorNative, stringVectorNative2, i10, z10);
    }
}
