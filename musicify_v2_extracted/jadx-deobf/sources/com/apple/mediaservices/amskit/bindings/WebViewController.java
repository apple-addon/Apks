package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class WebViewController extends ViewController {
    static {
        Loader.load();
    }

    public WebViewController(Pointer pointer) {
        super(pointer);
    }

    @Name({"static_cast<AMSCore::IWebActionRunnerHandler*>"})
    @Namespace
    public static native IWebActionRunnerHandler asIWebActionRunnerHandler(WebViewController webViewController);

    @Name({"static_cast<AMSCore::IWebPresentationHandler*>"})
    @Namespace
    public static native IWebPresentationHandler asIWebPresentationHandler(WebViewController webViewController);

    @ByVal
    @SharedPtr
    public static native WebViewController make(@ByRef @Const Session session, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal BagService bagService, @ByRef @Const @SharedPtr IdMSBagService idMSBagService, @WeakPtr @ByVal IWebHandler iWebHandler, @ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewFactory>"}) @SharedPtr IViewFactory iViewFactory);

    @ByVal
    @SharedPtr
    public static native WebViewController make(@ByRef @Const Session session, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal BagService bagService, @ByRef @Const @SharedPtr IdMSBagService idMSBagService, @WeakPtr @ByVal IWebHandler iWebHandler, @ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewFactory>"}) @SharedPtr IViewFactory iViewFactory, @Optional WebAppearance webAppearance);

    public native void actionDidEncodeNetworkRequest(@ByRef HTTPRequest hTTPRequest);

    public native void actionDidFinishPurchaseWithResult(@ByVal ExpectedPurchaseTaskResult expectedPurchaseTaskResult);

    @ByVal
    public native AMSAnyImplTask actionDidResolveWithResult(@ByVal ExpectedAMSAnyMapImpl expectedAMSAnyMapImpl);

    public IWebActionRunnerHandler asIWebActionRunnerHandler() {
        return asIWebActionRunnerHandler(this);
    }

    public IWebPresentationHandler asIWebPresentationHandler() {
        return asIWebPresentationHandler(this);
    }

    public native void didDismissController();

    @ByRef
    @Const
    public native WebAppearance getAppearance();

    @ByRef
    @Const
    public native BagService getBagService();

    @ByRef
    @Const
    @SharedPtr
    public native WebClientContext getContext();

    @ByVal
    public native AMSAnyImplTask handleAction(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    public native AuthenticateResultTask handleAuthenticateRequest(@ByVal AuthenticateRequest authenticateRequest, @Cast({"bool"}) boolean z10);

    @ByVal
    public native DialogResultTask handleDialogRequest(@ByVal DialogRequest dialogRequest, @Cast({"bool"}) boolean z10);

    @ByVal
    public native AMSAnyImplTask handleOpenURL(@ByVal AMSURL amsurl, @Cast({"AMSCore::WebActions::OpenURL::Type"}) byte b10);

    @ByVal
    @StdMove
    public native UnitTask loadBagValue(@ByVal @StdString String str);

    @ByVal
    @StdMove
    public native UnitTask loadBagValue(@ByVal @StdString String str, @ByVal(nullValue = "AMSCore::AnyMap{}") AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    @StdMove
    public native UnitTask loadIdMSBagValue(@StdString String str);

    @ByVal
    @StdMove
    public native UnitTask loadIdMSBagValue(@StdString String str, @ByVal(nullValue = "AMSCore::AnyMap{}") AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    @StdMove
    public native UnitTask loadIdMSBagValue(@StdString BytePointer bytePointer);

    @ByVal
    @StdMove
    public native UnitTask loadIdMSBagValue(@StdString BytePointer bytePointer, @ByVal(nullValue = "AMSCore::AnyMap{}") AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    @StdMove
    public native UnitTask loadURL(@ByVal AMSURL amsurl);

    @ByVal
    @StdMove
    public native UnitTask loadURL(@ByVal AMSURL amsurl, @ByVal(nullValue = "AMSCore::AnyMap{}") AMSAnyMapImpl aMSAnyMapImpl);

    public native void onPropertiesChanged();

    @Override // com.apple.mediaservices.amskit.bindings.ViewController, com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewWillAppear(@Cast({"bool"}) boolean z10);
}
