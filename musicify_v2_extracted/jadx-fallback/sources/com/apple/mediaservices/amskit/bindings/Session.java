package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class Session extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public Session(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    public Session(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r1);

    @org.bytedeco.javacpp.annotation.Name({"close"})
    public native void _close();

    @org.bytedeco.javacpp.annotation.Name({"get<AMSCore::IAccountProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl getAccountProvider();

    @org.bytedeco.javacpp.annotation.Name({"get<AMSCore::IAnisetteProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.IAnisetteProvider getAnisetteProvider();

    @org.bytedeco.javacpp.annotation.Name({"get<AMSCore::IExternalAppIntegrityProvider>"})
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider getExternalAppIntegrityProvider();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"get<AMSCore::IFairPlayCoreProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl getFairPlayCoreProvider();

    @org.bytedeco.javacpp.annotation.Name({"get<AMSCore::IFairPlayDeviceIdentityProvider>"})
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl getFairPlayDeviceIdentityProvider();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"get<AMSCore::ITFEProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.ITFEProvider getITFEProvider();

    @org.bytedeco.javacpp.annotation.Name({"get<AMSCore::IMescalProvider>"})
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.MescalProviderImpl getMescalProvider();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"get<AMSCore::IMetricsIdentifierProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider getMetricsIdentifierProvider();

    @org.bytedeco.javacpp.annotation.Name({"get<AMSCore::IMetricsProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.IMetricsProvider getMetricsProvider();

    @org.bytedeco.javacpp.annotation.Name({"get<AMSCore::IMetricsSamplingProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider getMetricsSamplingProvider();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator ="})
    public native com.apple.mediaservices.amskit.bindings.Session put(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r1);

    @org.bytedeco.javacpp.annotation.Name({"set<AMSCore::IAnisetteProvider>"})
    public native void setAnisetteProvider(@org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IAnisetteProvider r1);

    @org.bytedeco.javacpp.annotation.Name({"set<AMSCore::IExternalAppIntegrityProvider>"})
    public native void setExternalAppIntegrityProvider(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider r1);

    @org.bytedeco.javacpp.annotation.Name({"set<AMSCore::IFairPlayDeviceIdentityProvider>"})
    public native void setFairPlayDeviceIdentityProvider(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl r1);
}
