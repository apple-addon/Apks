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
public class WebFlowController extends Pointer {
    public WebFlowController() {
        super((Pointer) null);
    }

    public WebFlowController(Pointer pointer) {
        super(pointer);
    }
}
