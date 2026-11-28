package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class AndroidWebContainerView extends IWebContainerView {
    static {
        Loader.load();
    }

    public AndroidWebContainerView(Pointer pointer) {
        super(pointer);
    }

    @Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebContainerView>"})
    @SharedPtr
    private native void allocate();

    @Name({"static_cast<AMSCore::AndroidViewUtils*>"})
    @Namespace
    public static native AndroidViewUtils asAndroidViewUtils(AndroidWebContainerView androidWebContainerView);

    public AndroidViewUtils asAndroidViewUtils() {
        return asAndroidViewUtils(this);
    }

    @ByVal
    @StdMove
    @Virtual(true)
    public native AndroidViewUtils.Wrapper getJVMView();

    public AndroidWebContainerView() {
        super((Pointer) null);
        allocate();
    }
}
