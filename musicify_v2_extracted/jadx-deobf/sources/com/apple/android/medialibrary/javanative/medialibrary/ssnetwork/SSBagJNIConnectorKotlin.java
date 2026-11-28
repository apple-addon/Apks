package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;
import p990z6.InterfaceC25753d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class SSBagJNIConnectorKotlin extends FunctionPointer {
    private static final String TAG = "SSBagJNIConnectorKotlin";
    private final InterfaceC25753d ssBagInterface;

    public SSBagJNIConnectorKotlin(InterfaceC25753d interfaceC25753d) {
        this.ssBagInterface = interfaceC25753d;
        allocate();
    }

    private native void allocate();

    @Cast({"", "std::string"})
    @StdString
    public String call(@ByVal @StdString String str) {
        String strMo15217a = this.ssBagInterface.mo15217a(str);
        strMo15217a.getClass();
        return str.equals("library-daap/base-url") ? "https://librarydaap.itunes.apple.com/WebObjects/MZDaap.woa/daap" : strMo15217a;
    }
}
