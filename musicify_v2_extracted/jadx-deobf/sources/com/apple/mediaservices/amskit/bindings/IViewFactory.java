package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IViewFactory extends Pointer {
    static {
        Loader.load();
    }

    public IViewFactory(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IActivityIndicatorView>"})
    public native IActivityIndicatorView makeActivityIndicatorView();

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"})
    public native IBarButtonItem makeBackBarButtonItem();

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IBarButtonItem>"})
    public native IBarButtonItem makeBarButtonItem(@Cast({"", "std::shared_ptr<AMSCore::WebButtonModel>"}) @SharedPtr WebButtonModel webButtonModel, @Cast({"", "std::shared_ptr<AMSCore::WebNavigationBarModel>"}) @SharedPtr WebNavigationBarModel webNavigationBarModel, @ByVal @Cast({"", "AMSCore::ViewAction"}) ViewAction viewAction);

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IViewColor>"})
    public native IViewColor makeColorFromName(@Cast({"AMSCore::ColorName"}) int i10);

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IViewColor>"})
    public native IViewColor makeColorFromRGBA(@ByVal @Cast({"std::byte", "std::byte"}) byte b10, @ByVal @Cast({"std::byte", "std::byte"}) byte b11, @ByVal @Cast({"std::byte", "std::byte"}) byte b12, @ByVal @Cast({"std::byte", "std::byte"}) byte b13);

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IErrorView>"})
    public native IErrorView makeErrorView(@WeakHandle @Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) AndroidViewEvents androidViewEvents, @ByVal ViewRect viewRect, @Const @StdString String str);

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IMessageLoadingView>"})
    public native IMessageLoadingView makeMessageLoadingView();

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::INavigationBar>"})
    public native INavigationBar makeNavigationBar();

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::INavigationView>"})
    public native INavigationView makeNavigationView(@WeakHandle @Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) AndroidViewEvents androidViewEvents);

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::ISandboxedWebView>"})
    public native ISandboxedWebView makeSandboxedWebView(@WeakHandle @Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) AndroidViewEvents androidViewEvents, @ByRef @Const WebAppearance webAppearance, @Const @StdString String str, @ByRef @Const AMSAnyMapImpl aMSAnyMapImpl, @WeakHandle @Cast({"", "std::weak_ptr<AMSCore::ISandboxedWebHandler>"}) AndroidSandboxedWebHandler androidSandboxedWebHandler);

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IView>"})
    public native IView makeView(@WeakHandle @Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) AndroidViewEvents androidViewEvents);

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IWebCameraReaderInfoView>"})
    public native IWebCameraReaderInfoView makeWebCameraReaderInfoView(@WeakHandle @Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) AndroidViewEvents androidViewEvents);

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IWebContainerView>"})
    public native IWebContainerView makeWebContainerView(@WeakHandle @Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) AndroidViewEvents androidViewEvents);

    @ByVal
    @NoException(true)
    @Virtual(true)
    @StdMove("AMSCore::Task<std::shared_ptr<AMSCore::IWebSnapshotView> >")
    public native IWebSnapshotViewTask makeWebSnapshotView(@Cast({"", "std::shared_ptr<AMSCore::IWebView>"}) @SharedPtr IWebView iWebView);

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IWebView>"})
    public native IWebView makeWebView(@WeakHandle @Cast({"", "std::weak_ptr<AMSCore::IViewEvents>"}) AndroidViewEvents androidViewEvents, @Cast({"AMSCore::WebClientContext*", "std::shared_ptr<AMSCore::WebClientContext>"}) @SharedPtr WebClientContext webClientContext, @ByVal @Cast({"", "std::span<const AMSCore::JavaScriptView>"}) StringSpan stringSpan);
}
