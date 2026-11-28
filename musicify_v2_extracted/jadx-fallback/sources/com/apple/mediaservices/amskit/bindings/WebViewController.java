package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class WebViewController extends com.apple.mediaservices.amskit.bindings.ViewController {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public WebViewController(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"static_cast<AMSCore::IWebActionRunnerHandler*>"})
    @org.bytedeco.javacpp.annotation.Namespace
    public static native com.apple.mediaservices.amskit.bindings.IWebActionRunnerHandler asIWebActionRunnerHandler(com.apple.mediaservices.amskit.bindings.WebViewController r0);

    @org.bytedeco.javacpp.annotation.Name({"static_cast<AMSCore::IWebPresentationHandler*>"})
    @org.bytedeco.javacpp.annotation.Namespace
    public static native com.apple.mediaservices.amskit.bindings.IWebPresentationHandler asIWebPresentationHandler(com.apple.mediaservices.amskit.bindings.WebViewController r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.bindings.WebViewController make(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r3, @com.apple.mediaservices.amskit.bindings.WeakPtr @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IWebHandler r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IViewFactory>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IViewFactory r5);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.SharedPtr
    public static native com.apple.mediaservices.amskit.bindings.WebViewController make(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IdMSBagService r3, @com.apple.mediaservices.amskit.bindings.WeakPtr @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IWebHandler r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IViewFactory>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IViewFactory r5, @org.bytedeco.javacpp.annotation.Optional com.apple.mediaservices.amskit.bindings.WebAppearance r6);

    public native void actionDidEncodeNetworkRequest(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.HTTPRequest r1);

    public native void actionDidFinishPurchaseWithResult(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ExpectedPurchaseTaskResult r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask actionDidResolveWithResult(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r1);

    public com.apple.mediaservices.amskit.bindings.IWebActionRunnerHandler asIWebActionRunnerHandler() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IWebActionRunnerHandler r0 = asIWebActionRunnerHandler(r0)
            return r0
    }

    public com.apple.mediaservices.amskit.bindings.IWebPresentationHandler asIWebPresentationHandler() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IWebPresentationHandler r0 = asIWebPresentationHandler(r0)
            return r0
    }

    public native void didDismissController();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.WebAppearance getAppearance();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.BagService getBagService();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.WebClientContext getContext();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask handleAction(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.AuthenticateResultTask handleAuthenticateRequest(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AuthenticateRequest r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.DialogResultTask handleDialogRequest(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DialogRequest r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask handleOpenURL(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::WebActions::OpenURL::Type"}) byte r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask loadBagValue(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask loadBagValue(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "AMSCore::AnyMap{}") com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask loadIdMSBagValue(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask loadIdMSBagValue(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "AMSCore::AnyMap{}") com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask loadIdMSBagValue(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask loadIdMSBagValue(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "AMSCore::AnyMap{}") com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask loadURL(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask loadURL(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "AMSCore::AnyMap{}") com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2);

    public native void onPropertiesChanged();

    @Override // com.apple.mediaservices.amskit.bindings.ViewController, com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewWillAppear(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);
}
