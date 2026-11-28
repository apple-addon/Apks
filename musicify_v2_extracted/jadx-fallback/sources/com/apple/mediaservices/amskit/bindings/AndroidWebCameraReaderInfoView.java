package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AndroidWebCameraReaderInfoView extends com.apple.mediaservices.amskit.bindings.IWebCameraReaderInfoView {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AndroidWebCameraReaderInfoView() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public AndroidWebCameraReaderInfoView(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebCameraReaderInfoView>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate();

    @org.bytedeco.javacpp.annotation.Name({"static_cast<AMSCore::AndroidViewUtils*>"})
    @org.bytedeco.javacpp.annotation.Namespace
    public static native com.apple.mediaservices.amskit.bindings.AndroidViewUtils asAndroidViewUtils(com.apple.mediaservices.amskit.bindings.AndroidWebCameraReaderInfoView r0);

    public com.apple.mediaservices.amskit.bindings.AndroidViewUtils asAndroidViewUtils() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AndroidViewUtils r0 = asAndroidViewUtils(r0)
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Wrapper getJVMView();
}
