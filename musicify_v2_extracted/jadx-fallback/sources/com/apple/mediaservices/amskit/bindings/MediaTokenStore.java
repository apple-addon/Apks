package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class MediaTokenStore extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public MediaTokenStore() {
            r0 = this;
            r0.<init>()
            return
    }

    public native void invalidate();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.MediaTokenTask load(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.ExpectedUnit save(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.MediaToken r1);
}
