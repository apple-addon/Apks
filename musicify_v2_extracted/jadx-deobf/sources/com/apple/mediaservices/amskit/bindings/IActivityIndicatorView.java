package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IActivityIndicatorView extends IView {
    static {
        Loader.load();
    }

    public IActivityIndicatorView(Pointer pointer) {
        super(pointer);
    }

    @Virtual(true)
    public native void startAnimating();

    @Virtual(true)
    public native void stopAnimating();
}
