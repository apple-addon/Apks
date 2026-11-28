package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class WebPageViewController extends com.apple.mediaservices.amskit.bindings.ViewController {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public WebPageViewController(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"static_cast<AMSCore::IWebPagePresenter*>"})
    @org.bytedeco.javacpp.annotation.Namespace
    public static native com.apple.mediaservices.amskit.bindings.IWebPagePresenter asIWebPagePresenter(com.apple.mediaservices.amskit.bindings.WebPageViewController r0);

    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.bindings.WebPageViewController make(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.WebClientContext r0);

    public com.apple.mediaservices.amskit.bindings.IWebPagePresenter asIWebPagePresenter() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IWebPagePresenter r0 = asIWebPagePresenter(r0)
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IWebView>"})
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.IWebView getWebView();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask loadRequest(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::HTTPRequest>"}) @org.bytedeco.javacpp.annotation.ByPtr com.apple.mediaservices.amskit.bindings.HTTPRequest r1);

    @Override // com.apple.mediaservices.amskit.bindings.ViewController, com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewDidAppear(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @Override // com.apple.mediaservices.amskit.bindings.ViewController, com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewWillAppear(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);
}
