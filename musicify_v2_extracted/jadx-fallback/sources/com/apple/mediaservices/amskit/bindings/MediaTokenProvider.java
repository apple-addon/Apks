package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class MediaTokenProvider extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public MediaTokenProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    public native void invalidate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    public native com.apple.mediaservices.amskit.bindings.MediaTokenTask load(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    public native com.apple.mediaservices.amskit.bindings.MediaTokenTask load(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "AMSCore::MediaTokenProviderOptions::Options{}") @org.bytedeco.javacpp.annotation.StdMove com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptions r2);
}
