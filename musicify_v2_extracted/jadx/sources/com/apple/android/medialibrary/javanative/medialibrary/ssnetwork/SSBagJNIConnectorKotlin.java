package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import p512z6.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class SSBagJNIConnectorKotlin extends FunctionPointer {
    private static final String TAG = "SSBagJNIConnectorKotlin";
    private final d ssBagInterface;

    public SSBagJNIConnectorKotlin(d dVar) {
        this.ssBagInterface = dVar;
        allocate();
    }

    private native void allocate();

    @Cast({"", "std::string"})
    @StdString
    public String call(@ByVal @StdString String str) {
        String strA = this.ssBagInterface.a(str);
        strA.getClass();
        return str.equals("library-daap/base-url") ? "https://librarydaap.itunes.apple.com/WebObjects/MZDaap.woa/daap" : strA;
    }
}
