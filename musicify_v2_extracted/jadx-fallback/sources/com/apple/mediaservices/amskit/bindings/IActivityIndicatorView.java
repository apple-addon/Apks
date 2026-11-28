package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IActivityIndicatorView extends com.apple.mediaservices.amskit.bindings.IView {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IActivityIndicatorView(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void startAnimating();

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void stopAnimating();
}
