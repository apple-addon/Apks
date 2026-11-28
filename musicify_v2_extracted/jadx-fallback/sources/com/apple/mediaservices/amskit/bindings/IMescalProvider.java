package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IMescalProvider extends org.bytedeco.javacpp.Pointer {
    public static final byte accountCreate = 100;
    public static final byte none = 0;
    public static final byte normal = 1;
    public static final byte prime = 2;

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IMescalProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedMescalProviderImpl makeDefault(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0);
}
