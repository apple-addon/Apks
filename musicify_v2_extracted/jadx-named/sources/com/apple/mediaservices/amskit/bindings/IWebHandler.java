package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IWebHandler extends Pointer {
    static {
        Loader.load();
    }

    public IWebHandler() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    @Virtual(true)
    public native void didDismissController();

    @Virtual(true)
    public native void didEncodeNetworkRequest(@ByRef HTTPRequest hTTPRequest);

    @Virtual(true)
    public native void didFinishPurchaseWithResult(@ByVal ExpectedPurchaseTaskResult expectedPurchaseTaskResult);

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::Any>")
    @Virtual(true)
    public native AMSAnyImplTask didResolveWithResult(@ByVal ExpectedAMSAnyMapImpl expectedAMSAnyMapImpl);

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String getLocalizedString(@Cast({"", "const std::string &"}) @StdString String str);

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::Any>")
    @Virtual(true)
    public native AMSAnyImplTask handleAction(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::AuthenticateResult>")
    @Virtual(true)
    public native AuthenticateResultTask handleAuthenticateRequest(@ByVal AuthenticateRequest authenticateRequest);

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::DialogResult>")
    @Virtual(true)
    public native DialogResultTask handleDialogRequest(@ByVal DialogRequest dialogRequest);

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::Any>")
    @Virtual(true)
    public native AMSAnyImplTask handleOpenURL(@ByVal AMSURL amsurl, @Cast({"AMSCore::WebActions::OpenURL::Type"}) byte b10);

    @ByVal
    @StdMove
    @Virtual(true)
    public native UnitTask performSafeTransition();

    @ByVal
    @NoException(true)
    @Virtual(true)
    @StdMove("AMSCore::Task<std::unique_ptr<AMSCore::IPrivacyBundle> >")
    public native IPrivacyBundleTask presentPrivacySplash(@Cast({"", "std::string"}) @StdString String str);

    @ByVal
    @StdMove
    @Virtual(true)
    public native UnitTask resumeInUIContext();

    public IWebHandler(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public IWebHandler getPointer(long j10) {
        return (IWebHandler) new IWebHandler(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public IWebHandler position(long j10) {
        return (IWebHandler) super.position(j10);
    }

    public IWebHandler(Pointer pointer) {
        super(pointer);
    }
}
