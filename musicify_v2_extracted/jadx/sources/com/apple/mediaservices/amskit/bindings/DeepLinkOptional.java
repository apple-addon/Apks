package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.ValueSetter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::optional<AMSCore::DialogAction::DeepLink>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class DeepLinkOptional extends Pointer {
    static {
        Loader.load();
    }

    public DeepLinkOptional(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    @ByRef
    @Name({"value"})
    public native DialogAction.DeepLink get();

    public native boolean has_value();

    @ByRef
    @Name({"operator ="})
    public native DeepLinkOptional put(@ByRef DeepLinkOptional deepLinkOptional);

    @ValueSetter
    public native DeepLinkOptional put(@ByRef DialogAction.DeepLink deepLink);

    public native void reset();

    public DeepLinkOptional(DialogAction.DeepLink deepLink) {
        this();
        put(deepLink);
    }

    public DeepLinkOptional() {
        allocate();
    }
}
