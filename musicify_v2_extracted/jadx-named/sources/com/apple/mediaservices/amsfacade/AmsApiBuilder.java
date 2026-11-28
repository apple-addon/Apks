package com.apple.mediaservices.amsfacade;

import android.content.Context;
import com.apple.mediaservices.amsfacade.internal.AmsApiImpl;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AccountProviderOverride;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.ageassurance.NoExternalAgeSignalsProvider;
import com.apple.mediaservices.amskit.device.IDeviceInfo;
import com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption;
import com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider;
import com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider;
import com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider;
import com.apple.mediaservices.amskit.fairplay.IMescalProvider;
import com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider;
import com.apple.mediaservices.amskit.network.IAndroidNetworkProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p234L0.C3423p;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u000104¢\u0006\u0004\b5\u00106J\u001b\u00109\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020807¢\u0006\u0004\b9\u0010:J'\u0010>\u001a\u00020\u00002\u0018\u0010=\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020<07\u0012\u0004\u0012\u00020<0;¢\u0006\u0004\b>\u0010?J\r\u0010A\u001a\u00020@¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010CR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010DR\u0018\u0010\f\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010ER\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010FR\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010GR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010HR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010IR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010JR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010KR\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010LR\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010MR\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010NR\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010OR\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010PR\u001e\u00109\u001a\n\u0012\u0004\u0012\u000208\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010QR\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010RR(\u0010>\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020<07\u0012\u0004\u0012\u00020<0;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010S¨\u0006T"}, m26487d2 = {"Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "info", "bundleInfo", "(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "provider", "networkProvider", "(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "handler", "dialogHandler", "(Lcom/apple/mediaservices/amsfacade/DialogHandler;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;", "mode", "metricsMode", "(Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;", "databaseMode", "(Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "mescalProvider", "(Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "fairPlayDeviceIdentityProvider", "(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;", "fairPlayCoreProvider", "(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;", "option", "anisetteProvider", "(Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "nativeAnisetteProvider", "(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/AccountProviderOverride;", "override", "accountProvider", "(Lcom/apple/mediaservices/amskit/AccountProviderOverride;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo;", "deviceInfo", "(Lcom/apple/mediaservices/amskit/device/IDeviceInfo;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amsfacade/ICloudConfig;", "config", "iCloudConfig", "(Lcom/apple/mediaservices/amsfacade/ICloudConfig;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "externalAppIntegrityProvider", "(Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "environmentProvider", "(Loi/a;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lkotlin/Function1;", "", "wrapper", "pageViewWrapper", "(Loi/q;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "build", "()Lcom/apple/mediaservices/amsfacade/AmsApi;", "Landroid/content/Context;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;", "Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "Lcom/apple/mediaservices/amskit/AccountProviderOverride;", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo;", "Lcom/apple/mediaservices/amsfacade/ICloudConfig;", "Loi/a;", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "Loi/q;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AmsApiBuilder {
    public static final int $stable = 8;
    private AccountProviderOverride accountProvider;
    private AnisetteProviderOption anisetteProvider;
    private AndroidBundleInfo bundleInfo;
    private final Context context;
    private AMSKit.DatabaseMode databaseMode;
    private IDeviceInfo deviceInfo;
    private DialogHandler dialogHandler;
    private InterfaceC21222a<? extends IdMSBagService.Environment> environmentProvider;
    private IExternalAppIntegrityProvider externalAppIntegrityProvider;
    private IFairPlayCoreProvider fairPlayCoreProvider;
    private IFairPlayDeviceIdentityProvider fairPlayDeviceIdentityProvider;
    private ICloudConfig iCloudConfig;
    private IMescalProvider mescalProvider;
    private AMSKit.MetricsMode metricsMode;
    private INativeAnisetteProvider nativeAnisetteProvider;
    private IAndroidNetworkProvider networkProvider;
    private InterfaceC21238q<? super InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>, ? super InterfaceC25604n, ? super Integer, Unit> pageViewWrapper;

    public AmsApiBuilder(Context context) {
        C19981l.m26525g(context, "context");
        Context applicationContext = context.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        this.metricsMode = AMSKit.MetricsMode.Async;
        this.databaseMode = AMSKit.DatabaseMode.FileSystem;
        this.pageViewWrapper = ComposableSingletons$AmsApiBuilderKt.INSTANCE.m32502getLambda1$app_fuseRelease();
    }

    public final AmsApiBuilder accountProvider(AccountProviderOverride override) {
        C19981l.m26525g(override, "override");
        this.accountProvider = override;
        return this;
    }

    public final AmsApiBuilder anisetteProvider(AnisetteProviderOption option) {
        C19981l.m26525g(option, "option");
        this.anisetteProvider = option;
        return this;
    }

    public final AmsApi build() {
        AndroidBundleInfo androidBundleInfo = this.bundleInfo;
        if (androidBundleInfo == null) {
            throw new IllegalArgumentException("bundleInfo is required");
        }
        DialogHandler dialogHandler = this.dialogHandler;
        if (dialogHandler == null) {
            throw new IllegalArgumentException("dialogHandler is required");
        }
        Context context = this.context;
        NoExternalAgeSignalsProvider noExternalAgeSignalsProvider = NoExternalAgeSignalsProvider.INSTANCE;
        IAndroidNetworkProvider aMSOKHTTPNetworkProvider = this.networkProvider;
        if (aMSOKHTTPNetworkProvider == null) {
            aMSOKHTTPNetworkProvider = new AMSOKHTTPNetworkProvider(context, null, 2, null);
        }
        AMSKit.MetricsMode metricsMode = this.metricsMode;
        IAndroidNetworkProvider iAndroidNetworkProvider = aMSOKHTTPNetworkProvider;
        AMSKit.DatabaseMode databaseMode = this.databaseMode;
        IMescalProvider iMescalProvider = this.mescalProvider;
        IFairPlayDeviceIdentityProvider iFairPlayDeviceIdentityProvider = this.fairPlayDeviceIdentityProvider;
        IFairPlayCoreProvider iFairPlayCoreProvider = this.fairPlayCoreProvider;
        IExternalAppIntegrityProvider iExternalAppIntegrityProvider = this.externalAppIntegrityProvider;
        AccountProviderOverride accountProviderOverride = this.accountProvider;
        AnisetteProviderOption anisetteProviderOption = this.anisetteProvider;
        INativeAnisetteProvider iNativeAnisetteProvider = this.nativeAnisetteProvider;
        IDeviceInfo iDeviceInfo = this.deviceInfo;
        if (iDeviceInfo == null) {
            iDeviceInfo = new IDeviceInfo(this.context, null, null, null, null, null, null, null, null, null, null, false, null, 8190, null);
        }
        AMSKit aMSKit = new AMSKit(context, androidBundleInfo, noExternalAgeSignalsProvider, iAndroidNetworkProvider, metricsMode, databaseMode, iMescalProvider, iFairPlayDeviceIdentityProvider, iFairPlayCoreProvider, iExternalAppIntegrityProvider, accountProviderOverride, anisetteProviderOption, iNativeAnisetteProvider, iDeviceInfo, null, null, 49152, null);
        ICloudConfig iCloudConfig = this.iCloudConfig;
        String packageName = this.context.getPackageName();
        C19981l.m26524f(packageName, "getPackageName(...)");
        InterfaceC21222a c3423p = this.environmentProvider;
        if (c3423p == null) {
            c3423p = new C3423p(3);
        }
        AmsApiImpl amsApiImpl = new AmsApiImpl(aMSKit, androidBundleInfo, dialogHandler, iCloudConfig, packageName, c3423p, this.pageViewWrapper);
        AmsApiKt.setAmsApiInstance(amsApiImpl);
        return amsApiImpl;
    }

    public final AmsApiBuilder bundleInfo(AndroidBundleInfo info) {
        C19981l.m26525g(info, "info");
        this.bundleInfo = info;
        return this;
    }

    public final AmsApiBuilder databaseMode(AMSKit.DatabaseMode mode) {
        C19981l.m26525g(mode, "mode");
        this.databaseMode = mode;
        return this;
    }

    public final AmsApiBuilder deviceInfo(IDeviceInfo info) {
        C19981l.m26525g(info, "info");
        this.deviceInfo = info;
        return this;
    }

    public final AmsApiBuilder dialogHandler(DialogHandler handler) {
        C19981l.m26525g(handler, "handler");
        this.dialogHandler = handler;
        return this;
    }

    public final AmsApiBuilder environmentProvider(InterfaceC21222a<? extends IdMSBagService.Environment> provider) {
        C19981l.m26525g(provider, "provider");
        this.environmentProvider = provider;
        return this;
    }

    public final AmsApiBuilder externalAppIntegrityProvider(IExternalAppIntegrityProvider provider) {
        this.externalAppIntegrityProvider = provider;
        return this;
    }

    public final AmsApiBuilder fairPlayCoreProvider(IFairPlayCoreProvider provider) {
        C19981l.m26525g(provider, "provider");
        this.fairPlayCoreProvider = provider;
        return this;
    }

    public final AmsApiBuilder fairPlayDeviceIdentityProvider(IFairPlayDeviceIdentityProvider provider) {
        C19981l.m26525g(provider, "provider");
        this.fairPlayDeviceIdentityProvider = provider;
        return this;
    }

    public final AmsApiBuilder iCloudConfig(ICloudConfig config) {
        C19981l.m26525g(config, "config");
        this.iCloudConfig = config;
        return this;
    }

    public final AmsApiBuilder mescalProvider(IMescalProvider provider) {
        C19981l.m26525g(provider, "provider");
        this.mescalProvider = provider;
        return this;
    }

    public final AmsApiBuilder metricsMode(AMSKit.MetricsMode mode) {
        C19981l.m26525g(mode, "mode");
        this.metricsMode = mode;
        return this;
    }

    public final AmsApiBuilder nativeAnisetteProvider(INativeAnisetteProvider provider) {
        C19981l.m26525g(provider, "provider");
        this.nativeAnisetteProvider = provider;
        return this;
    }

    public final AmsApiBuilder networkProvider(IAndroidNetworkProvider provider) {
        C19981l.m26525g(provider, "provider");
        this.networkProvider = provider;
        return this;
    }

    public final AmsApiBuilder pageViewWrapper(InterfaceC21238q<? super InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>, ? super InterfaceC25604n, ? super Integer, Unit> wrapper) {
        C19981l.m26525g(wrapper, "wrapper");
        this.pageViewWrapper = wrapper;
        return this;
    }
}
