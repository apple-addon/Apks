package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore::MetricsEventModifier")
@Opaque
@Properties(inherit = {NativeLibraryConfig.class})
public class EventModifier extends Pointer {
    public EventModifier() {
        super((Pointer) null);
    }

    public EventModifier(Pointer pointer) {
        super(pointer);
    }
}
