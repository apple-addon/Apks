package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class WebClientContext extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public WebClientContext(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask awaitBootstrapComplete();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask awaitBootstrapComplete(@org.bytedeco.javacpp.annotation.ByVal(nullValue = "std::chrono::milliseconds(std::chrono::seconds{30})") com.apple.mediaservices.amskit.bindings.Chrono.Milliseconds r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.WebClientContext get();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.ByPtr
    public native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor getAccount();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask getAccountFromIdentity(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask getAccountFromJSAccount(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.ByPtr
    public native com.apple.mediaservices.amskit.bindings.IBag getBag();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    public native com.apple.mediaservices.amskit.bindings.BagService getBagService();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getClientOptions();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.WebFlowController getFlowController();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap getHeaders();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.IdMSBagService getIdMSBagService();

    @org.bytedeco.javacpp.annotation.Optional
    public native com.apple.mediaservices.amskit.bindings.AMSURL getInitialURL();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsBootstrapComplete();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getLoadUsingPlatformWebView();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String getLogKey();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getMetricsOverlay();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.network.IHandlerAdaptor getNetworkRequestHandler();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getPerformanceMetricsOverlay();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getReducedMemoryMode();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.Session getSession();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String getVersion();

    @com.apple.mediaservices.amskit.bindings.WeakPtr
    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.IWebHandler getWebHandler();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.WebJSDataProvider getWebJSDataProvider();

    @com.apple.mediaservices.amskit.bindings.WeakPtr
    public native com.apple.mediaservices.amskit.bindings.WebPageViewController getWebPage();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl makeJSAccountFromAccount(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.SharedPtr @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.ByPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1);

    public native void onPropertiesChanged();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask reloadAccount();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask setAccount(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1);

    public native void setBag(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r1);

    public native void setClientOptions(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    public native void setLoadUsingPlatformWebView(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    public native void setMetricsOverlay(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);
}
