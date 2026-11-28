package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AndroidViewEvents extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AndroidViewEvents() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByRef
    @com.apple.mediaservices.amskit.bindings.WeakHandle
    @org.bytedeco.javacpp.annotation.Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"})
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.AndroidViewEvents getTarget();

    public native void viewDidAppear(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    public native void viewDidDisappear(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    public native void viewSafeAreaInsetsDidChange();

    public native void viewWillAppear(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    public native void viewWillDisappear(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);
}
