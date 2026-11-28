package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class CachedTokenProvider extends com.apple.mediaservices.amskit.bindings.MediaTokenProvider {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public CachedTokenProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.bindings.MediaTokenProvider make(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.bindings.MediaTokenProvider make(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r1, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "std::shared_ptr<AMSCore::MediaTokenStore>(nullptr)") @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.MediaTokenStore r2, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "std::shared_ptr<AMSCore::MediaTokenProvider>(nullptr)") @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.MediaTokenProvider r3);

    @Override // com.apple.mediaservices.amskit.bindings.MediaTokenProvider
    public native void invalidate();

    @Override // com.apple.mediaservices.amskit.bindings.MediaTokenProvider
    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    public native com.apple.mediaservices.amskit.bindings.MediaTokenTask load(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1);

    @Override // com.apple.mediaservices.amskit.bindings.MediaTokenProvider
    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    public native com.apple.mediaservices.amskit.bindings.MediaTokenTask load(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "AMSCore::MediaTokenProviderOptions::Options{}") @org.bytedeco.javacpp.annotation.StdMove com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptions r2);
}
