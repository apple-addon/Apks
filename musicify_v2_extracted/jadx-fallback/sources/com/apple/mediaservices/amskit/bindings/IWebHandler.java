package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IWebHandler extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IWebHandler() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public IWebHandler(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public IWebHandler(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocateArray(long r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void didDismissController();

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void didEncodeNetworkRequest(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.HTTPRequest r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void didFinishPurchaseWithResult(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ExpectedPurchaseTaskResult r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::Any>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask didResolveWithResult(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.Cast({"", "std::string"})
    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native java.lang.String getLocalizedString(@org.bytedeco.javacpp.annotation.Cast({"", "const std::string &"}) @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.IWebHandler getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.IWebHandler r0 = new com.apple.mediaservices.amskit.bindings.IWebHandler
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.IWebHandler r1 = (com.apple.mediaservices.amskit.bindings.IWebHandler) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IWebHandler r0 = r0.getPointer(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::Any>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask handleAction(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::AuthenticateResult>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.AuthenticateResultTask handleAuthenticateRequest(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AuthenticateRequest r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::DialogResult>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.DialogResultTask handleDialogRequest(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DialogRequest r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::Any>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.AMSAnyImplTask handleOpenURL(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::WebActions::OpenURL::Type"}) byte r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.UnitTask performSafeTransition();

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.IWebHandler position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.IWebHandler r0 = (com.apple.mediaservices.amskit.bindings.IWebHandler) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IWebHandler r0 = r0.position(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<std::unique_ptr<AMSCore::IPrivacyBundle> >")
    public native com.apple.mediaservices.amskit.bindings.IPrivacyBundleTask presentPrivacySplash(@org.bytedeco.javacpp.annotation.Cast({"", "std::string"}) @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.UnitTask resumeInUIContext();
}
