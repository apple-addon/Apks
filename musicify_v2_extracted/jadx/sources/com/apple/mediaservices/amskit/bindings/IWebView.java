package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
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
public class IWebView extends IView {
    static {
        Loader.load();
    }

    public IWebView(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    @StdMove("AMSCore::Task<>")
    @Virtual(true)
    public native UnitTask awaitNextStablePresentationUpdate();

    @ByVal
    @NoException(true)
    @Virtual(true)
    @StdMove("AMSCore::Task<>")
    public native UnitTask callAsyncJavaScript(@ByVal @Cast({"", "std::string"}) @StdString String str, @ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    @NoException(true)
    @Virtual(true)
    @StdMove("AMSCore::Task<AMSCore::Any>")
    public native AMSAnyImplTask evaluateJavaScript(@ByVal @Cast({"", "std::string"}) @StdString String str);

    @Cast({"bool"})
    @Virtual(true)
    public native boolean getIsContentLoaded();

    @ByVal
    @Virtual(true)
    @Cast({"", "AMSCore::Task<std::string>"})
    @StdMove("AMSCore::Task<std::string>")
    public native StringTask getTintColor();

    @ByVal
    @StdMove("AMSCore::Task<>")
    @Virtual(true)
    public native UnitTask loadRequest(@ByVal @SharedPtr @Cast({"", "std::shared_ptr<AMSCore::HTTPRequest>"}) @ByPtr HTTPRequest hTTPRequest, @ByVal @SharedPtr("const AMSCore::HTTPResponse") @Cast({"", "std::shared_ptr<const AMSCore::HTTPResponse>"}) @ByPtr HTTPResponse hTTPResponse);

    @ByVal
    @StdMove("AMSCore::Task<std::shared_ptr<AMSCore::WebJSResponse> >")
    @Virtual(true)
    public native WebJSResponseTask sendJSRequest(@ByVal @Cast({"", "std::shared_ptr<const AMSCore::WebJSRequest>"}) @SharedPtr("const AMSCore::WebJSRequest") WebJSRequest webJSRequest);

    @Virtual(true)
    public native void setIsContentLoaded();

    @Virtual(true)
    public native void setUpRefreshControl();

    @ByVal
    @StdMove
    @Virtual(true)
    public native IViewTask takeSnapshot();

    @Virtual(true)
    public native void tearDownRefreshControl();

    @ByVal
    @StdMove("AMSCore::Task<>")
    @Virtual(true)
    public native UnitTask updateUserScripts(@ByVal StringVector stringVector);
}
