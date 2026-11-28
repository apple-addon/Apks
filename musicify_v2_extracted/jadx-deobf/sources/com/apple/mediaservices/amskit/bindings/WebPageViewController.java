package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class WebPageViewController extends ViewController {
    static {
        Loader.load();
    }

    public WebPageViewController(Pointer pointer) {
        super(pointer);
    }

    @Name({"static_cast<AMSCore::IWebPagePresenter*>"})
    @Namespace
    public static native IWebPagePresenter asIWebPagePresenter(WebPageViewController webPageViewController);

    @SharedPtr
    public static native WebPageViewController make(@ByRef @Const @SharedPtr WebClientContext webClientContext);

    public IWebPagePresenter asIWebPagePresenter() {
        return asIWebPagePresenter(this);
    }

    @ByRef
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IWebView>"})
    @Const
    public native IWebView getWebView();

    @ByVal
    @StdMove
    public native UnitTask loadRequest(@ByVal @SharedPtr @Cast({"", "std::shared_ptr<AMSCore::HTTPRequest>"}) @ByPtr HTTPRequest hTTPRequest);

    @Override // com.apple.mediaservices.amskit.bindings.ViewController, com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewDidAppear(@Cast({"bool"}) boolean z10);

    @Override // com.apple.mediaservices.amskit.bindings.ViewController, com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewWillAppear(@Cast({"bool"}) boolean z10);
}
