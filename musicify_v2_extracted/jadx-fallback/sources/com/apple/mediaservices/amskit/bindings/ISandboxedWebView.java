package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ISandboxedWebView extends com.apple.mediaservices.amskit.bindings.IView {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public ISandboxedWebView(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @com.apple.mediaservices.amskit.bindings.WeakHandle
    @org.bytedeco.javacpp.annotation.Cast({"", "std::weak_ptr<AMSCore::ISandboxedWebHandler>"})
    public native com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler getHandler();

    @org.bytedeco.javacpp.annotation.Cast({"", "std::string"})
    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native java.lang.String getLogKey();

    @org.bytedeco.javacpp.annotation.Cast({"", "std::string"})
    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native java.lang.String getScheme();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native double getTopInset();

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setHandler(@com.apple.mediaservices.amskit.bindings.WeakHandle @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::weak_ptr<AMSCore::ISandboxedWebHandler>"}) com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setLogKey(@org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setScheme(@org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setTopInset(@org.bytedeco.javacpp.annotation.ByVal double r1);
}
