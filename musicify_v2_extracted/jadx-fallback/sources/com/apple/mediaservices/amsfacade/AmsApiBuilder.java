package com.apple.mediaservices.amsfacade;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u000104¢\u0006\u0004\b5\u00106J\u001b\u00109\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020807¢\u0006\u0004\b9\u0010:J'\u0010>\u001a\u00020\u00002\u0018\u0010=\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020<07\u0012\u0004\u0012\u00020<0;¢\u0006\u0004\b>\u0010?J\r\u0010A\u001a\u00020@¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010CR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010DR\u0018\u0010\f\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010ER\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010FR\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010GR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010HR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010IR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010JR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010KR\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010LR\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010MR\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010NR\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010OR\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010PR\u001e\u00109\u001a\n\u0012\u0004\u0012\u000208\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010QR\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010RR(\u0010>\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020<07\u0012\u0004\u0012\u00020<0;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010S¨\u0006T"}, d2 = {"Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "info", "bundleInfo", "(Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "provider", "networkProvider", "(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "handler", "dialogHandler", "(Lcom/apple/mediaservices/amsfacade/DialogHandler;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;", "mode", "metricsMode", "(Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;", "databaseMode", "(Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "mescalProvider", "(Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "fairPlayDeviceIdentityProvider", "(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;", "fairPlayCoreProvider", "(Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;", "option", "anisetteProvider", "(Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "nativeAnisetteProvider", "(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/AccountProviderOverride;", "override", "accountProvider", "(Lcom/apple/mediaservices/amskit/AccountProviderOverride;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo;", "deviceInfo", "(Lcom/apple/mediaservices/amskit/device/IDeviceInfo;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amsfacade/ICloudConfig;", "config", "iCloudConfig", "(Lcom/apple/mediaservices/amsfacade/ICloudConfig;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "externalAppIntegrityProvider", "(Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "environmentProvider", "(Loi/a;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lkotlin/Function1;", "", "wrapper", "pageViewWrapper", "(Loi/q;)Lcom/apple/mediaservices/amsfacade/AmsApiBuilder;", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "build", "()Lcom/apple/mediaservices/amsfacade/AmsApi;", "Landroid/content/Context;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;", "Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "Lcom/apple/mediaservices/amskit/AccountProviderOverride;", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo;", "Lcom/apple/mediaservices/amsfacade/ICloudConfig;", "Loi/a;", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "Loi/q;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AmsApiBuilder {
    public static final int $stable = 8;
    private com.apple.mediaservices.amskit.AccountProviderOverride accountProvider;
    private com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption anisetteProvider;
    private com.apple.mediaservices.amskit.AndroidBundleInfo bundleInfo;
    private final android.content.Context context;
    private com.apple.mediaservices.amskit.AMSKit.DatabaseMode databaseMode;
    private com.apple.mediaservices.amskit.device.IDeviceInfo deviceInfo;
    private com.apple.mediaservices.amsfacade.DialogHandler dialogHandler;
    private p308oi.a<? extends com.apple.mediaservices.amskit.idms.IdMSBagService.Environment> environmentProvider;
    private com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider externalAppIntegrityProvider;
    private com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider fairPlayCoreProvider;
    private com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider fairPlayDeviceIdentityProvider;
    private com.apple.mediaservices.amsfacade.ICloudConfig iCloudConfig;
    private com.apple.mediaservices.amskit.fairplay.IMescalProvider mescalProvider;
    private com.apple.mediaservices.amskit.AMSKit.MetricsMode metricsMode;
    private com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider nativeAnisetteProvider;
    private com.apple.mediaservices.amskit.network.IAndroidNetworkProvider networkProvider;
    private p308oi.q<? super p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit>, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> pageViewWrapper;

    public AmsApiBuilder(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            android.content.Context r2 = r2.getApplicationContext()
            java.lang.String r0 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            r1.context = r2
            com.apple.mediaservices.amskit.AMSKit$MetricsMode r2 = com.apple.mediaservices.amskit.AMSKit.MetricsMode.Async
            r1.metricsMode = r2
            com.apple.mediaservices.amskit.AMSKit$DatabaseMode r2 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.FileSystem
            r1.databaseMode = r2
            com.apple.mediaservices.amsfacade.ComposableSingletons$AmsApiBuilderKt r2 = com.apple.mediaservices.amsfacade.ComposableSingletons$AmsApiBuilderKt.INSTANCE
            oi.q r2 = r2.m197getLambda1$app_fuseRelease()
            r1.pageViewWrapper = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.idms.IdMSBagService.Environment a() {
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = build$lambda$18()
            return r0
    }

    private static final com.apple.mediaservices.amskit.idms.IdMSBagService.Environment build$lambda$18() {
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.Production
            return r0
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder accountProvider(com.apple.mediaservices.amskit.AccountProviderOverride r2) {
            r1 = this;
            java.lang.String r0 = "override"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.accountProvider = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder anisetteProvider(com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption r2) {
            r1 = this;
            java.lang.String r0 = "option"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.anisetteProvider = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApi build() {
            r33 = this;
            r0 = r33
            com.apple.mediaservices.amskit.AndroidBundleInfo r2 = r0.bundleInfo
            if (r2 == 0) goto La9
            com.apple.mediaservices.amsfacade.DialogHandler r1 = r0.dialogHandler
            if (r1 == 0) goto La1
            r3 = r1
            com.apple.mediaservices.amskit.AMSKit r1 = new com.apple.mediaservices.amskit.AMSKit
            r4 = r3
            r3 = r2
            android.content.Context r2 = r0.context
            r5 = r4
            com.apple.mediaservices.amskit.ageassurance.NoExternalAgeSignalsProvider r4 = com.apple.mediaservices.amskit.ageassurance.NoExternalAgeSignalsProvider.INSTANCE
            com.apple.mediaservices.amskit.network.IAndroidNetworkProvider r6 = r0.networkProvider
            if (r6 != 0) goto L1f
            com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider r6 = new com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider
            r7 = 2
            r8 = 0
            r6.<init>(r2, r8, r7, r8)
        L1f:
            com.apple.mediaservices.amskit.AMSKit$MetricsMode r7 = r0.metricsMode
            r8 = r5
            r5 = r6
            r6 = r7
            com.apple.mediaservices.amskit.AMSKit$DatabaseMode r7 = r0.databaseMode
            r9 = r8
            com.apple.mediaservices.amskit.fairplay.IMescalProvider r8 = r0.mescalProvider
            r10 = r9
            com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider r9 = r0.fairPlayDeviceIdentityProvider
            r11 = r10
            com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider r10 = r0.fairPlayCoreProvider
            r12 = r11
            com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider r11 = r0.externalAppIntegrityProvider
            r13 = r12
            com.apple.mediaservices.amskit.AccountProviderOverride r12 = r0.accountProvider
            r14 = r13
            com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption r13 = r0.anisetteProvider
            r15 = r14
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r14 = r0.nativeAnisetteProvider
            r16 = r1
            com.apple.mediaservices.amskit.device.IDeviceInfo r1 = r0.deviceInfo
            if (r1 != 0) goto L68
            com.apple.mediaservices.amskit.device.IDeviceInfo r17 = new com.apple.mediaservices.amskit.device.IDeviceInfo
            android.content.Context r1 = r0.context
            r31 = 8190(0x1ffe, float:1.1477E-41)
            r32 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r18 = r1
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r1 = r17
        L68:
            r18 = 49152(0xc000, float:6.8877E-41)
            r19 = 0
            r17 = r15
            r15 = r1
            r1 = r16
            r16 = 0
            r20 = r17
            r17 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl r2 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl
            com.apple.mediaservices.amsfacade.ICloudConfig r4 = r0.iCloudConfig
            android.content.Context r5 = r0.context
            java.lang.String r5 = r5.getPackageName()
            java.lang.String r6 = "getPackageName(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            oi.a<? extends com.apple.mediaservices.amskit.idms.IdMSBagService$Environment> r6 = r0.environmentProvider
            if (r6 != 0) goto L94
            L0.p r6 = new L0.p
            r7 = 3
            r6.<init>(r7)
        L94:
            oi.q<? super oi.p<? super z0.n, ? super java.lang.Integer, kotlin.Unit>, ? super z0.n, ? super java.lang.Integer, kotlin.Unit> r7 = r0.pageViewWrapper
            r0 = r2
            r2 = r3
            r3 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            com.apple.mediaservices.amsfacade.AmsApiKt.setAmsApiInstance(r0)
            return r0
        La1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "dialogHandler is required"
            r0.<init>(r1)
            throw r0
        La9:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "bundleInfo is required"
            r0.<init>(r1)
            throw r0
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder bundleInfo(com.apple.mediaservices.amskit.AndroidBundleInfo r2) {
            r1 = this;
            java.lang.String r0 = "info"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.bundleInfo = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder databaseMode(com.apple.mediaservices.amskit.AMSKit.DatabaseMode r2) {
            r1 = this;
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.databaseMode = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder deviceInfo(com.apple.mediaservices.amskit.device.IDeviceInfo r2) {
            r1 = this;
            java.lang.String r0 = "info"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.deviceInfo = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder dialogHandler(com.apple.mediaservices.amsfacade.DialogHandler r2) {
            r1 = this;
            java.lang.String r0 = "handler"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.dialogHandler = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder environmentProvider(p308oi.a<? extends com.apple.mediaservices.amskit.idms.IdMSBagService.Environment> r2) {
            r1 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.environmentProvider = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder externalAppIntegrityProvider(com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider r1) {
            r0 = this;
            r0.externalAppIntegrityProvider = r1
            return r0
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder fairPlayCoreProvider(com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider r2) {
            r1 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.fairPlayCoreProvider = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder fairPlayDeviceIdentityProvider(com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider r2) {
            r1 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.fairPlayDeviceIdentityProvider = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder iCloudConfig(com.apple.mediaservices.amsfacade.ICloudConfig r2) {
            r1 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.iCloudConfig = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder mescalProvider(com.apple.mediaservices.amskit.fairplay.IMescalProvider r2) {
            r1 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.mescalProvider = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder metricsMode(com.apple.mediaservices.amskit.AMSKit.MetricsMode r2) {
            r1 = this;
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.metricsMode = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder nativeAnisetteProvider(com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r2) {
            r1 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.nativeAnisetteProvider = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder networkProvider(com.apple.mediaservices.amskit.network.IAndroidNetworkProvider r2) {
            r1 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.networkProvider = r2
            return r1
    }

    public final com.apple.mediaservices.amsfacade.AmsApiBuilder pageViewWrapper(p308oi.q<? super p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit>, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r2) {
            r1 = this;
            java.lang.String r0 = "wrapper"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.pageViewWrapper = r2
            return r1
    }
}
