package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IWebSnapshotView extends com.apple.mediaservices.amskit.bindings.IView {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IWebSnapshotView(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IView>"})
    public native com.apple.mediaservices.amskit.bindings.IView removeSnapshot();

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void updateSnapshot(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IView>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IView r1);
}
