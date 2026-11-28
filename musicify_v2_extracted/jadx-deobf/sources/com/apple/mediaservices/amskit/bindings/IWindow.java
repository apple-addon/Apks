package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IWindow extends Pointer {
    static {
        Loader.load();
    }

    public IWindow(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IWindowScene>"})
    public native IWindowScene getWindowScene();
}
