package com.apple.mediaservices.amsfacade.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018JH\u0010#\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0014\u0010 \u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u00100\u000fH\u0090@¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b'\u0010%J\u0010\u0010)\u001a\u00020(H\u0096@¢\u0006\u0004\b)\u0010%J\u0012\u0010*\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b*\u0010%J\u0012\u0010+\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b+\u0010%J\u0010\u0010,\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b,\u0010%J\u0010\u0010-\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b-\u0010%J\u000f\u0010.\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00106R,\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f\u0012\u0004\u0012\u00020\u00100\u000f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0011\u00107\u001a\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010A\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010A\u001a\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010A\u001a\u0004\bQ\u0010RR\u001b\u0010X\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010A\u001a\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010Z¨\u0006\\"}, d2 = {"Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "dialogHandler", "Lcom/apple/mediaservices/amsfacade/ICloudConfig;", "iCloudConfig", "", "appPackageName", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "getEnvironment", "Lkotlin/Function1;", "", "pageViewWrapper", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/DialogHandler;Lcom/apple/mediaservices/amsfacade/ICloudConfig;Ljava/lang/String;Loi/a;Loi/q;)V", "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "signIn", "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Landroid/os/Bundle;", "signInBundle", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "onPageViewState", "performUISignIn$app_fuseRelease", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performUISignIn", "signOut", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginToICloud", "acceptPrivacy", "", "needsPrivacyAcceptance", "getMetricsClientId", "getMediaToken", "performHeartBeat", "performBootstrapAuthenticateTask", "reset", "()V", "close", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "Lcom/apple/mediaservices/amsfacade/ICloudConfig;", "Ljava/lang/String;", "Loi/a;", "Loi/q;", "getPageViewWrapper$app_fuseRelease", "()Loi/q;", "cachedIDMSEnv", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "_idMSBagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "accountManager$delegate", "Lai/k;", "getAccountManager", "()Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "accountManager", "Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;", "uiAuthCoordinator$delegate", "getUiAuthCoordinator", "()Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;", "uiAuthCoordinator", "Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;", "iCloudCoordinator$delegate", "getICloudCoordinator", "()Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;", "iCloudCoordinator", "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;", "mediaTokenProvider$delegate", "getMediaTokenProvider", "()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;", "mediaTokenProvider", "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;", "metricsIdentifierProvider$delegate", "getMetricsIdentifierProvider", "()Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;", "metricsIdentifierProvider", "getIdMSBagService", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AmsApiImpl extends com.apple.mediaservices.amsfacade.AmsApi {
    public static final int $stable = 8;
    private com.apple.mediaservices.amskit.idms.IdMSBagService _idMSBagService;
    private final p020ai.k accountManager$delegate;
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final java.lang.String appPackageName;
    private final com.apple.mediaservices.amskit.AndroidBundleInfo bundleInfo;
    private com.apple.mediaservices.amskit.idms.IdMSBagService.Environment cachedIDMSEnv;
    private final com.apple.mediaservices.amsfacade.DialogHandler dialogHandler;
    private final p308oi.a<com.apple.mediaservices.amskit.idms.IdMSBagService.Environment> getEnvironment;
    private final com.apple.mediaservices.amsfacade.ICloudConfig iCloudConfig;
    private final p020ai.k iCloudCoordinator$delegate;
    private final p020ai.k mediaTokenProvider$delegate;
    private final p020ai.k metricsIdentifierProvider$delegate;
    private final p308oi.q<p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> pageViewWrapper;
    private final p020ai.k uiAuthCoordinator$delegate;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$acceptPrivacy$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$acceptPrivacy$2", f = "AmsApiImpl.kt", l = {142, 151}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.mediaservices.amsfacade.internal.AmsApiImpl this$0;

        public AnonymousClass2(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.AmsApiImpl.AnonymousClass2> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                r1 = this;
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl$acceptPrivacy$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$acceptPrivacy$2
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1 = r1.this$0
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r0 = r0.invoke2(r1)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl$acceptPrivacy$2 r0 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r14.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                p020ai.r.b(r15)
                goto L95
            L11:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L19:
                p020ai.r.b(r15)
                goto L2f
            L1d:
                p020ai.r.b(r15)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r15 = r14.this$0
                com.apple.mediaservices.amsfacade.internal.AccountManager r15 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAccountManager(r15)
                r14.label = r3
                java.lang.Object r15 = r15.getActiveAccount$app_fuseRelease(r14)
                if (r15 != r0) goto L2f
                goto L94
            L2f:
                r6 = r15
                com.apple.mediaservices.amskit.accounts.MediaAccount r6 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r6
                if (r6 != 0) goto L41
                com.apple.mediaservices.amsfacade.ErrorCode r7 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r8 = com.apple.mediaservices.amsfacade.Error.AuthFailed
                java.lang.String r9 = "No active account"
                r10 = 0
                r11 = 4
                r12 = 0
                r7.<init>(r8, r9, r10, r11, r12)
                return r7
            L41:
                com.apple.mediaservices.amskit.bag.BagService$Companion r8 = com.apple.mediaservices.amskit.bag.BagService.Companion
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r15 = r14.this$0
                com.apple.mediaservices.amskit.AMSKit r9 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r15)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r15 = r14.this$0
                com.apple.mediaservices.amskit.AndroidBundleInfo r10 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getBundleInfo$p(r15)
                r13 = 0
                r11 = 0
                r12 = 4
                com.apple.mediaservices.amskit.bag.BagService r15 = com.apple.mediaservices.amskit.bag.BagService.Companion.invoke$default(r8, r9, r10, r11, r12, r13)
                com.apple.applemediaservices.onboardingkit.OnBoardingKit r1 = com.apple.applemediaservices.onboardingkit.OnBoardingKit.INSTANCE
                com.apple.applemediaservices.onboardingkit.PrivacyBundle$Companion r3 = com.apple.applemediaservices.onboardingkit.PrivacyBundle.Companion
                com.apple.applemediaservices.onboardingkit.PrivacyBundle r3 = r3.getMusic()
                com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
                int r1 = r1.getPrivacyContentVersion(r3, r4)
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask r3 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.INSTANCE
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r4 = r14.this$0
                com.apple.mediaservices.amskit.AMSKit r4 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r4)
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$PrivacyIdentifier$MusicIdentifier r5 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier.MusicIdentifier.INSTANCE
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$SyncOptions$Sync r7 = new com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$SyncOptions$Sync
                r7.<init>(r15)
                com.apple.mediaservices.amskit.privacy.PrivacyProvider r8 = new com.apple.mediaservices.amskit.privacy.PrivacyProvider
                long r9 = (long) r1
                ai.z r15 = new ai.z
                r15.<init>(r9)
                kotlin.Pair r1 = new kotlin.Pair
                r1.<init>(r5, r15)
                java.util.Map r15 = p042bi.G.o(r1)
                r8.<init>(r15)
                r14.label = r2
                r9 = r14
                java.lang.Object r15 = r3.accept(r4, r5, r6, r7, r8, r9)
                if (r15 != r0) goto L95
            L94:
                return r0
            L95:
                com.apple.mediaservices.amskit.bindings.Expected r15 = (com.apple.mediaservices.amskit.bindings.Expected) r15
                boolean r14 = r15 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r14 == 0) goto Laf
                com.apple.mediaservices.amskit.bindings.Expected$Success r15 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r15
                java.lang.Object r14 = r15.getValue()
                kotlin.Unit r14 = (kotlin.Unit) r14
                com.apple.mediaservices.amsfacade.ErrorCode r0 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.Success
                r2 = 0
                r3 = 0
                r4 = 6
                r5 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
            Laf:
                boolean r14 = r15 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r14 == 0) goto Lbe
                com.apple.mediaservices.amskit.bindings.Expected$Failure r15 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r15
                com.apple.mediaservices.amskit.AMSException r14 = r15.getException()
                com.apple.mediaservices.amsfacade.ErrorCode r14 = com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.mapAmsException(r14)
                return r14
            Lbe:
                ai.n r14 = new ai.n
                r14.<init>()
                throw r14
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMediaToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMediaToken$2", f = "AmsApiImpl.kt", l = {207}, m = "invokeSuspend")
    public static final class C41982 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.mediaservices.amsfacade.internal.AmsApiImpl this$0;

        public C41982(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C41982> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                r1 = this;
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMediaToken$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMediaToken$2
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1 = r1.this$0
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super java.lang.String> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r0 = r0.invoke2(r1)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super java.lang.String> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMediaToken$2 r0 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C41982) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r11)
                goto L4c
            Ld:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L15:
                p020ai.r.b(r11)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r11 = r10.this$0
                com.apple.mediaservices.amskit.AndroidBundleInfo r11 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getBundleInfo$p(r11)
                com.apple.mediaservices.amskit.AndroidBundleInfo$BagProfile r11 = r11.getBagProfile()
                r1 = 0
                if (r11 == 0) goto L29
                java.lang.String r11 = r11.name
                r4 = r11
                goto L2a
            L29:
                r4 = r1
            L2a:
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r11 = r10.this$0
                com.apple.mediaservices.amskit.AndroidBundleInfo r11 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getBundleInfo$p(r11)
                com.apple.mediaservices.amskit.AndroidBundleInfo$BagProfile r11 = r11.getBagProfile()
                if (r11 == 0) goto L38
                java.lang.String r1 = r11.version
            L38:
                r5 = r1
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r11 = r10.this$0
                com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider r3 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getMediaTokenProvider(r11)
                r10.label = r2
                r6 = 0
                r8 = 4
                r9 = 0
                r7 = r10
                java.lang.Object r11 = com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider.load$default(r3, r4, r5, r6, r7, r8, r9)
                if (r11 != r0) goto L4c
                return r0
            L4c:
                com.apple.mediaservices.amskit.mediaapi.MediaToken r11 = (com.apple.mediaservices.amskit.mediaapi.MediaToken) r11
                java.lang.String r10 = r11.getToken()
                return r10
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMetricsClientId$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMetricsClientId$2", f = "AmsApiImpl.kt", l = {190, 197}, m = "invokeSuspend")
    public static final class C41992 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.mediaservices.amsfacade.internal.AmsApiImpl this$0;

        public C41992(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C41992> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                r1 = this;
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMetricsClientId$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMetricsClientId$2
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1 = r1.this$0
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super java.lang.String> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r0 = r0.invoke2(r1)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super java.lang.String> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMetricsClientId$2 r0 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C41992) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r14.label
                r7 = 2
                r1 = 1
                if (r0 == 0) goto L1e
                if (r0 == r1) goto L19
                if (r0 != r7) goto L11
                p020ai.r.b(r15)
                r0 = r15
                goto L5f
            L11:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L19:
                p020ai.r.b(r15)
                r0 = r15
                goto L4e
            L1e:
                p020ai.r.b(r15)
                com.apple.mediaservices.amskit.bag.BagService$Companion r8 = com.apple.mediaservices.amskit.bag.BagService.Companion
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = r14.this$0
                com.apple.mediaservices.amskit.AMSKit r9 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r0)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = r14.this$0
                com.apple.mediaservices.amskit.AndroidBundleInfo r10 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getBundleInfo$p(r0)
                r12 = 4
                r13 = 0
                r11 = 0
                com.apple.mediaservices.amskit.bag.BagService r0 = com.apple.mediaservices.amskit.bag.BagService.Companion.invoke$default(r8, r9, r10, r11, r12, r13)
                r2 = r0
                com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion r0 = com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey.Companion
                com.apple.mediaservices.amskit.accounts.AccountIdentity$Companion r3 = com.apple.mediaservices.amskit.accounts.AccountIdentity.Companion
                com.apple.mediaservices.amskit.accounts.AccountIdentity r3 = r3.local()
                r14.label = r1
                r1 = r2
                java.lang.String r2 = "bagNamespace"
                java.lang.String r4 = "clientDomain"
                r5 = r14
                java.lang.Object r0 = r0.make(r1, r2, r3, r4, r5)
                if (r0 != r6) goto L4e
                goto L5e
            L4e:
                com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey r0 = (com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey) r0
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1 = r14.this$0
                com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider r1 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getMetricsIdentifierProvider(r1)
                r14.label = r7
                java.lang.Object r0 = r1.getMetricsIdentifier(r0, r14)
                if (r0 != r6) goto L5f
            L5e:
                return r6
            L5f:
                com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
                java.lang.Object r0 = r0.getOrThrow()
                r1 = r0
                java.lang.String r1 = (java.lang.String) r1
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$needsPrivacyAcceptance$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl", f = "AmsApiImpl.kt", l = {171}, m = "needsPrivacyAcceptance")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsfacade.internal.AmsApiImpl this$0;

        public AnonymousClass1(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.AmsApiImpl.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r2 = r1.this$0
                java.lang.Object r1 = r2.needsPrivacyAcceptance(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performBootstrapAuthenticateTask$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performBootstrapAuthenticateTask$2", f = "AmsApiImpl.kt", l = {224, 228}, m = "invokeSuspend")
    public static final class C42002 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.mediaservices.amsfacade.internal.AmsApiImpl this$0;

        public C42002(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C42002> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                r1 = this;
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performBootstrapAuthenticateTask$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performBootstrapAuthenticateTask$2
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1 = r1.this$0
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r0 = r0.invoke2(r1)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performBootstrapAuthenticateTask$2 r0 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C42002) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r14.label
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L1e
                if (r0 == r2) goto L19
                if (r0 != r1) goto L11
                p020ai.r.b(r15)
                r0 = r15
                goto L71
            L11:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L19:
                p020ai.r.b(r15)
                r0 = r15
                goto L30
            L1e:
                p020ai.r.b(r15)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = r14.this$0
                com.apple.mediaservices.amsfacade.internal.AccountManager r0 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAccountManager(r0)
                r14.label = r2
                java.lang.Object r0 = r0.getActiveAccount$app_fuseRelease(r14)
                if (r0 != r6) goto L30
                goto L70
            L30:
                r4 = r0
                com.apple.mediaservices.amskit.accounts.MediaAccount r4 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r4
                if (r4 != 0) goto L42
                com.apple.mediaservices.amsfacade.ErrorCode r7 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r8 = com.apple.mediaservices.amsfacade.Error.AuthFailed
                r11 = 4
                r12 = 0
                java.lang.String r9 = "No active account"
                r10 = 0
                r7.<init>(r8, r9, r10, r11, r12)
                return r7
            L42:
                com.apple.mediaservices.amskit.bag.BagService$Companion r8 = com.apple.mediaservices.amskit.bag.BagService.Companion
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = r14.this$0
                com.apple.mediaservices.amskit.AMSKit r9 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r0)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = r14.this$0
                com.apple.mediaservices.amskit.AndroidBundleInfo r10 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getBundleInfo$p(r0)
                r12 = 4
                r13 = 0
                r11 = 0
                com.apple.mediaservices.amskit.bag.BagService r2 = com.apple.mediaservices.amskit.bag.BagService.Companion.invoke$default(r8, r9, r10, r11, r12, r13)
                com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask r0 = com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask.INSTANCE
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r3 = r14.this$0
                com.apple.mediaservices.amskit.AMSKit r3 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r3)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r7 = r14.this$0
                com.apple.mediaservices.amskit.idms.IdMSBagService r7 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getIdMSBagService(r7)
                r14.label = r1
                r5 = r14
                r1 = r3
                r3 = r7
                java.lang.Object r0 = r0.perform(r1, r2, r3, r4, r5)
                if (r0 != r6) goto L71
            L70:
                return r6
            L71:
                com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
                java.lang.Object r0 = r0.getOrThrow()
                com.apple.mediaservices.amskit.authentication.AuthenticateResult r0 = (com.apple.mediaservices.amskit.authentication.AuthenticateResult) r0
                java.util.Objects.toString(r0)
                com.apple.mediaservices.amsfacade.ErrorCode r1 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r2 = com.apple.mediaservices.amsfacade.Error.Success
                r5 = 6
                r6 = 0
                r3 = 0
                r4 = 0
                r1.<init>(r2, r3, r4, r5, r6)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performHeartBeat$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performHeartBeat$2", f = "AmsApiImpl.kt", l = {213, 216}, m = "invokeSuspend")
    public static final class C42012 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.mediaservices.amsfacade.internal.AmsApiImpl this$0;

        public C42012(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C42012> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                r1 = this;
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performHeartBeat$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performHeartBeat$2
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1 = r1.this$0
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r0 = r0.invoke2(r1)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performHeartBeat$2 r0 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C42012) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r10)
                goto L56
            L10:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L18:
                p020ai.r.b(r10)
                goto L2e
            L1c:
                p020ai.r.b(r10)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r10 = r9.this$0
                com.apple.mediaservices.amsfacade.internal.AccountManager r10 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAccountManager(r10)
                r9.label = r3
                java.lang.Object r10 = r10.getActiveAccount$app_fuseRelease(r9)
                if (r10 != r0) goto L2e
                goto L55
            L2e:
                com.apple.mediaservices.amskit.accounts.MediaAccount r10 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r10
                if (r10 != 0) goto L3f
                com.apple.mediaservices.amsfacade.ErrorCode r3 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r4 = com.apple.mediaservices.amsfacade.Error.AuthFailed
                r7 = 4
                r8 = 0
                java.lang.String r5 = "No active account"
                r6 = 0
                r3.<init>(r4, r5, r6, r7, r8)
                return r3
            L3f:
                com.apple.mediaservices.amskit.idms.HeartBeatTask r1 = com.apple.mediaservices.amskit.idms.HeartBeatTask.INSTANCE
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r3 = r9.this$0
                com.apple.mediaservices.amskit.AMSKit r3 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r3)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r4 = r9.this$0
                com.apple.mediaservices.amskit.idms.IdMSBagService r4 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getIdMSBagService(r4)
                r9.label = r2
                java.lang.Object r10 = r1.perform(r3, r4, r10, r9)
                if (r10 != r0) goto L56
            L55:
                return r0
            L56:
                com.apple.mediaservices.amskit.bindings.Expected r10 = (com.apple.mediaservices.amskit.bindings.Expected) r10
                java.lang.Object r9 = r10.getOrThrow()
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r9 = (com.apple.mediaservices.amskit.bindings.Chrono.TimePoint) r9
                java.util.Objects.toString(r9)
                com.apple.mediaservices.amsfacade.ErrorCode r0 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r1 = com.apple.mediaservices.amsfacade.Error.Success
                r4 = 6
                r5 = 0
                r2 = 0
                r3 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$signOut$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$signOut$2", f = "AmsApiImpl.kt", l = {116, 123, 126}, m = "invokeSuspend")
    public static final class C42022 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode>, java.lang.Object> {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsfacade.internal.AmsApiImpl this$0;

        public C42022(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C42022> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 1
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
                r1 = this;
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl$signOut$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$signOut$2
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1 = r1.this$0
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r0 = r0.invoke2(r1)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl$signOut$2 r0 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C42022) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
                r16 = this;
                r5 = r16
                fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r5.label
                r7 = 3
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L38
                if (r0 == r2) goto L32
                if (r0 == r1) goto L22
                if (r0 != r7) goto L1a
                java.lang.Object r0 = r5.L$0
                kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
                p020ai.r.b(r17)
                goto Ld8
            L1a:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L22:
                java.lang.Object r0 = r5.L$1
                kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
                java.lang.Object r1 = r5.L$0
                com.apple.mediaservices.amskit.accounts.MediaAccount r1 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r1
                p020ai.r.b(r17)
                r8 = r0
                r0 = r17
                goto Lb2
            L32:
                p020ai.r.b(r17)
                r0 = r17
                goto L4b
            L38:
                p020ai.r.b(r17)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = r5.this$0
                com.apple.mediaservices.amsfacade.internal.AccountManager r0 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAccountManager(r0)
                r5.label = r2
                java.lang.Object r0 = r0.getActiveAccount$app_fuseRelease(r5)
                if (r0 != r6) goto L4b
                goto Ld6
            L4b:
                r4 = r0
                com.apple.mediaservices.amskit.accounts.MediaAccount r4 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r4
                if (r4 != 0) goto L5c
                com.apple.mediaservices.amsfacade.ErrorCode r8 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r9 = com.apple.mediaservices.amsfacade.Error.Success
                r10 = 0
                r11 = 0
                r12 = 6
                r13 = 0
                r8.<init>(r9, r10, r11, r12, r13)
                return r8
            L5c:
                kotlin.jvm.internal.F r8 = new kotlin.jvm.internal.F
                r8.<init>()
                com.apple.mediaservices.amsfacade.ErrorCode r9 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r10 = com.apple.mediaservices.amsfacade.Error.DefaultFailure
                r11 = 0
                r12 = 0
                r13 = 6
                r14 = 0
                r9.<init>(r10, r11, r12, r13, r14)
                r8.f62969a = r9
                com.apple.mediaservices.amskit.bag.BagService$Companion r10 = com.apple.mediaservices.amskit.bag.BagService.Companion
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = r5.this$0
                com.apple.mediaservices.amskit.AMSKit r11 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r0)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = r5.this$0
                com.apple.mediaservices.amskit.AndroidBundleInfo r12 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getBundleInfo$p(r0)
                r15 = 0
                r13 = 0
                r14 = 4
                com.apple.mediaservices.amskit.bag.BagService r2 = com.apple.mediaservices.amskit.bag.BagService.Companion.invoke$default(r10, r11, r12, r13, r14, r15)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = r5.this$0
                com.apple.mediaservices.amskit.AndroidBundleInfo r0 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getBundleInfo$p(r0)
                java.lang.String r0 = r0.getAccountClientIdentifier()
                kotlin.jvm.internal.l.d(r0)
                r3 = 0
                r4.setIsActive(r3, r0)
                com.apple.mediaservices.amskit.accounts.SignOutTask r0 = com.apple.mediaservices.amskit.accounts.SignOutTask.INSTANCE
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r3 = r5.this$0
                com.apple.mediaservices.amskit.AMSKit r3 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r3)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r9 = r5.this$0
                com.apple.mediaservices.amskit.idms.IdMSBagService r9 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getIdMSBagService(r9)
                r5.L$0 = r4
                r5.L$1 = r8
                r5.label = r1
                r1 = r3
                r3 = r9
                java.lang.Object r0 = r0.perform(r1, r2, r3, r4, r5)
                if (r0 != r6) goto Lb1
                goto Ld6
            Lb1:
                r1 = r4
            Lb2:
                com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r2 = r5.this$0
                boolean r3 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r3 == 0) goto Le7
                com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
                java.lang.Object r0 = r0.getValue()
                kotlin.Unit r0 = (kotlin.Unit) r0
                r2.reset()
                com.apple.mediaservices.amsfacade.internal.AccountManager r0 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAccountManager(r2)
                r5.L$0 = r8
                r2 = 0
                r5.L$1 = r2
                r5.label = r7
                java.lang.Object r0 = r0.removeAccount$app_fuseRelease(r1, r5)
                if (r0 != r6) goto Ld7
            Ld6:
                return r6
            Ld7:
                r0 = r8
            Ld8:
                com.apple.mediaservices.amsfacade.ErrorCode r1 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r2 = com.apple.mediaservices.amsfacade.Error.Success
                r3 = 0
                r4 = 0
                r5 = 6
                r6 = 0
                r1.<init>(r2, r3, r4, r5, r6)
                r0.f62969a = r1
                r8 = r0
                goto Lfc
            Le7:
                boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r1 == 0) goto Lff
                com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
                com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
                java.lang.String r1 = "AmsApiImpl"
                java.lang.String r2 = "ams signOut: failure"
                int r0 = android.util.Log.e(r1, r2, r0)
                Nj.K.c(r0)
            Lfc:
                T r0 = r8.f62969a
                return r0
            Lff:
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
        }
    }

    public AmsApiImpl(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, com.apple.mediaservices.amsfacade.DialogHandler r4, com.apple.mediaservices.amsfacade.ICloudConfig r5, java.lang.String r6, p308oi.a<? extends com.apple.mediaservices.amskit.idms.IdMSBagService.Environment> r7, p308oi.q<? super p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit>, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r8) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bundleInfo"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "dialogHandler"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "appPackageName"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "getEnvironment"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "pageViewWrapper"
            kotlin.jvm.internal.l.g(r8, r0)
            r1.<init>()
            r1.amsKit = r2
            r1.bundleInfo = r3
            r1.dialogHandler = r4
            r1.iCloudConfig = r5
            r1.appPackageName = r6
            r1.getEnvironment = r7
            r1.pageViewWrapper = r8
            Sa.p r2 = new Sa.p
            r3 = 7
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.accountManager$delegate = r2
            Ck.V r2 = new Ck.V
            r3 = 5
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.uiAuthCoordinator$delegate = r2
            Sa.r r2 = new Sa.r
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.iCloudCoordinator$delegate = r2
            Sa.s r2 = new Sa.s
            r3 = 4
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.mediaTokenProvider$delegate = r2
            N5.B r2 = new N5.B
            r3 = 8
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.metricsIdentifierProvider$delegate = r2
            return
    }

    public /* synthetic */ AmsApiImpl(com.apple.mediaservices.amskit.AMSKit r9, com.apple.mediaservices.amskit.AndroidBundleInfo r10, com.apple.mediaservices.amsfacade.DialogHandler r11, com.apple.mediaservices.amsfacade.ICloudConfig r12, java.lang.String r13, p308oi.a r14, p308oi.q r15, int r16, kotlin.jvm.internal.C5263g r17) {
            r8 = this;
            r0 = r16 & 16
            if (r0 == 0) goto L6
            java.lang.String r13 = ""
        L6:
            r5 = r13
            r13 = r16 & 32
            if (r13 == 0) goto L11
            V.b0 r14 = new V.b0
            r13 = 3
            r14.<init>(r13)
        L11:
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r6 = r14
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    private static final com.apple.mediaservices.amskit.idms.IdMSBagService.Environment _init_$lambda$0() {
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.Production
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amsfacade.internal.ICloudCoordinator a(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r0 = iCloudCoordinator_delegate$lambda$5(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amsfacade.internal.AccountManager access$getAccountManager(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amsfacade.internal.AccountManager r0 = r0.getAccountManager()
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.AMSKit access$getAmsKit$p(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.AndroidBundleInfo access$getBundleInfo$p(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amskit.AndroidBundleInfo r0 = r0.bundleInfo
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amsfacade.ICloudConfig access$getICloudConfig$p(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amsfacade.ICloudConfig r0 = r0.iCloudConfig
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.idms.IdMSBagService access$getIdMSBagService(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amskit.idms.IdMSBagService r0 = r0.getIdMSBagService()
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider access$getMediaTokenProvider(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider r0 = r0.getMediaTokenProvider()
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider access$getMetricsIdentifierProvider(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider r0 = r0.getMetricsIdentifierProvider()
            return r0
    }

    private static final com.apple.mediaservices.amsfacade.internal.AccountManager accountManager_delegate$lambda$2(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r2) {
            com.apple.mediaservices.amsfacade.internal.AccountManager r0 = new com.apple.mediaservices.amsfacade.internal.AccountManager
            com.apple.mediaservices.amskit.AMSKit r1 = r2.amsKit
            com.apple.mediaservices.amskit.AndroidBundleInfo r2 = r2.bundleInfo
            r0.<init>(r1, r2)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.idms.IdMSBagService.Environment b() {
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = _init_$lambda$0()
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider c(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider r0 = mediaTokenProvider_delegate$lambda$6(r0)
            return r0
    }

    private final com.apple.mediaservices.amsfacade.internal.AccountManager getAccountManager() {
            r0 = this;
            ai.k r0 = r0.accountManager$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsfacade.internal.AccountManager r0 = (com.apple.mediaservices.amsfacade.internal.AccountManager) r0
            return r0
    }

    private final com.apple.mediaservices.amsfacade.internal.ICloudCoordinator getICloudCoordinator() {
            r0 = this;
            ai.k r0 = r0.iCloudCoordinator$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r0 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinator) r0
            return r0
    }

    private final com.apple.mediaservices.amskit.idms.IdMSBagService getIdMSBagService() {
            r3 = this;
            monitor-enter(r3)
            oi.a<com.apple.mediaservices.amskit.idms.IdMSBagService$Environment> r0 = r3.getEnvironment     // Catch: java.lang.Throwable -> L12
            java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Throwable -> L12
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = (com.apple.mediaservices.amskit.idms.IdMSBagService.Environment) r0     // Catch: java.lang.Throwable -> L12
            com.apple.mediaservices.amskit.idms.IdMSBagService r1 = r3._idMSBagService     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L14
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r1 = r3.cachedIDMSEnv     // Catch: java.lang.Throwable -> L12
            if (r0 == r1) goto L1f
            goto L14
        L12:
            r0 = move-exception
            goto L26
        L14:
            com.apple.mediaservices.amskit.idms.IdMSBagService r1 = new com.apple.mediaservices.amskit.idms.IdMSBagService     // Catch: java.lang.Throwable -> L12
            com.apple.mediaservices.amskit.AMSKit r2 = r3.amsKit     // Catch: java.lang.Throwable -> L12
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L12
            r3._idMSBagService = r1     // Catch: java.lang.Throwable -> L12
            r3.cachedIDMSEnv = r0     // Catch: java.lang.Throwable -> L12
        L1f:
            com.apple.mediaservices.amskit.idms.IdMSBagService r0 = r3._idMSBagService     // Catch: java.lang.Throwable -> L12
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r3)
            return r0
        L26:
            monitor-exit(r3)
            throw r0
    }

    private final com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider getMediaTokenProvider() {
            r0 = this;
            ai.k r0 = r0.mediaTokenProvider$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider r0 = (com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider) r0
            return r0
    }

    private final com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider getMetricsIdentifierProvider() {
            r0 = this;
            ai.k r0 = r0.metricsIdentifierProvider$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider r0 = (com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider) r0
            return r0
    }

    private final com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator getUiAuthCoordinator() {
            r0 = this;
            ai.k r0 = r0.uiAuthCoordinator$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r0 = (com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator) r0
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator h(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r0 = uiAuthCoordinator_delegate$lambda$3(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider i(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider r0 = metricsIdentifierProvider_delegate$lambda$7(r0)
            return r0
    }

    private static final com.apple.mediaservices.amsfacade.internal.ICloudCoordinator iCloudCoordinator_delegate$lambda$5(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r7) {
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r0 = new com.apple.mediaservices.amsfacade.internal.ICloudCoordinator
            com.apple.mediaservices.amskit.AMSKit r1 = r7.amsKit
            com.apple.mediaservices.amsfacade.internal.AccountManager r2 = r7.getAccountManager()
            com.apple.mediaservices.amsfacade.DialogHandler r3 = r7.dialogHandler
            E5.a r4 = new E5.a
            r5 = 7
            r4.<init>(r7, r5)
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl$iCloudCoordinator$2$2 r5 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$iCloudCoordinator$2$2
            r6 = 0
            r5.<init>(r7, r6)
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    private static final com.apple.mediaservices.amskit.idms.IdMSBagService.Environment iCloudCoordinator_delegate$lambda$5$lambda$4(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amsfacade.ICloudConfig r0 = r0.iCloudConfig
            if (r0 == 0) goto Lc
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = r0.getIdmsEnvironment()
            if (r0 != 0) goto Lb
            goto Lc
        Lb:
            return r0
        Lc:
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = com.apple.mediaservices.amskit.idms.IdMSBagService.Environment.Production
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.idms.IdMSBagService.Environment j(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = iCloudCoordinator_delegate$lambda$5$lambda$4(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amsfacade.internal.AccountManager k(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0) {
            com.apple.mediaservices.amsfacade.internal.AccountManager r0 = accountManager_delegate$lambda$2(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider mediaTokenProvider_delegate$lambda$6(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1) {
            com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider r0 = new com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider
            com.apple.mediaservices.amskit.AMSKit r1 = r1.amsKit
            r0.<init>(r1)
            return r0
    }

    private static final com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider metricsIdentifierProvider_delegate$lambda$7(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1) {
            com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider r0 = new com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider
            com.apple.mediaservices.amskit.AMSKit r1 = r1.amsKit
            r0.<init>(r1)
            return r0
    }

    private static final com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator uiAuthCoordinator_delegate$lambda$3(com.apple.mediaservices.amsfacade.internal.AmsApiImpl r6) {
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r0 = new com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator
            com.apple.mediaservices.amskit.AMSKit r1 = r6.amsKit
            com.apple.mediaservices.amskit.AndroidBundleInfo r2 = r6.bundleInfo
            com.apple.mediaservices.amsfacade.internal.AccountManager r3 = r6.getAccountManager()
            oi.a<com.apple.mediaservices.amskit.idms.IdMSBagService$Environment> r4 = r6.getEnvironment
            java.lang.String r5 = r6.appPackageName
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public java.lang.Object acceptPrivacy(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r3) {
            r2 = this;
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl$acceptPrivacy$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$acceptPrivacy$2
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.apiExceptionToErrorCode(r0, r3)
            return r2
    }

    @Override // java.lang.AutoCloseable
    public void close() {
            r0 = this;
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            r0.close()
            return
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public java.lang.Object getMediaToken(kotlin.coroutines.Continuation<? super java.lang.String> r3) {
            r2 = this;
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMediaToken$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMediaToken$2
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.apiExceptionToOptional(r0, r3)
            return r2
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public java.lang.Object getMetricsClientId(kotlin.coroutines.Continuation<? super java.lang.String> r3) {
            r2 = this;
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMetricsClientId$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMetricsClientId$2
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.apiExceptionToOptional(r0, r3)
            return r2
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public p308oi.q<p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> getPageViewWrapper$app_fuseRelease() {
            r0 = this;
            oi.q<oi.p<? super z0.n, ? super java.lang.Integer, kotlin.Unit>, z0.n, java.lang.Integer, kotlin.Unit> r0 = r0.pageViewWrapper
            return r0
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public java.lang.Object loginToICloud(kotlin.coroutines.Continuation<? super java.lang.String> r4) {
            r3 = this;
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r3 = r3.getICloudCoordinator()
            r0 = 1
            r1 = 0
            r2 = 0
            java.lang.Object r3 = com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.loginToICloud$default(r3, r2, r4, r0, r1)
            return r3
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public java.lang.Object needsPrivacyAcceptance(kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amsfacade.internal.AmsApiImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl$needsPrivacyAcceptance$1 r0 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl$needsPrivacyAcceptance$1 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$needsPrivacyAcceptance$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L3f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p020ai.r.b(r6)
            com.apple.mediaservices.amsfacade.internal.AccountManager r5 = r5.getAccountManager()
            r0.label = r3
            java.lang.Object r6 = r5.getActiveAccount$app_fuseRelease(r0)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            com.apple.mediaservices.amskit.accounts.MediaAccount r6 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r6
            if (r6 != 0) goto L46
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        L46:
            com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask r5 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.INSTANCE
            com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$PrivacyIdentifier$MusicIdentifier r0 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier.MusicIdentifier.INSTANCE
            com.apple.mediaservices.amskit.privacy.PrivacyProvider r1 = new com.apple.mediaservices.amskit.privacy.PrivacyProvider
            ai.z r2 = new ai.z
            r3 = 1
            r2.<init>(r3)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r2)
            java.util.Map r2 = p042bi.G.o(r3)
            r1.<init>(r2)
            boolean r5 = r5.getNeedsAcceptance(r0, r6, r1)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public java.lang.Object performBootstrapAuthenticateTask(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r3) {
            r2 = this;
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performBootstrapAuthenticateTask$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performBootstrapAuthenticateTask$2
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.apiExceptionToErrorCode(r0, r3)
            return r2
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public java.lang.Object performHeartBeat(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r3) {
            r2 = this;
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performHeartBeat$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performHeartBeat$2
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.apiExceptionToErrorCode(r0, r3)
            return r2
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public java.lang.Object performUISignIn$app_fuseRelease(android.content.Context r1, Nj.G r2, com.apple.mediaservices.amsfacade.AmsApi.AuthType r3, android.os.Bundle r4, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r6) {
            r0 = this;
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r0 = r0.getUiAuthCoordinator()
            java.lang.Object r0 = r0.performUIAuth(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public void reset() {
            r1 = this;
            monitor-enter(r1)
            r0 = 0
            r1._idMSBagService = r0     // Catch: java.lang.Throwable -> La
            r1.cachedIDMSEnv = r0     // Catch: java.lang.Throwable -> La
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)
            return
        La:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public java.lang.Object signIn(com.apple.mediaservices.amsfacade.AmsApi.AuthType r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Use AuthenticationDialogAms composable for UI-based auth"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public java.lang.Object signOut(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r3) {
            r2 = this;
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl$signOut$2 r0 = new com.apple.mediaservices.amsfacade.internal.AmsApiImpl$signOut$2
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.apiExceptionToErrorCode(r0, r3)
            return r2
    }
}
