package com.apple.mediaservices.amskit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 r2\u00060\u0001j\u0002`\u0002:\u0003strB¡\u0001\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&B±\u0001\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010(B)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b%\u0010)B!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b%\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0007H\u0007¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020,H\u0016¢\u0006\u0004\b/\u00100J\r\u00102\u001a\u000201¢\u0006\u0004\b2\u00103J)\u00107\u001a\u00028\u0000\"\u0004\b\u0000\u001042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00028\u000005H\u0002¢\u0006\u0004\b7\u00108R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\"\u001a\u00020!8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010$\u001a\u00020#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010B\u001a\u0004\bC\u0010DR\u0018\u0010E\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0011\u0010L\u001a\u00020I8F¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bM\u0010NR\u001c\u0010S\u001a\n P*\u0004\u0018\u00010O0O8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u001c\u0010W\u001a\n P*\u0004\u0018\u00010T0T8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u001c\u0010\u0018\u001a\n P*\u0004\u0018\u00010X0X8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u001c\u0010\u0010\u001a\n P*\u0004\u0018\u00010[0[8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u001c\u0010'\u001a\n P*\u0004\u0018\u00010^0^8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u001c\u0010\u0012\u001a\n P*\u0004\u0018\u00010a0a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u001c\u0010\u0016\u001a\n P*\u0004\u0018\u00010d0d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u001c\u0010\u001a\u001a\n P*\u0004\u0018\u00010g0g8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u001c\u0010m\u001a\n P*\u0004\u0018\u00010j0j8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u001c\u0010q\u001a\n P*\u0004\u0018\u00010n0n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bo\u0010p¨\u0006u"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSKit;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Landroid/content/Context;", "context", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;", "externalAgeSignalsProvider", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "networkProvider", "Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;", "metricsMode", "Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;", "databaseMode", "Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;", "mescalProvider", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;", "fairPlayDeviceIdentityProvider", "Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;", "clientFairPlayCoreProvider", "Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;", "externalAppIntegrityProvider", "Lcom/apple/mediaservices/amskit/AccountProviderOverride;", "accountProvider", "Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;", "anisetteProvider", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "anisetteV3Provider", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo;", "deviceInfo", "Lcom/apple/mediaservices/amskit/logging/Logger$Level;", "logLevel", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AndroidOptions;", "androidOptions", "<init>", "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;LNj/G;Lcom/apple/mediaservices/amskit/AndroidOptions;)V", "fairPlayCoreProvider", "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayDeviceIdentityProvider;Lcom/apple/mediaservices/amskit/fairplay/IFairPlayCoreProvider;Lcom/apple/mediaservices/amskit/fairplay/IExternalAppIntegrityProvider;Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderOption;Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;Lcom/apple/mediaservices/amskit/device/IDeviceInfo;Lcom/apple/mediaservices/amskit/logging/Logger$Level;Lcom/apple/mediaservices/amskit/AndroidOptions;)V", "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;)V", "(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;)V", "provider", "", "overrideExternalAgeSignalsProvider", "(Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;)V", "close", "()V", "Lcom/apple/mediaservices/amskit/bindings/Session;", "getSessionOrThrow", "()Lcom/apple/mediaservices/amskit/bindings/Session;", "T", "Lkotlin/Function1;", "cb", "withShutdownCheck", "(Loi/l;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "getBundleInfo", "()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo;", "getDeviceInfo", "()Lcom/apple/mediaservices/amskit/device/IDeviceInfo;", "LNj/G;", "getScope$AMSKit_fullRelease", "()LNj/G;", "Lcom/apple/mediaservices/amskit/AndroidOptions;", "getAndroidOptions$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/AndroidOptions;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "_externalAgeSignalsProvider", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;", "Lcom/apple/mediaservices/amskit/BillingMode;", "getBillingMode", "()Lcom/apple/mediaservices/amskit/BillingMode;", "billingMode", "getExternalAgeSignalsProvider", "()Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;", "kotlin.jvm.PlatformType", "getNativeMetricsProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;", "nativeMetricsProvider", "Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;", "getSamplingProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsSamplingProvider;", "samplingProvider", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;", "getAccountProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;", "Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "getMescalProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/MescalProviderImpl;", "Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;", "getFairPlayCoreProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;", "Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "getFairPlayDeviceIdentityProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;", "getExternalAppIntegrityProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IExternalAppIntegrityProvider;", "Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;", "getAnisetteProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IAnisetteProvider;", "Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;", "getItfeProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/ITFEProvider;", "itfeProvider", "Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;", "getMetricsIdentifierProvider$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsIdentifierProvider;", "metricsIdentifierProvider", "Companion", "MetricsMode", "DatabaseMode", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AMSKit implements java.lang.AutoCloseable {
    public static final com.apple.mediaservices.amskit.AMSKit.Companion Companion = null;
    private static final java.lang.String TAG = "AMSKit";
    private static final java.lang.String[] libToLoad = null;
    private volatile com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider _externalAgeSignalsProvider;
    private final com.apple.mediaservices.amskit.AndroidOptions androidOptions;
    private final com.apple.mediaservices.amskit.AndroidBundleInfo bundleInfo;
    private final com.apple.mediaservices.amskit.device.IDeviceInfo deviceInfo;
    private final Nj.G scope;
    private com.apple.mediaservices.amskit.bindings.Session session;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSKit$Companion;", "", "<init>", "()V", "TAG", "", "libToLoad", "", "[Ljava/lang/String;", "init", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final void init() {
                r3 = this;
                java.lang.String[] r3 = com.apple.mediaservices.amskit.AMSKit.access$getLibToLoad$cp()
                int r0 = r3.length
                r1 = 0
            L6:
                if (r1 >= r0) goto L10
                r2 = r3[r1]
                java.lang.System.loadLibrary(r2)
                int r1 = r1 + 1
                goto L6
            L10:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSKit$DatabaseMode;", "", "<init>", "(Ljava/lang/String;I)V", "InMemory", "FileSystem", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum DatabaseMode extends java.lang.Enum<com.apple.mediaservices.amskit.AMSKit.DatabaseMode> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSKit.DatabaseMode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSKit.DatabaseMode FileSystem = null;
        public static final com.apple.mediaservices.amskit.AMSKit.DatabaseMode InMemory = null;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSKit.DatabaseMode[] $values() {
                com.apple.mediaservices.amskit.AMSKit$DatabaseMode r0 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.InMemory
                com.apple.mediaservices.amskit.AMSKit$DatabaseMode r1 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.FileSystem
                com.apple.mediaservices.amskit.AMSKit$DatabaseMode[] r0 = new com.apple.mediaservices.amskit.AMSKit.DatabaseMode[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSKit$DatabaseMode r0 = new com.apple.mediaservices.amskit.AMSKit$DatabaseMode
                java.lang.String r1 = "InMemory"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.AMSKit.DatabaseMode.InMemory = r0
                com.apple.mediaservices.amskit.AMSKit$DatabaseMode r0 = new com.apple.mediaservices.amskit.AMSKit$DatabaseMode
                java.lang.String r1 = "FileSystem"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.AMSKit.DatabaseMode.FileSystem = r0
                com.apple.mediaservices.amskit.AMSKit$DatabaseMode[] r0 = $values()
                com.apple.mediaservices.amskit.AMSKit.DatabaseMode.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSKit.DatabaseMode.$ENTRIES = r0
                return
        }

        private DatabaseMode(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSKit.DatabaseMode> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSKit.DatabaseMode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSKit$DatabaseMode> r0 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSKit$DatabaseMode r1 = (com.apple.mediaservices.amskit.AMSKit.DatabaseMode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSKit.DatabaseMode[] values() {
                com.apple.mediaservices.amskit.AMSKit$DatabaseMode[] r0 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSKit$DatabaseMode[] r0 = (com.apple.mediaservices.amskit.AMSKit.DatabaseMode[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSKit$MetricsMode;", "", "<init>", "(Ljava/lang/String;I)V", "Disabled", "Async", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum MetricsMode extends java.lang.Enum<com.apple.mediaservices.amskit.AMSKit.MetricsMode> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSKit.MetricsMode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSKit.MetricsMode Async = null;
        public static final com.apple.mediaservices.amskit.AMSKit.MetricsMode Disabled = null;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSKit.MetricsMode[] $values() {
                com.apple.mediaservices.amskit.AMSKit$MetricsMode r0 = com.apple.mediaservices.amskit.AMSKit.MetricsMode.Disabled
                com.apple.mediaservices.amskit.AMSKit$MetricsMode r1 = com.apple.mediaservices.amskit.AMSKit.MetricsMode.Async
                com.apple.mediaservices.amskit.AMSKit$MetricsMode[] r0 = new com.apple.mediaservices.amskit.AMSKit.MetricsMode[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSKit$MetricsMode r0 = new com.apple.mediaservices.amskit.AMSKit$MetricsMode
                java.lang.String r1 = "Disabled"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.AMSKit.MetricsMode.Disabled = r0
                com.apple.mediaservices.amskit.AMSKit$MetricsMode r0 = new com.apple.mediaservices.amskit.AMSKit$MetricsMode
                java.lang.String r1 = "Async"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.AMSKit.MetricsMode.Async = r0
                com.apple.mediaservices.amskit.AMSKit$MetricsMode[] r0 = $values()
                com.apple.mediaservices.amskit.AMSKit.MetricsMode.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSKit.MetricsMode.$ENTRIES = r0
                return
        }

        private MetricsMode(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSKit.MetricsMode> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSKit.MetricsMode.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSKit.MetricsMode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSKit$MetricsMode> r0 = com.apple.mediaservices.amskit.AMSKit.MetricsMode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSKit$MetricsMode r1 = (com.apple.mediaservices.amskit.AMSKit.MetricsMode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSKit.MetricsMode[] values() {
                com.apple.mediaservices.amskit.AMSKit$MetricsMode[] r0 = com.apple.mediaservices.amskit.AMSKit.MetricsMode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSKit$MetricsMode[] r0 = (com.apple.mediaservices.amskit.AMSKit.MetricsMode[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.AMSKit$DatabaseMode[] r0 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.AMSKit$DatabaseMode r1 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.InMemory     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.AMSKit$DatabaseMode r1 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.FileSystem     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.AMSKit.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            com.apple.mediaservices.amskit.AMSKit$Companion r0 = new com.apple.mediaservices.amskit.AMSKit$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.AMSKit.Companion = r0
            java.lang.String r0 = "c++_shared"
            java.lang.String r1 = "AMSKit"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            com.apple.mediaservices.amskit.AMSKit.libToLoad = r0
            return
    }

    public AMSKit(android.content.Context r21, com.apple.mediaservices.amskit.AndroidBundleInfo r22, com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider r23) {
            r20 = this;
            java.lang.String r0 = "context"
            r2 = r21
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bundleInfo"
            r3 = r22
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "externalAgeSignalsProvider"
            r4 = r23
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.AMSKit$MetricsMode r6 = com.apple.mediaservices.amskit.AMSKit.MetricsMode.Disabled
            com.apple.mediaservices.amskit.AMSKit$DatabaseMode r7 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.InMemory
            com.apple.mediaservices.amskit.AndroidOptions r0 = new com.apple.mediaservices.amskit.AndroidOptions
            com.apple.mediaservices.amskit.BillingMode r1 = com.apple.mediaservices.amskit.BillingMode.None
            r0.<init>(r1)
            r18 = 32712(0x7fc8, float:4.5839E-41)
            r19 = 0
            r5 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r1 = r20
            r17 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
    }

    public AMSKit(android.content.Context r33, com.apple.mediaservices.amskit.AndroidBundleInfo r34, com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider r35, com.apple.mediaservices.amskit.network.IAndroidNetworkProvider r36, com.apple.mediaservices.amskit.AMSKit.MetricsMode r37, com.apple.mediaservices.amskit.AMSKit.DatabaseMode r38, com.apple.mediaservices.amskit.fairplay.IMescalProvider r39, com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider r40, com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider r41, com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider r42, com.apple.mediaservices.amskit.AccountProviderOverride r43, com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption r44, com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r45, com.apple.mediaservices.amskit.device.IDeviceInfo r46, com.apple.mediaservices.amskit.logging.Logger.Level r47, Nj.G r48, com.apple.mediaservices.amskit.AndroidOptions r49) {
            r32 = this;
            r0 = r32
            r1 = r33
            r2 = r34
            r3 = r35
            r4 = r36
            r5 = r37
            r6 = r39
            r7 = r40
            r8 = r41
            r9 = r42
            r12 = r46
            r13 = r47
            r14 = r48
            r15 = r49
            java.lang.String r11 = "context"
            kotlin.jvm.internal.l.g(r1, r11)
            java.lang.String r11 = "bundleInfo"
            kotlin.jvm.internal.l.g(r2, r11)
            java.lang.String r11 = "externalAgeSignalsProvider"
            kotlin.jvm.internal.l.g(r3, r11)
            java.lang.String r11 = "networkProvider"
            kotlin.jvm.internal.l.g(r4, r11)
            java.lang.String r11 = "metricsMode"
            kotlin.jvm.internal.l.g(r5, r11)
            java.lang.String r11 = "databaseMode"
            r10 = r38
            kotlin.jvm.internal.l.g(r10, r11)
            java.lang.String r11 = "deviceInfo"
            kotlin.jvm.internal.l.g(r12, r11)
            java.lang.String r11 = "logLevel"
            kotlin.jvm.internal.l.g(r13, r11)
            java.lang.String r11 = "scope"
            kotlin.jvm.internal.l.g(r14, r11)
            java.lang.String r11 = "androidOptions"
            kotlin.jvm.internal.l.g(r15, r11)
            r0.<init>()
            r0.bundleInfo = r2
            r0.deviceInfo = r12
            r0.scope = r14
            r0.androidOptions = r15
            r0._externalAgeSignalsProvider = r3
            int[] r3 = com.apple.mediaservices.amskit.AMSKit.WhenMappings.$EnumSwitchMapping$0
            int r10 = r10.ordinal()
            r3 = r3[r10]
            r10 = 1
            if (r3 == r10) goto L91
            r11 = 2
            if (r3 != r11) goto L8b
            java.lang.String r3 = "structured_data.db"
            java.io.File r3 = r1.getDatabasePath(r3)
            _init_$lambda$1(r3)
            java.lang.String r11 = "data.db"
            java.io.File r1 = r1.getDatabasePath(r11)
            _init_$lambda$1(r1)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r3 = r3.getPath()
            java.lang.String r1 = r1.getPath()
            r11.<init>(r3, r1)
            goto L98
        L8b:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L91:
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r1 = ""
            r11.<init>(r1, r1)
        L98:
            java.lang.Object r1 = r11.component1()
            r27 = r1
            java.lang.String r27 = (java.lang.String) r27
            java.lang.Object r1 = r11.component2()
            r28 = r1
            java.lang.String r28 = (java.lang.String) r28
            com.apple.mediaservices.amskit.AMSKit$Companion r1 = com.apple.mediaservices.amskit.AMSKit.Companion
            r1.init()
            com.apple.mediaservices.amskit.logging.Logger$Companion r1 = com.apple.mediaservices.amskit.logging.Logger.Companion
            com.apple.mediaservices.amskit.logging.Logger r1 = r1.get()
            r1.setLoggingLevel(r13)
            com.apple.mediaservices.amskit.bindings.SessionBuilder r15 = new com.apple.mediaservices.amskit.bindings.SessionBuilder
            r15.<init>()
            com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider r1 = new com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider
            r1.<init>(r4, r14)
            r15.setHTTPProvider(r1)     // Catch: java.lang.Throwable -> L1e3
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1e3
            r1.close()
            if (r6 == 0) goto Lde
            com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor r1 = new com.apple.mediaservices.amskit.bindings.MescalProviderAdaptor
            r1.<init>(r14, r6)
            r15.setMescalProvider(r1)     // Catch: java.lang.Throwable -> Ld6
            r1.close()
            goto Lde
        Ld6:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch: java.lang.Throwable -> Ld9
        Ld9:
            r0 = move-exception
            N5.b0.b(r1, r2)
            throw r0
        Lde:
            if (r8 == 0) goto Lf4
            com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderAdaptor r1 = new com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderAdaptor
            r1.<init>(r8)
            r15.setFairPlayCoreProvider(r1)     // Catch: java.lang.Throwable -> Lec
            r1.close()
            goto Lf4
        Lec:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch: java.lang.Throwable -> Lef
        Lef:
            r0 = move-exception
            N5.b0.b(r1, r2)
            throw r0
        Lf4:
            if (r7 == 0) goto L10a
            com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor r1 = new com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderAdaptor
            r1.<init>(r14, r7)
            r15.setFairPlayDeviceIdentityProvider(r1)     // Catch: java.lang.Throwable -> L102
            r1.close()
            goto L10a
        L102:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch: java.lang.Throwable -> L105
        L105:
            r0 = move-exception
            N5.b0.b(r1, r2)
            throw r0
        L10a:
            if (r9 == 0) goto L120
            com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor r1 = new com.apple.mediaservices.amskit.bindings.ExternalAppIntegrityProviderAdaptor
            r1.<init>(r14, r9)
            r15.setExternalAppIntegrityProvider(r1)     // Catch: java.lang.Throwable -> L118
            r1.close()
            goto L120
        L118:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch: java.lang.Throwable -> L11b
        L11b:
            r0 = move-exception
            N5.b0.b(r1, r2)
            throw r0
        L120:
            if (r43 == 0) goto L132
            com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor r1 = new com.apple.mediaservices.amskit.bindings.accounts.ObservableAccountProviderAdaptor
            com.apple.mediaservices.amskit.accounts.IAccountProvider r3 = r43.getAccountProvider()
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r4 = r43.getAccountChangedSubject()
            r1.<init>(r14, r3, r4)
            r15.setAccountProvider(r1)
        L132:
            java.lang.String r16 = r12.getDeviceId()
            java.lang.String r17 = r12.getBuildVersion()
            java.lang.String r18 = r12.getHardwareType()
            java.lang.String r19 = r12.getPlatformName()
            java.lang.String r20 = r12.getMachineName()
            java.lang.String r21 = r12.getPlatformVersion()
            java.lang.String r22 = r12.getManufacturer()
            java.lang.String r23 = r12.getModel()
            java.lang.String r24 = r12.getStableIdentifier()
            java.lang.String r25 = r12.getApplicationId()
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r1 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r26 = r1.make(r2)
            com.apple.mediaservices.amskit.AMSKit$MetricsMode r1 = com.apple.mediaservices.amskit.AMSKit.MetricsMode.Disabled
            if (r5 != r1) goto L167
        L164:
            r29 = r10
            goto L169
        L167:
            r10 = 0
            goto L164
        L169:
            com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r1 = r12.getBuildType()
            int r1 = r1.getType()
            byte r1 = (byte) r1
            boolean r31 = r12.isDiagnosticsSubmissionAllowed()
            r30 = r1
            com.apple.mediaservices.amskit.bindings.ExpectedSession r1 = r15.make(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            java.lang.Object r1 = r1.getOrThrow()
            com.apple.mediaservices.amskit.bindings.Session r1 = (com.apple.mediaservices.amskit.bindings.Session) r1
            r10 = r44
            boolean r2 = r10 instanceof com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.AnisetteProvider
            if (r2 == 0) goto L19c
            com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor r2 = new com.apple.mediaservices.amskit.fairplay.AnisetteProviderAdaptor
            r3 = r10
            com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption$AnisetteProvider r3 = (com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.AnisetteProvider) r3
            com.apple.mediaservices.amskit.fairplay.IAnisetteProvider r3 = r3.getAnisetteProvider$AMSKit_fullRelease()
            r2.<init>(r3, r14)
            r1.setAnisetteProvider(r2)
            goto L1c2
        L19c:
            boolean r2 = r10 instanceof com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.BuiltInAnisetteProvider
            if (r2 == 0) goto L1c0
            com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor r2 = new com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor
            r3 = r10
            com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption$BuiltInAnisetteProvider r3 = (com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption.BuiltInAnisetteProvider) r3
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r3 = r3.getNativeAnisette$AMSKit_fullRelease()
            r2.<init>(r3)
            com.apple.mediaservices.amskit.bindings.BuiltInAnisetteProvider r3 = new com.apple.mediaservices.amskit.bindings.BuiltInAnisetteProvider     // Catch: java.lang.Throwable -> L1b8
            r3.<init>(r1, r2)     // Catch: java.lang.Throwable -> L1b8
            r1.setAnisetteProvider(r3)     // Catch: java.lang.Throwable -> L1b8
            r2.close()
            goto L1c2
        L1b8:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch: java.lang.Throwable -> L1bb
        L1bb:
            r0 = move-exception
            N5.b0.b(r2, r1)
            throw r0
        L1c0:
            if (r10 != 0) goto L1dd
        L1c2:
            if (r45 == 0) goto L1da
            com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor r2 = new com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor
            r11 = r45
            r2.<init>(r11)
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.makeAnisetteV3Provider(r1, r2)     // Catch: java.lang.Throwable -> L1d2
            r2.close()
            goto L1da
        L1d2:
            r0 = move-exception
            r1 = r0
            throw r1     // Catch: java.lang.Throwable -> L1d5
        L1d5:
            r0 = move-exception
            N5.b0.b(r2, r1)
            throw r0
        L1da:
            r0.session = r1
            return
        L1dd:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1e3:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch: java.lang.Throwable -> L1e6
        L1e6:
            r0 = move-exception
            N5.b0.b(r1, r2)
            throw r0
    }

    public /* synthetic */ AMSKit(android.content.Context r20, com.apple.mediaservices.amskit.AndroidBundleInfo r21, com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider r22, com.apple.mediaservices.amskit.network.IAndroidNetworkProvider r23, com.apple.mediaservices.amskit.AMSKit.MetricsMode r24, com.apple.mediaservices.amskit.AMSKit.DatabaseMode r25, com.apple.mediaservices.amskit.fairplay.IMescalProvider r26, com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider r27, com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider r28, com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider r29, com.apple.mediaservices.amskit.AccountProviderOverride r30, com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption r31, com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r32, com.apple.mediaservices.amskit.device.IDeviceInfo r33, com.apple.mediaservices.amskit.logging.Logger.Level r34, Nj.G r35, com.apple.mediaservices.amskit.AndroidOptions r36, int r37, kotlin.jvm.internal.C5263g r38) {
            r19 = this;
            r0 = r37
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L2d
            com.apple.mediaservices.amskit.logging.Logger$Level r0 = com.apple.mediaservices.amskit.logging.Logger.Level.Info
            r16 = r0
        La:
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r10 = r28
            r11 = r29
            r12 = r30
            r13 = r31
            r14 = r32
            r15 = r33
            r17 = r35
            r18 = r36
            goto L30
        L2d:
            r16 = r34
            goto La
        L30:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
    }

    public AMSKit(android.content.Context r20, com.apple.mediaservices.amskit.AndroidBundleInfo r21, com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider r22, com.apple.mediaservices.amskit.network.IAndroidNetworkProvider r23, com.apple.mediaservices.amskit.AMSKit.MetricsMode r24, com.apple.mediaservices.amskit.AMSKit.DatabaseMode r25, com.apple.mediaservices.amskit.fairplay.IMescalProvider r26, com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider r27, com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider r28, com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider r29, com.apple.mediaservices.amskit.AccountProviderOverride r30, com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption r31, com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r32, com.apple.mediaservices.amskit.device.IDeviceInfo r33, com.apple.mediaservices.amskit.logging.Logger.Level r34, com.apple.mediaservices.amskit.AndroidOptions r35) {
            r19 = this;
            java.lang.String r0 = "context"
            r2 = r20
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bundleInfo"
            r3 = r21
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "externalAgeSignalsProvider"
            r4 = r22
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "networkProvider"
            r5 = r23
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "metricsMode"
            r6 = r24
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "databaseMode"
            r7 = r25
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "deviceInfo"
            r15 = r33
            kotlin.jvm.internal.l.g(r15, r0)
            java.lang.String r0 = "logLevel"
            r1 = r34
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "androidOptions"
            r8 = r35
            kotlin.jvm.internal.l.g(r8, r0)
            Nj.L0 r0 = Gj.p.c()
            Xj.c r9 = Nj.Y.f13596a
            Xj.b r9 = Xj.b.f26480b
            ei.e r0 = ei.e.a.C0675a.c(r0, r9)
            Nj.F r9 = new Nj.F
            java.lang.String r10 = "AMSKit"
            r9.<init>(r10)
            ei.e r0 = r0.plus(r9)
            Uj.d r17 = Nj.H.a(r0)
            r9 = r27
            r10 = r28
            r11 = r29
            r12 = r30
            r13 = r31
            r14 = r32
            r16 = r1
            r18 = r8
            r1 = r19
            r8 = r26
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
    }

    public /* synthetic */ AMSKit(android.content.Context r28, com.apple.mediaservices.amskit.AndroidBundleInfo r29, com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider r30, com.apple.mediaservices.amskit.network.IAndroidNetworkProvider r31, com.apple.mediaservices.amskit.AMSKit.MetricsMode r32, com.apple.mediaservices.amskit.AMSKit.DatabaseMode r33, com.apple.mediaservices.amskit.fairplay.IMescalProvider r34, com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider r35, com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider r36, com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider r37, com.apple.mediaservices.amskit.AccountProviderOverride r38, com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption r39, com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider r40, com.apple.mediaservices.amskit.device.IDeviceInfo r41, com.apple.mediaservices.amskit.logging.Logger.Level r42, com.apple.mediaservices.amskit.AndroidOptions r43, int r44, kotlin.jvm.internal.C5263g r45) {
            r27 = this;
            r0 = r44
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L10
            com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider r1 = new com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProvider
            r3 = 2
            r5 = r28
            r1.<init>(r5, r2, r3, r2)
            goto L14
        L10:
            r5 = r28
            r1 = r31
        L14:
            r3 = r0 & 16
            if (r3 == 0) goto L1b
            com.apple.mediaservices.amskit.AMSKit$MetricsMode r3 = com.apple.mediaservices.amskit.AMSKit.MetricsMode.Disabled
            goto L1d
        L1b:
            r3 = r32
        L1d:
            r4 = r0 & 32
            if (r4 == 0) goto L26
            com.apple.mediaservices.amskit.AMSKit$DatabaseMode r4 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.InMemory
            r20 = r4
            goto L28
        L26:
            r20 = r33
        L28:
            r4 = r0 & 64
            if (r4 == 0) goto L2f
            r21 = r2
            goto L31
        L2f:
            r21 = r34
        L31:
            r4 = r0 & 128(0x80, float:1.8E-43)
            if (r4 == 0) goto L38
            r22 = r2
            goto L3a
        L38:
            r22 = r35
        L3a:
            r4 = r0 & 256(0x100, float:3.59E-43)
            if (r4 == 0) goto L41
            r23 = r2
            goto L43
        L41:
            r23 = r36
        L43:
            r4 = r0 & 512(0x200, float:7.17E-43)
            if (r4 == 0) goto L4a
            r24 = r2
            goto L4c
        L4a:
            r24 = r37
        L4c:
            r4 = r0 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L53
            r25 = r2
            goto L55
        L53:
            r25 = r38
        L55:
            r4 = r0 & 2048(0x800, float:2.87E-42)
            if (r4 == 0) goto L5c
            r26 = r2
            goto L5e
        L5c:
            r26 = r39
        L5e:
            r4 = r0 & 4096(0x1000, float:5.74E-42)
            if (r4 == 0) goto L63
            goto L65
        L63:
            r2 = r40
        L65:
            r4 = r0 & 8192(0x2000, float:1.148E-41)
            if (r4 == 0) goto L83
            com.apple.mediaservices.amskit.device.IDeviceInfo r4 = new com.apple.mediaservices.amskit.device.IDeviceInfo
            r18 = 8190(0x1ffe, float:1.1477E-41)
            r19 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r18 = r4
            goto L85
        L83:
            r18 = r41
        L85:
            r4 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r4 == 0) goto L8e
            com.apple.mediaservices.amskit.logging.Logger$Level r4 = com.apple.mediaservices.amskit.logging.Logger.Level.Info
            r19 = r4
            goto L90
        L8e:
            r19 = r42
        L90:
            r4 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r4
            if (r0 == 0) goto Lb9
            com.apple.mediaservices.amskit.AndroidOptions$Companion r0 = com.apple.mediaservices.amskit.AndroidOptions.Companion
            com.apple.mediaservices.amskit.AndroidOptions r0 = r0.getDefault$AMSKit_fullRelease()
            r10 = r20
            r20 = r0
        La0:
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r1
            r17 = r2
            r9 = r3
            r11 = r21
            r12 = r22
            r13 = r23
            r14 = r24
            r15 = r25
            r16 = r26
            goto Lbe
        Lb9:
            r10 = r20
            r20 = r43
            goto La0
        Lbe:
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
    }

    public AMSKit(android.content.Context r21, com.apple.mediaservices.amskit.network.IAndroidNetworkProvider r22, com.apple.mediaservices.amskit.AndroidBundleInfo r23, com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider r24) {
            r20 = this;
            java.lang.String r0 = "context"
            r2 = r21
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "networkProvider"
            r5 = r22
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "bundleInfo"
            r3 = r23
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "externalAgeSignalsProvider"
            r4 = r24
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.AMSKit$MetricsMode r6 = com.apple.mediaservices.amskit.AMSKit.MetricsMode.Disabled
            com.apple.mediaservices.amskit.AMSKit$DatabaseMode r7 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.InMemory
            com.apple.mediaservices.amskit.AndroidOptions r0 = new com.apple.mediaservices.amskit.AndroidOptions
            com.apple.mediaservices.amskit.BillingMode r1 = com.apple.mediaservices.amskit.BillingMode.None
            r0.<init>(r1)
            r18 = 32704(0x7fc0, float:4.5828E-41)
            r19 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r1 = r20
            r17 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
    }

    private static final com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl _get_accountProvider_$lambda$13(com.apple.mediaservices.amskit.bindings.Session r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r1 = r1.getAccountProvider()
            return r1
    }

    private static final com.apple.mediaservices.amskit.bindings.IAnisetteProvider _get_anisetteProvider_$lambda$18(com.apple.mediaservices.amskit.bindings.Session r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r1 = r1.getAnisetteProvider()
            return r1
    }

    private static final com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider _get_externalAppIntegrityProvider_$lambda$17(com.apple.mediaservices.amskit.bindings.Session r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider r1 = r1.getExternalAppIntegrityProvider()
            return r1
    }

    private static final com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl _get_fairPlayCoreProvider_$lambda$15(com.apple.mediaservices.amskit.bindings.Session r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl r1 = r1.getFairPlayCoreProvider()
            return r1
    }

    private static final com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl _get_fairPlayDeviceIdentityProvider_$lambda$16(com.apple.mediaservices.amskit.bindings.Session r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl r1 = r1.getFairPlayDeviceIdentityProvider()
            return r1
    }

    private static final com.apple.mediaservices.amskit.bindings.ITFEProvider _get_itfeProvider_$lambda$19(com.apple.mediaservices.amskit.bindings.Session r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.ITFEProvider r1 = r1.getITFEProvider()
            return r1
    }

    private static final com.apple.mediaservices.amskit.bindings.MescalProviderImpl _get_mescalProvider_$lambda$14(com.apple.mediaservices.amskit.bindings.Session r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.MescalProviderImpl r1 = r1.getMescalProvider()
            return r1
    }

    private static final com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider _get_metricsIdentifierProvider_$lambda$20(com.apple.mediaservices.amskit.bindings.Session r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider r1 = r1.getMetricsIdentifierProvider()
            return r1
    }

    private static final com.apple.mediaservices.amskit.bindings.IMetricsProvider _get_nativeMetricsProvider_$lambda$11(com.apple.mediaservices.amskit.bindings.Session r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r1 = r1.getMetricsProvider()
            return r1
    }

    private static final com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider _get_samplingProvider_$lambda$12(com.apple.mediaservices.amskit.bindings.Session r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider r1 = r1.getMetricsSamplingProvider()
            return r1
    }

    private static final kotlin.Unit _init_$lambda$1(java.io.File r1) {
            java.lang.String r0 = "file"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = r1.getParent()
            if (r1 == 0) goto L16
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            r0.mkdirs()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L16:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl a(com.apple.mediaservices.amskit.bindings.Session r0) {
            com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl r0 = _get_fairPlayCoreProvider_$lambda$15(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.String[] access$getLibToLoad$cp() {
            java.lang.String[] r0 = com.apple.mediaservices.amskit.AMSKit.libToLoad
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl b(com.apple.mediaservices.amskit.bindings.Session r0) {
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r0 = _get_accountProvider_$lambda$13(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.Session c(com.apple.mediaservices.amskit.bindings.Session r0) {
            com.apple.mediaservices.amskit.bindings.Session r0 = getSessionOrThrow$lambda$10(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.bindings.Session getSessionOrThrow$lambda$10(com.apple.mediaservices.amskit.bindings.Session r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            return r1
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider h(com.apple.mediaservices.amskit.bindings.Session r0) {
            com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider r0 = _get_externalAppIntegrityProvider_$lambda$17(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.IMetricsProvider i(com.apple.mediaservices.amskit.bindings.Session r0) {
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r0 = _get_nativeMetricsProvider_$lambda$11(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.IAnisetteProvider j(com.apple.mediaservices.amskit.bindings.Session r0) {
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r0 = _get_anisetteProvider_$lambda$18(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider k(com.apple.mediaservices.amskit.bindings.Session r0) {
            com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider r0 = _get_samplingProvider_$lambda$12(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider l(com.apple.mediaservices.amskit.bindings.Session r0) {
            com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider r0 = _get_metricsIdentifierProvider_$lambda$20(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.ITFEProvider m(com.apple.mediaservices.amskit.bindings.Session r0) {
            com.apple.mediaservices.amskit.bindings.ITFEProvider r0 = _get_itfeProvider_$lambda$19(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl n(com.apple.mediaservices.amskit.bindings.Session r0) {
            com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl r0 = _get_fairPlayDeviceIdentityProvider_$lambda$16(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.bindings.MescalProviderImpl o(com.apple.mediaservices.amskit.bindings.Session r0) {
            com.apple.mediaservices.amskit.bindings.MescalProviderImpl r0 = _get_mescalProvider_$lambda$14(r0)
            return r0
    }

    private final synchronized <T> T withShutdownCheck(p308oi.l<? super com.apple.mediaservices.amskit.bindings.Session, ? extends T> r7) {
            r6 = this;
            monitor-enter(r6)
            com.apple.mediaservices.amskit.bindings.Session r0 = r6.session     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Le
            java.lang.Object r7 = r7.invoke(r0)     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r6)
            return r7
        Lb:
            r0 = move-exception
            r7 = r0
            goto L1c
        Le:
            com.apple.mediaservices.amskit.AMSErrorCode$Generic r1 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.Cancelled     // Catch: java.lang.Throwable -> Lb
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> Lb
            java.lang.String r2 = "attempted to use session after shutdown"
            java.lang.String r3 = ""
            r4 = 0
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> Lb
            throw r0     // Catch: java.lang.Throwable -> Lb
        L1c:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lb
            throw r7
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() throws java.lang.Exception {
            r2 = this;
            monitor-enter(r2)
            Nj.G r0 = r2.scope     // Catch: java.lang.Throwable -> Lf
            r1 = 0
            Nj.H.d(r0, r1)     // Catch: java.lang.Throwable -> Lf
            com.apple.mediaservices.amskit.bindings.Session r0 = r2.session     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L11
            r0._close()     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r0 = move-exception
            goto L15
        L11:
            r2.session = r1     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)
            return
        L15:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }

    public final com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl getAccountProvider$AMSKit_fullRelease() {
            r2 = this;
            Q9.k r0 = new Q9.k
            r1 = 7
            r0.<init>(r1)
            java.lang.Object r2 = r2.withShutdownCheck(r0)
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r2 = (com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl) r2
            return r2
    }

    public final com.apple.mediaservices.amskit.AndroidOptions getAndroidOptions$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.AndroidOptions r0 = r0.androidOptions
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.IAnisetteProvider getAnisetteProvider$AMSKit_fullRelease() {
            r2 = this;
            S.k r0 = new S.k
            r1 = 5
            r0.<init>(r1)
            java.lang.Object r2 = r2.withShutdownCheck(r0)
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r2 = (com.apple.mediaservices.amskit.bindings.IAnisetteProvider) r2
            return r2
    }

    public final com.apple.mediaservices.amskit.BillingMode getBillingMode() {
            r0 = this;
            com.apple.mediaservices.amskit.AndroidOptions r0 = r0.androidOptions
            com.apple.mediaservices.amskit.BillingMode r0 = r0.getBillingMode()
            return r0
    }

    public final com.apple.mediaservices.amskit.AndroidBundleInfo getBundleInfo() {
            r0 = this;
            com.apple.mediaservices.amskit.AndroidBundleInfo r0 = r0.bundleInfo
            return r0
    }

    public final com.apple.mediaservices.amskit.device.IDeviceInfo getDeviceInfo() {
            r0 = this;
            com.apple.mediaservices.amskit.device.IDeviceInfo r0 = r0.deviceInfo
            return r0
    }

    public final com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider getExternalAgeSignalsProvider() {
            r0 = this;
            com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider r0 = r0._externalAgeSignalsProvider
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider getExternalAppIntegrityProvider$AMSKit_fullRelease() {
            r2 = this;
            com.apple.android.music.common.views.N0 r0 = new com.apple.android.music.common.views.N0
            r1 = 2
            r0.<init>(r1)
            java.lang.Object r2 = r2.withShutdownCheck(r0)
            com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider r2 = (com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider) r2
            return r2
    }

    public final com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl getFairPlayCoreProvider$AMSKit_fullRelease() {
            r2 = this;
            Sa.z r0 = new Sa.z
            r1 = 3
            r0.<init>(r1)
            java.lang.Object r2 = r2.withShutdownCheck(r0)
            com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl r2 = (com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl) r2
            return r2
    }

    public final com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl getFairPlayDeviceIdentityProvider$AMSKit_fullRelease() {
            r2 = this;
            Pb.c r0 = new Pb.c
            r1 = 4
            r0.<init>(r1)
            java.lang.Object r2 = r2.withShutdownCheck(r0)
            com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl r2 = (com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl) r2
            return r2
    }

    public final com.apple.mediaservices.amskit.bindings.ITFEProvider getItfeProvider$AMSKit_fullRelease() {
            r2 = this;
            Bc.b r0 = new Bc.b
            r1 = 5
            r0.<init>(r1)
            java.lang.Object r2 = r2.withShutdownCheck(r0)
            com.apple.mediaservices.amskit.bindings.ITFEProvider r2 = (com.apple.mediaservices.amskit.bindings.ITFEProvider) r2
            return r2
    }

    public final com.apple.mediaservices.amskit.bindings.MescalProviderImpl getMescalProvider$AMSKit_fullRelease() {
            r2 = this;
            Bc.d r0 = new Bc.d
            r1 = 1
            r0.<init>(r1)
            java.lang.Object r2 = r2.withShutdownCheck(r0)
            com.apple.mediaservices.amskit.bindings.MescalProviderImpl r2 = (com.apple.mediaservices.amskit.bindings.MescalProviderImpl) r2
            return r2
    }

    public final com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider getMetricsIdentifierProvider$AMSKit_fullRelease() {
            r2 = this;
            b0.x1 r0 = new b0.x1
            r1 = 2
            r0.<init>(r1)
            java.lang.Object r2 = r2.withShutdownCheck(r0)
            com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider r2 = (com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider) r2
            return r2
    }

    public final com.apple.mediaservices.amskit.bindings.IMetricsProvider getNativeMetricsProvider$AMSKit_fullRelease() {
            r2 = this;
            Sa.y r0 = new Sa.y
            r1 = 2
            r0.<init>(r1)
            java.lang.Object r2 = r2.withShutdownCheck(r0)
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r2 = (com.apple.mediaservices.amskit.bindings.IMetricsProvider) r2
            return r2
    }

    public final com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider getSamplingProvider$AMSKit_fullRelease() {
            r2 = this;
            Bc.c r0 = new Bc.c
            r1 = 2
            r0.<init>(r1)
            java.lang.Object r2 = r2.withShutdownCheck(r0)
            com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider r2 = (com.apple.mediaservices.amskit.bindings.IMetricsSamplingProvider) r2
            return r2
    }

    public final Nj.G getScope$AMSKit_fullRelease() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.Session getSessionOrThrow() throws com.apple.mediaservices.amskit.AMSException {
            r2 = this;
            O.u r0 = new O.u
            r1 = 2
            r0.<init>(r1)
            java.lang.Object r2 = r2.withShutdownCheck(r0)
            com.apple.mediaservices.amskit.bindings.Session r2 = (com.apple.mediaservices.amskit.bindings.Session) r2
            return r2
    }

    @com.apple.mediaservices.amskit.ageassurance.TestingOnlyAgeSignalsApi
    public final void overrideExternalAgeSignalsProvider(com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider r2) {
            r1 = this;
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r2, r0)
            r1._externalAgeSignalsProvider = r2
            return
    }
}
