package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IWebActionRunnerHandler extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IWebActionRunnerHandler(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask actionDidResolveWithResult(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask handleAction(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.AuthenticateResultTask handleAuthenticateRequest(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AuthenticateRequest r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.DialogResultTask handleDialogRequest(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DialogRequest r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);
}
