package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IViewFactory extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IViewFactory(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IActivityIndicatorView>"})
    public native com.apple.mediaservices.amskit.bindings.IActivityIndicatorView makeActivityIndicatorView();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"})
    public native com.apple.mediaservices.amskit.bindings.IBarButtonItem makeBackBarButtonItem();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"})
    public native com.apple.mediaservices.amskit.bindings.IBarButtonItem makeBarButtonItem(@org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::WebButtonModel>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.WebButtonModel r1, @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::WebNavigationBarModel>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.WebNavigationBarModel r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "AMSCore::ViewAction"}) com.apple.mediaservices.amskit.bindings.ViewAction r3);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IViewColor>"})
    public native com.apple.mediaservices.amskit.bindings.IViewColor makeColorFromName(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::ColorName"}) int r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IViewColor>"})
    public native com.apple.mediaservices.amskit.bindings.IViewColor makeColorFromRGBA(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"std::byte", "std::byte"}) byte r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"std::byte", "std::byte"}) byte r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"std::byte", "std::byte"}) byte r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"std::byte", "std::byte"}) byte r4);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IErrorView>"})
    public native com.apple.mediaservices.amskit.bindings.IErrorView makeErrorView(@com.apple.mediaservices.amskit.bindings.WeakHandle @org.bytedeco.javacpp.annotation.Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) com.apple.mediaservices.amskit.bindings.AndroidViewEvents r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ViewRect r2, @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r3);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IMessageLoadingView>"})
    public native com.apple.mediaservices.amskit.bindings.IMessageLoadingView makeMessageLoadingView();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::INavigationBar>"})
    public native com.apple.mediaservices.amskit.bindings.INavigationBar makeNavigationBar();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::INavigationView>"})
    public native com.apple.mediaservices.amskit.bindings.INavigationView makeNavigationView(@com.apple.mediaservices.amskit.bindings.WeakHandle @org.bytedeco.javacpp.annotation.Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) com.apple.mediaservices.amskit.bindings.AndroidViewEvents r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::ISandboxedWebView>"})
    public native com.apple.mediaservices.amskit.bindings.ISandboxedWebView makeSandboxedWebView(@com.apple.mediaservices.amskit.bindings.WeakHandle @org.bytedeco.javacpp.annotation.Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) com.apple.mediaservices.amskit.bindings.AndroidViewEvents r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.WebAppearance r2, @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r4, @com.apple.mediaservices.amskit.bindings.WeakHandle @org.bytedeco.javacpp.annotation.Cast({"", "std::weak_ptr<AMSCore::ISandboxedWebHandler>"}) com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler r5);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IView>"})
    public native com.apple.mediaservices.amskit.bindings.IView makeView(@com.apple.mediaservices.amskit.bindings.WeakHandle @org.bytedeco.javacpp.annotation.Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) com.apple.mediaservices.amskit.bindings.AndroidViewEvents r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IWebCameraReaderInfoView>"})
    public native com.apple.mediaservices.amskit.bindings.IWebCameraReaderInfoView makeWebCameraReaderInfoView(@com.apple.mediaservices.amskit.bindings.WeakHandle @org.bytedeco.javacpp.annotation.Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) com.apple.mediaservices.amskit.bindings.AndroidViewEvents r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IWebContainerView>"})
    public native com.apple.mediaservices.amskit.bindings.IWebContainerView makeWebContainerView(@com.apple.mediaservices.amskit.bindings.WeakHandle @org.bytedeco.javacpp.annotation.Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) com.apple.mediaservices.amskit.bindings.AndroidViewEvents r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<std::shared_ptr<AMSCore::IWebSnapshotView> >")
    public native com.apple.mediaservices.amskit.bindings.IWebSnapshotViewTask makeWebSnapshotView(@org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IWebView>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IWebView r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IWebView>"})
    public native com.apple.mediaservices.amskit.bindings.IWebView makeWebView(@com.apple.mediaservices.amskit.bindings.WeakHandle @org.bytedeco.javacpp.annotation.Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) com.apple.mediaservices.amskit.bindings.AndroidViewEvents r1, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::WebClientContext*", "std::shared_ptr<AMSCore::WebClientContext>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.WebClientContext r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::span<const AMSCore::JavaScriptView>"}) com.apple.mediaservices.amskit.bindings.StringSpan r3);
}
