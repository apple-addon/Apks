package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class WebJSDataProvider extends Pointer {
    static {
        Loader.load();
    }

    @StdString
    public static native BytePointer redactJson(@ByRef @Const AMSAnyImpl aMSAnyImpl);

    @ByRef
    public native WebActionRegistry getActionRegistry();

    @ByVal
    @StdMove
    public native UnitTask postEvent(@ByVal @Cast({"AMSCore::WebJSEvent*"}) StringView stringView, @ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    public native DataBufferTask postMessage(@ByVal DataBuffer dataBuffer);

    public native void registerObserver();

    @ByVal
    public native AMSAnyMapImplTask runBrowserCallback(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    @StdMove
    public native UnitTask syncProperties();
}
