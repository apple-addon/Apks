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
public class AndroidWindowScene extends IWindowScene {
    static {
        Loader.load();
    }

    public AndroidWindowScene(Pointer pointer) {
        super(pointer);
    }

    @Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWindowScene>"})
    @SharedPtr
    private native void allocate();

    @Name({"static_cast<AMSCore::AndroidViewUtils*>"})
    @Namespace
    public static native AndroidViewUtils asAndroidViewUtils(AndroidWindowScene androidWindowScene);

    public AndroidViewUtils asAndroidViewUtils() {
        return asAndroidViewUtils(this);
    }

    @ByVal
    @StdMove
    @Virtual(true)
    public native AndroidViewUtils.Wrapper getJVMView();

    public AndroidWindowScene() {
        super(null);
        allocate();
    }
}
