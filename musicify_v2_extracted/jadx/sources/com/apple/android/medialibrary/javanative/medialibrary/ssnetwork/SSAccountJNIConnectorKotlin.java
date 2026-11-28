package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class SSAccountJNIConnectorKotlin extends FunctionPointer {
    private static final String TAG = "SSAccountJNIConnectorKotlin";
    private final p512z6.c ssAccountInterface;

    public SSAccountJNIConnectorKotlin(p512z6.c cVar) {
        this.ssAccountInterface = cVar;
        allocate();
    }

    private native void allocate();

    @Cast({"", "std::string"})
    @StdString
    public String call(@ByVal int i10) {
        return this.ssAccountInterface.a(i10);
    }
}
