package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import p990z6.InterfaceC25752c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class SSAccountJNIConnectorKotlin extends FunctionPointer {
    private static final String TAG = "SSAccountJNIConnectorKotlin";
    private final InterfaceC25752c ssAccountInterface;

    public SSAccountJNIConnectorKotlin(InterfaceC25752c interfaceC25752c) {
        this.ssAccountInterface = interfaceC25752c;
        allocate();
    }

    private native void allocate();

    @Cast({"", "std::string"})
    @StdString
    public String call(@ByVal int i10) {
        return this.ssAccountInterface.mo15214a(i10);
    }
}
