package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amskit.network.IHandlerAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class WebClientContext extends Pointer {
    static {
        Loader.load();
    }

    public WebClientContext(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    @StdMove
    public native UnitTask awaitBootstrapComplete();

    @ByVal
    @StdMove
    public native UnitTask awaitBootstrapComplete(@ByVal(nullValue = "std::chrono::milliseconds(std::chrono::seconds{30})") Chrono.Milliseconds milliseconds);

    @ByVal
    @SharedPtr
    public native WebClientContext get();

    @ByRef
    @SharedPtr
    @Const
    @ByPtr
    public native MediaAccountAdaptor getAccount();

    @ByVal
    public native MediaAccountAdaptorTask getAccountFromIdentity(@ByVal AccountIdentityImpl accountIdentityImpl);

    @ByVal
    public native MediaAccountAdaptorTask getAccountFromJSAccount(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByRef
    @SharedPtr
    @Const
    @ByPtr
    public native IBag getBag();

    @ByVal
    @NoException(true)
    public native BagService getBagService();

    @ByRef
    @Const
    public native AMSAnyMapImpl getClientOptions();

    @ByRef
    public native WebFlowController getFlowController();

    @ByRef
    public native IHTTPHeaderMap getHeaders();

    @ByVal
    @NoException(true)
    @SharedPtr
    public native IdMSBagService getIdMSBagService();

    @Optional
    public native AMSURL getInitialURL();

    @Cast({"bool"})
    public native boolean getIsBootstrapComplete();

    @Cast({"bool"})
    public native boolean getLoadUsingPlatformWebView();

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getLogKey();

    @ByRef
    public native AMSAnyMapImpl getMetricsOverlay();

    @ByRef
    @Const
    @SharedPtr
    public native IHandlerAdaptor getNetworkRequestHandler();

    @ByRef
    public native AMSAnyMapImpl getPerformanceMetricsOverlay();

    @Cast({"bool"})
    public native boolean getReducedMemoryMode();

    @ByRef
    @Const
    public native Session getSession();

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getVersion();

    @WeakPtr
    @ByRef
    @Const
    public native IWebHandler getWebHandler();

    @ByRef
    public native WebJSDataProvider getWebJSDataProvider();

    @WeakPtr
    public native WebPageViewController getWebPage();

    @ByVal
    public native AMSAnyMapImpl makeJSAccountFromAccount(@ByRef @SharedPtr @Const @ByPtr MediaAccountAdaptor mediaAccountAdaptor);

    public native void onPropertiesChanged();

    @ByVal
    @StdMove
    public native UnitTask reloadAccount();

    @ByVal
    @StdMove
    public native UnitTask setAccount(@ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor);

    public native void setBag(@ByVal @ByPtr @SharedPtr IBag iBag);

    public native void setClientOptions(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

    public native void setLoadUsingPlatformWebView(@Cast({"bool"}) boolean z10);

    public native void setMetricsOverlay(@ByVal AMSAnyMapImpl aMSAnyMapImpl);
}
