package com.apple.mediaservices.amskit;

import ai.C8537n;
import android.content.Context;
import com.apple.android.music.common.views.C12097N0;
import com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider;
import com.apple.mediaservices.amskit.ageassurance.TestingOnlyAgeSignalsApi;
import com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.BuiltInAnisetteProvider;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor;
import com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderAdaptor;
import com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl;
import com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor;
import com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl;
import com.apple.mediaservices.amskit.bindings.IAnisetteProvider;
import com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider;
import com.apple.mediaservices.amskit.bindings.IMetricsProvider;
import com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider;
import com.apple.mediaservices.amskit.bindings.ITFEProvider;
import com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor;
import com.apple.mediaservices.amskit.bindings.MescalProviderImpl;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.SessionBuilder;
import com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl;
import com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.device.IDeviceInfo;
import com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor;
import com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption;
import com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider;
import com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider;
import com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider;
import com.apple.mediaservices.amskit.fairplay.IMescalProvider;
import com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider;
import com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor;
import com.apple.mediaservices.amskit.logging.Logger;
import com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider;
import com.apple.mediaservices.amskit.network.IAndroidNetworkProvider;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C17167h0;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0349b;
import p034Bc.C0350c;
import p034Bc.C0351d;
import p149Gj.C1725p;
import p279N5.C3874b0;
import p292Nj.C4050F;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p293O.C4254u;
import p326Pb.C4601c;
import p345Q9.C4767k;
import p377S.C5602k;
import p388Sa.C5820y;
import p388Sa.C5821z;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p558b0.C9733x1;
import p625ei.InterfaceC18310e;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 r2\u00060\u0001j\u0002`\u0002:\u0003strB¡\u0001\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&B±\u0001\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010(B)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b%\u0010)B!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b%\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0007H\u0007¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020,H\u0016¢\u0006\u0004\b/\u00100J\r\u00102\u001a\u000201¢\u0006\u0004\b2\u00103J)\u00107\u001a\u00028\u0000\"\u0004\b\u0000\u001042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00028\u000005H\u0002¢\u0006\u0004\b7\u00108R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\"\u001a\u00020!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010$\u001a\u00020#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010B\u001a\u0004\bC\u0010DR\u0018\u0010E\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0011\u0010L\u001a\u00020I8F¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bM\u0010NR\u001c\u0010S\u001a\n P*\u0004\u0018\u00010O0O8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u001c\u0010W\u001a\n P*\u0004\u0018\u00010T0T8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u001c\u0010\u0018\u001a\n P*\u0004\u0018\u00010X0X8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u001c\u0010\u0010\u001a\n P*\u0004\u0018\u00010[0[8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u001c\u0010'\u001a\n P*\u0004\u0018\u00010^0^8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u001c\u0010\u0012\u001a\n P*\u0004\u0018\u00010a0a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u001c\u0010\u0016\u001a\n P*\u0004\u0018\u00010d0d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u001c\u0010\u001a\u001a\n P*\u0004\u0018\u00010g0g8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u001c\u0010m\u001a\n P*\u0004\u0018\u00010j0j8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u001c\u0010q\u001a\n P*\u0004\u0018\u00010n0n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006u"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSKit;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;", "externalAgeSignalsProvider", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "networkProvider", "Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;", "metricsMode", "Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;", "databaseMode", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "mescalProvider", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "fairPlayDeviceIdentityProvider", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;", "clientFairPlayCoreProvider", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "externalAppIntegrityProvider", "Lcom/apple/mediaservices/amskit/AccountProviderOverride;", "accountProvider", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;", "anisetteProvider", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "anisetteV3Provider", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo;", "deviceInfo", "Lcom/apple/mediaservices/amskit/logging/Logger$Level;", "logLevel", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AndroidOptions;", "androidOptions", "<init>", "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;LNj/G;Lcom/apple/mediaservices/amskit/AndroidOptions;)V", "fairPlayCoreProvider", "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;Lcom/apple/mediaservices/amskit/AndroidOptions;)V", "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;)V", "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;)V", "provider", "", "overrideExternalAgeSignalsProvider", "(Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;)V", "close", "()V", "Lcom/apple/mediaservices/amskit/bindings/Session;", "getSessionOrThrow", "()Lcom/apple/mediaservices/amskit/bindings/Session;", "T", "Lkotlin/Function1;", "cb", "withShutdownCheck", "(Loi/l;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "getBundleInfo", "()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo;", "getDeviceInfo", "()Lcom/apple/mediaservices/amskit/device/IDeviceInfo;", "LNj/G;", "getScope$AMSKit_fullRelease", "()LNj/G;", "Lcom/apple/mediaservices/amskit/AndroidOptions;", "getAndroidOptions$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AndroidOptions;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "_externalAgeSignalsProvider", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;", "Lcom/apple/mediaservices/amskit/BillingMode;", "getBillingMode", "()Lcom/apple/mediaservices/amskit/BillingMode;", "billingMode", "getExternalAgeSignalsProvider", "()Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;", "kotlin.jvm.PlatformType", "getNativeMetricsProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;", "nativeMetricsProvider", "Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;", "getSamplingProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;", "samplingProvider", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;", "getAccountProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;", "Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "getMescalProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;", "getFairPlayCoreProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;", "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "getFairPlayDeviceIdentityProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;", "getExternalAppIntegrityProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;", "Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;", "getAnisetteProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;", "Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;", "getItfeProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;", "itfeProvider", "Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;", "getMetricsIdentifierProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;", "metricsIdentifierProvider", "Companion", "MetricsMode", "DatabaseMode", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSKit implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "AMSKit";
    private static final String[] libToLoad = {"c++_shared", TAG};
    private volatile ExternalAgeSignalsProvider _externalAgeSignalsProvider;
    private final AndroidOptions androidOptions;
    private final AndroidBundleInfo bundleInfo;
    private final IDeviceInfo deviceInfo;
    private final InterfaceC4052G scope;
    private Session session;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSKit$Companion;", "", "<init>", "()V", "TAG", "", "libToLoad", "", "[Ljava/lang/String;", "init", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final void init() {
            for (String str : AMSKit.libToLoad) {
                System.loadLibrary(str);
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;", "", "<init>", "(Ljava/lang/String;I)V", "InMemory", "FileSystem", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum DatabaseMode {
        InMemory,
        FileSystem;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<DatabaseMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;", "", "<init>", "(Ljava/lang/String;I)V", "Disabled", "Async", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum MetricsMode {
        Disabled,
        Async;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<MetricsMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DatabaseMode.values().length];
            try {
                iArr[DatabaseMode.InMemory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DatabaseMode.FileSystem.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AMSKit(Context context, AndroidBundleInfo bundleInfo, ExternalAgeSignalsProvider externalAgeSignalsProvider, IAndroidNetworkProvider networkProvider, MetricsMode metricsMode, DatabaseMode databaseMode, IMescalProvider iMescalProvider, IFairPlayDeviceIdentityProvider iFairPlayDeviceIdentityProvider, IFairPlayCoreProvider iFairPlayCoreProvider, IExternalAppIntegrityProvider iExternalAppIntegrityProvider, AccountProviderOverride accountProviderOverride, AnisetteProviderOption anisetteProviderOption, INativeAnisetteProvider iNativeAnisetteProvider, IDeviceInfo deviceInfo, Logger.Level logLevel, InterfaceC4052G scope, AndroidOptions androidOptions) throws Exception {
        Pair pair;
        C19981l.m26525g(context, "context");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        C19981l.m26525g(externalAgeSignalsProvider, "externalAgeSignalsProvider");
        C19981l.m26525g(networkProvider, "networkProvider");
        C19981l.m26525g(metricsMode, "metricsMode");
        C19981l.m26525g(databaseMode, "databaseMode");
        C19981l.m26525g(deviceInfo, "deviceInfo");
        C19981l.m26525g(logLevel, "logLevel");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(androidOptions, "androidOptions");
        this.bundleInfo = bundleInfo;
        this.deviceInfo = deviceInfo;
        this.scope = scope;
        this.androidOptions = androidOptions;
        this._externalAgeSignalsProvider = externalAgeSignalsProvider;
        int i10 = WhenMappings.$EnumSwitchMapping$0[databaseMode.ordinal()];
        if (i10 == 1) {
            pair = new Pair("", "");
        } else {
            if (i10 != 2) {
                throw new C8537n();
            }
            File databasePath = context.getDatabasePath("structured_data.db");
            _init_$lambda$1(databasePath);
            File databasePath2 = context.getDatabasePath("data.db");
            _init_$lambda$1(databasePath2);
            pair = new Pair(databasePath.getPath(), databasePath2.getPath());
        }
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        INSTANCE.init();
        Logger.INSTANCE.get().setLoggingLevel(logLevel);
        SessionBuilder sessionBuilder = new SessionBuilder();
        AndroidHTTPProvider androidHTTPProvider = new AndroidHTTPProvider(networkProvider, scope);
        try {
            sessionBuilder.setHTTPProvider(androidHTTPProvider);
            Unit unit = Unit.f64582a;
            androidHTTPProvider.close();
            if (iMescalProvider != null) {
                MescalProviderAdaptor mescalProviderAdaptor = new MescalProviderAdaptor(scope, iMescalProvider);
                try {
                    sessionBuilder.setMescalProvider(mescalProviderAdaptor);
                    mescalProviderAdaptor.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C3874b0.m5957b(mescalProviderAdaptor, th2);
                        throw th3;
                    }
                }
            }
            if (iFairPlayCoreProvider != null) {
                FairPlayCoreProviderAdaptor fairPlayCoreProviderAdaptor = new FairPlayCoreProviderAdaptor(iFairPlayCoreProvider);
                try {
                    sessionBuilder.setFairPlayCoreProvider(fairPlayCoreProviderAdaptor);
                    fairPlayCoreProviderAdaptor.close();
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        C3874b0.m5957b(fairPlayCoreProviderAdaptor, th4);
                        throw th5;
                    }
                }
            }
            if (iFairPlayDeviceIdentityProvider != null) {
                FairPlayDeviceIdentityProviderAdaptor fairPlayDeviceIdentityProviderAdaptor = new FairPlayDeviceIdentityProviderAdaptor(scope, iFairPlayDeviceIdentityProvider);
                try {
                    sessionBuilder.setFairPlayDeviceIdentityProvider(fairPlayDeviceIdentityProviderAdaptor);
                    fairPlayDeviceIdentityProviderAdaptor.close();
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        C3874b0.m5957b(fairPlayDeviceIdentityProviderAdaptor, th6);
                        throw th7;
                    }
                }
            }
            if (iExternalAppIntegrityProvider != null) {
                ExternalAppIntegrityProviderAdaptor externalAppIntegrityProviderAdaptor = new ExternalAppIntegrityProviderAdaptor(scope, iExternalAppIntegrityProvider);
                try {
                    sessionBuilder.setExternalAppIntegrityProvider(externalAppIntegrityProviderAdaptor);
                    externalAppIntegrityProviderAdaptor.close();
                } catch (Throwable th8) {
                    try {
                        throw th8;
                    } catch (Throwable th9) {
                        C3874b0.m5957b(externalAppIntegrityProviderAdaptor, th8);
                        throw th9;
                    }
                }
            }
            if (accountProviderOverride != null) {
                sessionBuilder.setAccountProvider(new ObservableAccountProviderAdaptor(scope, accountProviderOverride.getAccountProvider(), accountProviderOverride.getAccountChangedSubject()));
            }
            Session orThrow = sessionBuilder.make(deviceInfo.getDeviceId(), deviceInfo.getBuildVersion(), deviceInfo.getHardwareType(), deviceInfo.getPlatformName(), deviceInfo.getMachineName(), deviceInfo.getPlatformVersion(), deviceInfo.getManufacturer(), deviceInfo.getModel(), deviceInfo.getStableIdentifier(), deviceInfo.getApplicationId(), BundleInfoWrapper.INSTANCE.make(bundleInfo), str, str2, metricsMode == MetricsMode.Disabled, (byte) deviceInfo.getBuildType().getType(), deviceInfo.isDiagnosticsSubmissionAllowed()).toExpected().getOrThrow();
            if (anisetteProviderOption instanceof AnisetteProviderOption.AnisetteProvider) {
                orThrow.setAnisetteProvider(new AnisetteProviderAdaptor(((AnisetteProviderOption.AnisetteProvider) anisetteProviderOption).getAnisetteProvider$AMSKit_fullRelease(), scope));
            } else if (anisetteProviderOption instanceof AnisetteProviderOption.BuiltInAnisetteProvider) {
                NativeAnisetteProviderAdaptor nativeAnisetteProviderAdaptor = new NativeAnisetteProviderAdaptor(((AnisetteProviderOption.BuiltInAnisetteProvider) anisetteProviderOption).getNativeAnisette$AMSKit_fullRelease());
                try {
                    orThrow.setAnisetteProvider(new BuiltInAnisetteProvider(orThrow, nativeAnisetteProviderAdaptor));
                    nativeAnisetteProviderAdaptor.close();
                } catch (Throwable th10) {
                    try {
                        throw th10;
                    } catch (Throwable th11) {
                        C3874b0.m5957b(nativeAnisetteProviderAdaptor, th10);
                        throw th11;
                    }
                }
            } else if (anisetteProviderOption != null) {
                throw new C8537n();
            }
            if (iNativeAnisetteProvider != null) {
                NativeAnisetteProviderAdaptor nativeAnisetteProviderAdaptor2 = new NativeAnisetteProviderAdaptor(iNativeAnisetteProvider);
                try {
                    AppleMediaServicesCore.makeAnisetteV3Provider(orThrow, nativeAnisetteProviderAdaptor2);
                    nativeAnisetteProviderAdaptor2.close();
                } catch (Throwable th12) {
                    try {
                        throw th12;
                    } catch (Throwable th13) {
                        C3874b0.m5957b(nativeAnisetteProviderAdaptor2, th12);
                        throw th13;
                    }
                }
            }
            this.session = orThrow;
        } catch (Throwable th14) {
            try {
                throw th14;
            } catch (Throwable th15) {
                C3874b0.m5957b(androidHTTPProvider, th14);
                throw th15;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccountProviderImpl _get_accountProvider_$lambda$13(Session it) {
        C19981l.m26525g(it, "it");
        return it.getAccountProvider();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IAnisetteProvider _get_anisetteProvider_$lambda$18(Session it) {
        C19981l.m26525g(it, "it");
        return it.getAnisetteProvider();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider _get_externalAppIntegrityProvider_$lambda$17(Session it) {
        C19981l.m26525g(it, "it");
        return it.getExternalAppIntegrityProvider();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FairPlayCoreProviderImpl _get_fairPlayCoreProvider_$lambda$15(Session it) {
        C19981l.m26525g(it, "it");
        return it.getFairPlayCoreProvider();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FairPlayDeviceIdentityProviderImpl _get_fairPlayDeviceIdentityProvider_$lambda$16(Session it) {
        C19981l.m26525g(it, "it");
        return it.getFairPlayDeviceIdentityProvider();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ITFEProvider _get_itfeProvider_$lambda$19(Session it) {
        C19981l.m26525g(it, "it");
        return it.getITFEProvider();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MescalProviderImpl _get_mescalProvider_$lambda$14(Session it) {
        C19981l.m26525g(it, "it");
        return it.getMescalProvider();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IMetricsIdentifierProvider _get_metricsIdentifierProvider_$lambda$20(Session it) {
        C19981l.m26525g(it, "it");
        return it.getMetricsIdentifierProvider();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IMetricsProvider _get_nativeMetricsProvider_$lambda$11(Session it) {
        C19981l.m26525g(it, "it");
        return it.getMetricsProvider();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IMetricsSamplingProvider _get_samplingProvider_$lambda$12(Session it) {
        C19981l.m26525g(it, "it");
        return it.getMetricsSamplingProvider();
    }

    private static final Unit _init_$lambda$1(File file) {
        C19981l.m26525g(file, "file");
        String parent = file.getParent();
        if (parent == null) {
            return Unit.f64582a;
        }
        new File(parent).mkdirs();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Session getSessionOrThrow$lambda$10(Session it) {
        C19981l.m26525g(it, "it");
        return it;
    }

    private final synchronized <T> T withShutdownCheck(InterfaceC21233l<? super Session, ? extends T> cb2) {
        Session session;
        session = this.session;
        if (session == null) {
            throw new AMSException(AMSErrorCode.Generic.Cancelled, "attempted to use session after shutdown", "", (Throwable) null, (AMSAnyMap) null);
        }
        return cb2.invoke(session);
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() throws Exception {
        try {
            C4054H.m6145d(this.scope, null);
            Session session = this.session;
            if (session != null) {
                session._close();
            }
            this.session = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final AccountProviderImpl getAccountProvider$AMSKit_fullRelease() {
        return (AccountProviderImpl) withShutdownCheck(new C4767k(7));
    }

    /* JADX INFO: renamed from: getAndroidOptions$AMSKit_fullRelease, reason: from getter */
    public final AndroidOptions getAndroidOptions() {
        return this.androidOptions;
    }

    public final IAnisetteProvider getAnisetteProvider$AMSKit_fullRelease() {
        return (IAnisetteProvider) withShutdownCheck(new C5602k(5));
    }

    public final BillingMode getBillingMode() {
        return this.androidOptions.getBillingMode();
    }

    public final AndroidBundleInfo getBundleInfo() {
        return this.bundleInfo;
    }

    public final IDeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    /* JADX INFO: renamed from: getExternalAgeSignalsProvider, reason: from getter */
    public final ExternalAgeSignalsProvider get_externalAgeSignalsProvider() {
        return this._externalAgeSignalsProvider;
    }

    public final com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider getExternalAppIntegrityProvider$AMSKit_fullRelease() {
        return (com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider) withShutdownCheck(new C12097N0(2));
    }

    public final FairPlayCoreProviderImpl getFairPlayCoreProvider$AMSKit_fullRelease() {
        return (FairPlayCoreProviderImpl) withShutdownCheck(new C5821z(3));
    }

    public final FairPlayDeviceIdentityProviderImpl getFairPlayDeviceIdentityProvider$AMSKit_fullRelease() {
        return (FairPlayDeviceIdentityProviderImpl) withShutdownCheck(new C4601c(4));
    }

    public final ITFEProvider getItfeProvider$AMSKit_fullRelease() {
        return (ITFEProvider) withShutdownCheck(new C0349b(5));
    }

    public final MescalProviderImpl getMescalProvider$AMSKit_fullRelease() {
        return (MescalProviderImpl) withShutdownCheck(new C0351d(1));
    }

    public final IMetricsIdentifierProvider getMetricsIdentifierProvider$AMSKit_fullRelease() {
        return (IMetricsIdentifierProvider) withShutdownCheck(new C9733x1(2));
    }

    public final IMetricsProvider getNativeMetricsProvider$AMSKit_fullRelease() {
        return (IMetricsProvider) withShutdownCheck(new C5820y(2));
    }

    public final IMetricsSamplingProvider getSamplingProvider$AMSKit_fullRelease() {
        return (IMetricsSamplingProvider) withShutdownCheck(new C0350c(2));
    }

    /* JADX INFO: renamed from: getScope$AMSKit_fullRelease, reason: from getter */
    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    public final Session getSessionOrThrow() throws AMSException {
        return (Session) withShutdownCheck(new C4254u(2));
    }

    @TestingOnlyAgeSignalsApi
    public final void overrideExternalAgeSignalsProvider(ExternalAgeSignalsProvider provider) {
        C19981l.m26525g(provider, "provider");
        this._externalAgeSignalsProvider = provider;
    }

    public /* synthetic */ AMSKit(Context context, AndroidBundleInfo androidBundleInfo, ExternalAgeSignalsProvider externalAgeSignalsProvider, IAndroidNetworkProvider iAndroidNetworkProvider, MetricsMode metricsMode, DatabaseMode databaseMode, IMescalProvider iMescalProvider, IFairPlayDeviceIdentityProvider iFairPlayDeviceIdentityProvider, IFairPlayCoreProvider iFairPlayCoreProvider, IExternalAppIntegrityProvider iExternalAppIntegrityProvider, AccountProviderOverride accountProviderOverride, AnisetteProviderOption anisetteProviderOption, INativeAnisetteProvider iNativeAnisetteProvider, IDeviceInfo iDeviceInfo, Logger.Level level, InterfaceC4052G interfaceC4052G, AndroidOptions androidOptions, int i10, C19976g c19976g) {
        this(context, androidBundleInfo, externalAgeSignalsProvider, iAndroidNetworkProvider, metricsMode, databaseMode, iMescalProvider, iFairPlayDeviceIdentityProvider, iFairPlayCoreProvider, iExternalAppIntegrityProvider, accountProviderOverride, anisetteProviderOption, iNativeAnisetteProvider, iDeviceInfo, (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? Logger.Level.Info : level, interfaceC4052G, androidOptions);
    }

    public /* synthetic */ AMSKit(Context context, AndroidBundleInfo androidBundleInfo, ExternalAgeSignalsProvider externalAgeSignalsProvider, IAndroidNetworkProvider iAndroidNetworkProvider, MetricsMode metricsMode, DatabaseMode databaseMode, IMescalProvider iMescalProvider, IFairPlayDeviceIdentityProvider iFairPlayDeviceIdentityProvider, IFairPlayCoreProvider iFairPlayCoreProvider, IExternalAppIntegrityProvider iExternalAppIntegrityProvider, AccountProviderOverride accountProviderOverride, AnisetteProviderOption anisetteProviderOption, INativeAnisetteProvider iNativeAnisetteProvider, IDeviceInfo iDeviceInfo, Logger.Level level, AndroidOptions androidOptions, int i10, C19976g c19976g) {
        Context context2;
        IAndroidNetworkProvider aMSOKHTTPNetworkProvider;
        if ((i10 & 8) != 0) {
            context2 = context;
            aMSOKHTTPNetworkProvider = new AMSOKHTTPNetworkProvider(context2, null, 2, null);
        } else {
            context2 = context;
            aMSOKHTTPNetworkProvider = iAndroidNetworkProvider;
        }
        this(context, androidBundleInfo, externalAgeSignalsProvider, aMSOKHTTPNetworkProvider, (i10 & 16) != 0 ? MetricsMode.Disabled : metricsMode, (i10 & 32) != 0 ? DatabaseMode.InMemory : databaseMode, (i10 & 64) != 0 ? null : iMescalProvider, (i10 & 128) != 0 ? null : iFairPlayDeviceIdentityProvider, (i10 & 256) != 0 ? null : iFairPlayCoreProvider, (i10 & 512) != 0 ? null : iExternalAppIntegrityProvider, (i10 & 1024) != 0 ? null : accountProviderOverride, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : anisetteProviderOption, (i10 & 4096) == 0 ? iNativeAnisetteProvider : null, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? new IDeviceInfo(context2, null, null, null, null, null, null, null, null, null, null, false, null, 8190, null) : iDeviceInfo, (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? Logger.Level.Info : level, (i10 & 32768) != 0 ? AndroidOptions.INSTANCE.getDefault$AMSKit_fullRelease() : androidOptions);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AMSKit(Context context, AndroidBundleInfo bundleInfo, ExternalAgeSignalsProvider externalAgeSignalsProvider, IAndroidNetworkProvider networkProvider, MetricsMode metricsMode, DatabaseMode databaseMode, IMescalProvider iMescalProvider, IFairPlayDeviceIdentityProvider iFairPlayDeviceIdentityProvider, IFairPlayCoreProvider iFairPlayCoreProvider, IExternalAppIntegrityProvider iExternalAppIntegrityProvider, AccountProviderOverride accountProviderOverride, AnisetteProviderOption anisetteProviderOption, INativeAnisetteProvider iNativeAnisetteProvider, IDeviceInfo deviceInfo, Logger.Level logLevel, AndroidOptions androidOptions) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        C19981l.m26525g(externalAgeSignalsProvider, "externalAgeSignalsProvider");
        C19981l.m26525g(networkProvider, "networkProvider");
        C19981l.m26525g(metricsMode, "metricsMode");
        C19981l.m26525g(databaseMode, "databaseMode");
        C19981l.m26525g(deviceInfo, "deviceInfo");
        C19981l.m26525g(logLevel, "logLevel");
        C19981l.m26525g(androidOptions, "androidOptions");
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        this(context, bundleInfo, externalAgeSignalsProvider, networkProvider, metricsMode, databaseMode, iMescalProvider, iFairPlayDeviceIdentityProvider, iFairPlayCoreProvider, iExternalAppIntegrityProvider, accountProviderOverride, anisetteProviderOption, iNativeAnisetteProvider, deviceInfo, logLevel, C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, ExecutorC7857b.f26834b).plus(new C4050F(TAG))), androidOptions);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AMSKit(Context context, IAndroidNetworkProvider networkProvider, AndroidBundleInfo bundleInfo, ExternalAgeSignalsProvider externalAgeSignalsProvider) {
        this(context, bundleInfo, externalAgeSignalsProvider, networkProvider, MetricsMode.Disabled, DatabaseMode.InMemory, null, null, null, null, null, null, null, null, null, new AndroidOptions(BillingMode.None), 32704, null);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(networkProvider, "networkProvider");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        C19981l.m26525g(externalAgeSignalsProvider, "externalAgeSignalsProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AMSKit(Context context, AndroidBundleInfo bundleInfo, ExternalAgeSignalsProvider externalAgeSignalsProvider) {
        this(context, bundleInfo, externalAgeSignalsProvider, null, MetricsMode.Disabled, DatabaseMode.InMemory, null, null, null, null, null, null, null, null, null, new AndroidOptions(BillingMode.None), 32712, null);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        C19981l.m26525g(externalAgeSignalsProvider, "externalAgeSignalsProvider");
    }
}
