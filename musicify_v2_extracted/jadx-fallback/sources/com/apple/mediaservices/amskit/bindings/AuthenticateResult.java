package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AuthenticateResult extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AuthenticateResult(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::HTTPResponse") @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::HTTPResponse>"}) @org.bytedeco.javacpp.annotation.ByPtr com.apple.mediaservices.amskit.bindings.HTTPResponse r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3)
            return
    }

    public AuthenticateResult(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::HTTPResponse") @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::HTTPResponse>"}) @org.bytedeco.javacpp.annotation.ByPtr com.apple.mediaservices.amskit.bindings.HTTPResponse r2);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.ByPtr
    public native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor getAccount();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::HTTPResponse")
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::HTTPResponse>"})
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.ByPtr
    public native com.apple.mediaservices.amskit.bindings.HTTPResponse getResponse();
}
