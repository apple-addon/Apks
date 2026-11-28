package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class Session extends Pointer {
    static {
        Loader.load();
    }

    public Session(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByRef @Const Session session);

    @Name({"close"})
    public native void _close();

    @Name({"get<AMSCore::IAccountProvider>"})
    @SharedPtr
    public native AccountProviderImpl getAccountProvider();

    @Name({"get<AMSCore::IAnisetteProvider>"})
    @SharedPtr
    public native IAnisetteProvider getAnisetteProvider();

    @Name({"get<AMSCore::IExternalAppIntegrityProvider>"})
    @NoException(true)
    @SharedPtr
    public native IExternalAppIntegrityProvider getExternalAppIntegrityProvider();

    @ByVal
    @Name({"get<AMSCore::IFairPlayCoreProvider>"})
    @SharedPtr
    public native FairPlayCoreProviderImpl getFairPlayCoreProvider();

    @Name({"get<AMSCore::IFairPlayDeviceIdentityProvider>"})
    @NoException(true)
    @SharedPtr
    public native FairPlayDeviceIdentityProviderImpl getFairPlayDeviceIdentityProvider();

    @ByVal
    @Name({"get<AMSCore::ITFEProvider>"})
    @SharedPtr
    public native ITFEProvider getITFEProvider();

    @Name({"get<AMSCore::IMescalProvider>"})
    @NoException(true)
    @SharedPtr
    public native MescalProviderImpl getMescalProvider();

    @ByVal
    @Name({"get<AMSCore::IMetricsIdentifierProvider>"})
    @SharedPtr
    public native IMetricsIdentifierProvider getMetricsIdentifierProvider();

    @Name({"get<AMSCore::IMetricsProvider>"})
    @SharedPtr
    public native IMetricsProvider getMetricsProvider();

    @Name({"get<AMSCore::IMetricsSamplingProvider>"})
    @SharedPtr
    public native IMetricsSamplingProvider getMetricsSamplingProvider();

    @ByRef
    @Name({"operator ="})
    public native Session put(@ByRef @Const Session session);

    @Name({"set<AMSCore::IAnisetteProvider>"})
    public native void setAnisetteProvider(@SharedPtr IAnisetteProvider iAnisetteProvider);

    @Name({"set<AMSCore::IExternalAppIntegrityProvider>"})
    public native void setExternalAppIntegrityProvider(@ByVal @SharedPtr IExternalAppIntegrityProvider iExternalAppIntegrityProvider);

    @Name({"set<AMSCore::IFairPlayDeviceIdentityProvider>"})
    public native void setFairPlayDeviceIdentityProvider(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>"}) @SharedPtr FairPlayDeviceIdentityProviderImpl fairPlayDeviceIdentityProviderImpl);

    public Session(@ByRef @Const Session session) {
        super((Pointer) null);
        allocate(session);
    }
}
