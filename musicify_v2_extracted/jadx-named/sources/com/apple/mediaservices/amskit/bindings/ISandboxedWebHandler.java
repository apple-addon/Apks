package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class ISandboxedWebHandler extends Pointer {
    static {
        Loader.load();
    }

    public ISandboxedWebHandler(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    public native AMSAnyImplTask didReceiveAction(@ByVal @Cast({"", "std::shared_ptr<AMSCore::ISandboxedWebView>"}) @SharedPtr ISandboxedWebView iSandboxedWebView, @StdString String str, @ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    public native AMSAnyImplTask didReceiveAction(@ByVal @Cast({"", "std::shared_ptr<AMSCore::ISandboxedWebView>"}) @SharedPtr ISandboxedWebView iSandboxedWebView, @StdString BytePointer bytePointer, @ByVal AMSAnyMapImpl aMSAnyMapImpl);

    public native void didRedirectToSchemeWithURL(@ByRef @SharedPtr @Cast({"", "std::shared_ptr<AMSCore::ISandboxedWebView>"}) @Const ISandboxedWebView iSandboxedWebView, @ByRef @Const AMSURL amsurl);
}
