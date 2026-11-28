package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ISandboxedWebHandler extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public ISandboxedWebHandler(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask didReceiveAction(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::ISandboxedWebView>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.ISandboxedWebView r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r3);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask didReceiveAction(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::ISandboxedWebView>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.ISandboxedWebView r1, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r3);

    public native void didRedirectToSchemeWithURL(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.SharedPtr @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::ISandboxedWebView>"}) @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.ISandboxedWebView r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.AMSURL r2);
}
