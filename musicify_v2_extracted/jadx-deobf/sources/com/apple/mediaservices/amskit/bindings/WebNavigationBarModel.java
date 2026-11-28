package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Opaque
@Properties(inherit = {NativeLibraryConfig.class})
public class WebNavigationBarModel extends Pointer {
    public WebNavigationBarModel() {
        super((Pointer) null);
    }

    public WebNavigationBarModel(Pointer pointer) {
        super(pointer);
    }
}
