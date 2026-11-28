package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IWebView extends com.apple.mediaservices.amskit.bindings.IView {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IWebView(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.UnitTask awaitNextStablePresentationUpdate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    public native com.apple.mediaservices.amskit.bindings.UnitTask callAsyncJavaScript(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::string"}) @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::Any>")
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask evaluateJavaScript(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::string"}) @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native boolean getIsContentLoaded();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.Cast({"", "AMSCore::Task<std::string>"})
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<std::string>")
    public native com.apple.mediaservices.amskit.bindings.StringTask getTintColor();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.UnitTask loadRequest(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::HTTPRequest>"}) @org.bytedeco.javacpp.annotation.ByPtr com.apple.mediaservices.amskit.bindings.HTTPRequest r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::HTTPResponse") @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::HTTPResponse>"}) @org.bytedeco.javacpp.annotation.ByPtr com.apple.mediaservices.amskit.bindings.HTTPResponse r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<std::shared_ptr<AMSCore::WebJSResponse> >")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.WebJSResponseTask sendJSRequest(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::WebJSRequest>"}) @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::WebJSRequest") com.apple.mediaservices.amskit.bindings.WebJSRequest r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setIsContentLoaded();

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setUpRefreshControl();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.IViewTask takeSnapshot();

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void tearDownRefreshControl();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.UnitTask updateUserScripts(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringVector r1);
}
