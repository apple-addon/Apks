package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IWebPresentationHandler extends Pointer {
    static {
        Loader.load();
    }

    public IWebPresentationHandler(Pointer pointer) {
        super(pointer);
    }

    public native void didDismissController();
}
