package com.apple.mediaservices.amsfacade.internal;

import Ck.V;
import N5.B;
import Nj.K;
import Sa.C2142p;
import Sa.C2144s;
import V.b0;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.DialogHandler;
import com.apple.mediaservices.amsfacade.Error;
import com.apple.mediaservices.amsfacade.ErrorCode;
import com.apple.mediaservices.amsfacade.ICloudConfig;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.accounts.SignOutTask;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amskit.mediaapi.MediaToken;
import com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider;
import com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider;
import com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask;
import com.apple.mediaservices.amskit.privacy.PrivacyProvider;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.F;
import p020ai.k;
import p020ai.n;
import p020ai.r;
import p020ai.z;
import p042bi.G;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018JH\u0010#\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0014\u0010 \u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u00100\u000fH\u0090@¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b'\u0010%J\u0010\u0010)\u001a\u00020(H\u0096@¢\u0006\u0004\b)\u0010%J\u0012\u0010*\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b*\u0010%J\u0012\u0010+\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b+\u0010%J\u0010\u0010,\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b,\u0010%J\u0010\u0010-\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b-\u0010%J\u000f\u0010.\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00106R,\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f\u0012\u0004\u0012\u00020\u00100\u000f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0011\u00107\u001a\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010A\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010A\u001a\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010A\u001a\u0004\bQ\u0010RR\u001b\u0010X\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010A\u001a\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010Z¨\u0006\\"}, d2 = {"Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "dialogHandler", "Lcom/apple/mediaservices/amsfacade/ICloudConfig;", "iCloudConfig", "", "appPackageName", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "getEnvironment", "Lkotlin/Function1;", "", "pageViewWrapper", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/DialogHandler;Lcom/apple/mediaservices/amsfacade/ICloudConfig;Ljava/lang/String;Loi/a;Loi/q;)V", "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "signIn", "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Landroid/os/Bundle;", "signInBundle", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "onPageViewState", "performUISignIn$app_fuseRelease", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performUISignIn", "signOut", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginToICloud", "acceptPrivacy", "", "needsPrivacyAcceptance", "getMetricsClientId", "getMediaToken", "performHeartBeat", "performBootstrapAuthenticateTask", "reset", "()V", "close", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "Lcom/apple/mediaservices/amsfacade/ICloudConfig;", "Ljava/lang/String;", "Loi/a;", "Loi/q;", "getPageViewWrapper$app_fuseRelease", "()Loi/q;", "cachedIDMSEnv", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "_idMSBagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "accountManager$delegate", "Lai/k;", "getAccountManager", "()Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "accountManager", "Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;", "uiAuthCoordinator$delegate", "getUiAuthCoordinator", "()Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;", "uiAuthCoordinator", "Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;", "iCloudCoordinator$delegate", "getICloudCoordinator", "()Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;", "iCloudCoordinator", "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;", "mediaTokenProvider$delegate", "getMediaTokenProvider", "()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;", "mediaTokenProvider", "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;", "metricsIdentifierProvider$delegate", "getMetricsIdentifierProvider", "()Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;", "metricsIdentifierProvider", "getIdMSBagService", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AmsApiImpl extends AmsApi {
    public static final int $stable = 8;
    private IdMSBagService _idMSBagService;

    /* JADX INFO: renamed from: accountManager$delegate, reason: from kotlin metadata */
    private final k accountManager;
    private final AMSKit amsKit;
    private final String appPackageName;
    private final AndroidBundleInfo bundleInfo;
    private IdMSBagService.Environment cachedIDMSEnv;
    private final DialogHandler dialogHandler;
    private final p308oi.a<IdMSBagService.Environment> getEnvironment;
    private final ICloudConfig iCloudConfig;

    /* JADX INFO: renamed from: iCloudCoordinator$delegate, reason: from kotlin metadata */
    private final k iCloudCoordinator;

    /* JADX INFO: renamed from: mediaTokenProvider$delegate, reason: from kotlin metadata */
    private final k mediaTokenProvider;

    /* JADX INFO: renamed from: metricsIdentifierProvider$delegate, reason: from kotlin metadata */
    private final k metricsIdentifierProvider;
    private final q<p<? super InterfaceC6988n, ? super Integer, Unit>, InterfaceC6988n, Integer, Unit> pageViewWrapper;

    /* JADX INFO: renamed from: uiAuthCoordinator$delegate, reason: from kotlin metadata */
    private final k uiAuthCoordinator;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$acceptPrivacy$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$acceptPrivacy$2", f = "AmsApiImpl.kt", l = {142, BR.fullName}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements l<Continuation<? super ErrorCode>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AmsApiImpl.this.new AnonymousClass2(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0092, code lost:
        
            if (r15 == r0) goto L19;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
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
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r15 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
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
                com.apple.mediaservices.amskit.bag.BagService$Companion r8 = com.apple.mediaservices.amskit.bag.BagService.INSTANCE
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r15 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
                com.apple.mediaservices.amskit.AMSKit r9 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r15)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r15 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
                com.apple.mediaservices.amskit.AndroidBundleInfo r10 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getBundleInfo$p(r15)
                r13 = 0
                r11 = 0
                r12 = 4
                com.apple.mediaservices.amskit.bag.BagService r15 = com.apple.mediaservices.amskit.bag.BagService.Companion.invoke$default(r8, r9, r10, r11, r12, r13)
                com.apple.applemediaservices.onboardingkit.OnBoardingKit r1 = com.apple.applemediaservices.onboardingkit.OnBoardingKit.INSTANCE
                com.apple.applemediaservices.onboardingkit.PrivacyBundle$Companion r3 = com.apple.applemediaservices.onboardingkit.PrivacyBundle.INSTANCE
                com.apple.applemediaservices.onboardingkit.PrivacyBundle r3 = r3.getMusic()
                com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
                int r1 = r1.getPrivacyContentVersion(r3, r4)
                com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask r3 = com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.INSTANCE
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r4 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsfacade.internal.AmsApiImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super ErrorCode> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMediaToken$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMediaToken$2", f = "AmsApiImpl.kt", l = {207}, m = "invokeSuspend")
    public static final class C41982 extends i implements l<Continuation<? super String>, Object> {
        int label;

        public C41982(Continuation<? super C41982> continuation) {
            super(1, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AmsApiImpl.this.new C41982(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                AndroidBundleInfo.BagProfile bagProfile = AmsApiImpl.this.bundleInfo.getBagProfile();
                String str = bagProfile != null ? bagProfile.name : null;
                AndroidBundleInfo.BagProfile bagProfile2 = AmsApiImpl.this.bundleInfo.getBagProfile();
                String str2 = bagProfile2 != null ? bagProfile2.version : null;
                MediaTokenProvider mediaTokenProvider = AmsApiImpl.this.getMediaTokenProvider();
                this.label = 1;
                obj = MediaTokenProvider.load$default(mediaTokenProvider, str, str2, null, this, 4, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return ((MediaToken) obj).getToken();
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C41982) create(continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMetricsClientId$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMetricsClientId$2", f = "AmsApiImpl.kt", l = {BR.imageUrl, BR.indicatorColor}, m = "invokeSuspend")
    public static final class C41992 extends i implements l<Continuation<? super String>, Object> {
        int label;

        public C41992(Continuation<? super C41992> continuation) {
            super(1, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AmsApiImpl.this.new C41992(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
        
            if (r0 == r6) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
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
                com.apple.mediaservices.amskit.bag.BagService$Companion r8 = com.apple.mediaservices.amskit.bag.BagService.INSTANCE
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
                com.apple.mediaservices.amskit.AMSKit r9 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r0)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
                com.apple.mediaservices.amskit.AndroidBundleInfo r10 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getBundleInfo$p(r0)
                r12 = 4
                r13 = 0
                r11 = 0
                com.apple.mediaservices.amskit.bag.BagService r0 = com.apple.mediaservices.amskit.bag.BagService.Companion.invoke$default(r8, r9, r10, r11, r12, r13)
                r2 = r0
                com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey$Companion r0 = com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey.INSTANCE
                com.apple.mediaservices.amskit.accounts.AccountIdentity$Companion r3 = com.apple.mediaservices.amskit.accounts.AccountIdentity.INSTANCE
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
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r1 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C41992.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C41992) create(continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$needsPrivacyAcceptance$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl", f = "AmsApiImpl.kt", l = {BR.hideEndMargin}, m = "needsPrivacyAcceptance")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AmsApiImpl.this.needsPrivacyAcceptance(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performBootstrapAuthenticateTask$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performBootstrapAuthenticateTask$2", f = "AmsApiImpl.kt", l = {224, BR.isGreyedOut}, m = "invokeSuspend")
    public static final class C42002 extends i implements l<Continuation<? super ErrorCode>, Object> {
        int label;

        public C42002(Continuation<? super C42002> continuation) {
            super(1, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AmsApiImpl.this.new C42002(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
        
            if (r0 == r6) goto L19;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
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
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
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
                com.apple.mediaservices.amskit.bag.BagService$Companion r8 = com.apple.mediaservices.amskit.bag.BagService.INSTANCE
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
                com.apple.mediaservices.amskit.AMSKit r9 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r0)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r0 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
                com.apple.mediaservices.amskit.AndroidBundleInfo r10 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getBundleInfo$p(r0)
                r12 = 4
                r13 = 0
                r11 = 0
                com.apple.mediaservices.amskit.bag.BagService r2 = com.apple.mediaservices.amskit.bag.BagService.Companion.invoke$default(r8, r9, r10, r11, r12, r13)
                com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask r0 = com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask.INSTANCE
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r3 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
                com.apple.mediaservices.amskit.AMSKit r3 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r3)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r7 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C42002.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super ErrorCode> continuation) {
            return ((C42002) create(continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performHeartBeat$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performHeartBeat$2", f = "AmsApiImpl.kt", l = {BR.isDarkBackground, BR.isDigitalMaster}, m = "invokeSuspend")
    public static final class C42012 extends i implements l<Continuation<? super ErrorCode>, Object> {
        int label;

        public C42012(Continuation<? super C42012> continuation) {
            super(1, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AmsApiImpl.this.new C42012(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
        
            if (r10 == r0) goto L19;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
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
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r10 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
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
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r3 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
                com.apple.mediaservices.amskit.AMSKit r3 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.access$getAmsKit$p(r3)
                com.apple.mediaservices.amsfacade.internal.AmsApiImpl r4 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.this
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
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsfacade.internal.AmsApiImpl.C42012.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super ErrorCode> continuation) {
            return ((C42012) create(continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$signOut$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$signOut$2", f = "AmsApiImpl.kt", l = {BR.displayTextTitle, BR.elapsedTimeFormatted, 126}, m = "invokeSuspend")
    public static final class C42022 extends i implements l<Continuation<? super ErrorCode>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C42022(Continuation<? super C42022> continuation) {
            super(1, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AmsApiImpl.this.new C42022(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:28:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:30:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:32:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ff  */
        /* JADX WARN: Type inference failed for: r1v6, types: [T, com.apple.mediaservices.amsfacade.ErrorCode] */
        /* JADX WARN: Type inference failed for: r9v0, types: [T, com.apple.mediaservices.amsfacade.ErrorCode] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object activeAccount$app_fuseRelease;
            F f10;
            Object objPerform;
            MediaAccount mediaAccount;
            Expected expected;
            AmsApiImpl amsApiImpl;
            AccountManager accountManager;
            F f11;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                AccountManager accountManager2 = AmsApiImpl.this.getAccountManager();
                this.label = 1;
                activeAccount$app_fuseRelease = accountManager2.getActiveAccount$app_fuseRelease(this);
                if (activeAccount$app_fuseRelease != aVar) {
                }
                return aVar;
            }
            if (i10 == 1) {
                r.b(obj);
                activeAccount$app_fuseRelease = obj;
            } else {
                if (i10 == 2) {
                    F f12 = (F) this.L$1;
                    mediaAccount = (MediaAccount) this.L$0;
                    r.b(obj);
                    f10 = f12;
                    objPerform = obj;
                    expected = (Expected) objPerform;
                    amsApiImpl = AmsApiImpl.this;
                    if (expected instanceof Expected.Success) {
                        amsApiImpl.reset();
                        accountManager = amsApiImpl.getAccountManager();
                        this.L$0 = f10;
                        this.L$1 = null;
                        this.label = 3;
                        if (accountManager.removeAccount$app_fuseRelease(mediaAccount, this) != aVar) {
                            f11 = f10;
                        }
                        return aVar;
                    }
                    if (expected instanceof Expected.Failure) {
                        throw new n();
                    }
                    K.c(Log.e("AmsApiImpl", "ams signOut: failure", ((Expected.Failure) expected).getException()));
                    return f10.f62969a;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f11 = (F) this.L$0;
                r.b(obj);
            }
            f11.f62969a = new ErrorCode(Error.Success, null, null, 6, null);
            f10 = f11;
            return f10.f62969a;
            MediaAccount mediaAccount2 = (MediaAccount) activeAccount$app_fuseRelease;
            if (mediaAccount2 == null) {
                return new ErrorCode(Error.Success, null, null, 6, null);
            }
            f10 = new F();
            f10.f62969a = new ErrorCode(Error.DefaultFailure, null, null, 6, null);
            BagService bagServiceInvoke$default = BagService.Companion.invoke$default(BagService.INSTANCE, AmsApiImpl.this.amsKit, AmsApiImpl.this.bundleInfo, null, 4, null);
            String accountClientIdentifier = AmsApiImpl.this.bundleInfo.getAccountClientIdentifier();
            kotlin.jvm.internal.l.d(accountClientIdentifier);
            mediaAccount2.setIsActive(false, accountClientIdentifier);
            SignOutTask signOutTask = SignOutTask.INSTANCE;
            AMSKit aMSKit = AmsApiImpl.this.amsKit;
            IdMSBagService idMSBagService = AmsApiImpl.this.getIdMSBagService();
            this.L$0 = mediaAccount2;
            this.L$1 = f10;
            this.label = 2;
            objPerform = signOutTask.perform(aMSKit, bagServiceInvoke$default, idMSBagService, mediaAccount2, this);
            if (objPerform != aVar) {
                mediaAccount = mediaAccount2;
                expected = (Expected) objPerform;
                amsApiImpl = AmsApiImpl.this;
                if (expected instanceof Expected.Success) {
                    amsApiImpl.reset();
                    accountManager = amsApiImpl.getAccountManager();
                    this.L$0 = f10;
                    this.L$1 = null;
                    this.label = 3;
                    if (accountManager.removeAccount$app_fuseRelease(mediaAccount, this) != aVar) {
                        f11 = f10;
                        f11.f62969a = new ErrorCode(Error.Success, null, null, 6, null);
                        f10 = f11;
                    }
                } else {
                    if (expected instanceof Expected.Failure) {
                        throw new n();
                    }
                    K.c(Log.e("AmsApiImpl", "ams signOut: failure", ((Expected.Failure) expected).getException()));
                }
                return f10.f62969a;
            }
            return aVar;
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super ErrorCode> continuation) {
            return ((C42022) create(continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    public /* synthetic */ AmsApiImpl(AMSKit aMSKit, AndroidBundleInfo androidBundleInfo, DialogHandler dialogHandler, ICloudConfig iCloudConfig, String str, p308oi.a aVar, q qVar, int i10, C5263g c5263g) {
        this(aMSKit, androidBundleInfo, dialogHandler, iCloudConfig, (i10 & 16) != 0 ? "" : str, (i10 & 32) != 0 ? new b0(3) : aVar, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AccountManager accountManager_delegate$lambda$2(AmsApiImpl amsApiImpl) {
        return new AccountManager(amsApiImpl.amsKit, amsApiImpl.bundleInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AccountManager getAccountManager() {
        return (AccountManager) this.accountManager.getValue();
    }

    private final ICloudCoordinator getICloudCoordinator() {
        return (ICloudCoordinator) this.iCloudCoordinator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IdMSBagService getIdMSBagService() {
        IdMSBagService idMSBagService;
        synchronized (this) {
            try {
                IdMSBagService.Environment environmentInvoke = this.getEnvironment.invoke();
                if (this._idMSBagService == null || environmentInvoke != this.cachedIDMSEnv) {
                    this._idMSBagService = new IdMSBagService(this.amsKit, environmentInvoke);
                    this.cachedIDMSEnv = environmentInvoke;
                }
                idMSBagService = this._idMSBagService;
                kotlin.jvm.internal.l.d(idMSBagService);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return idMSBagService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaTokenProvider getMediaTokenProvider() {
        return (MediaTokenProvider) this.mediaTokenProvider.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MetricsIdentifierProvider getMetricsIdentifierProvider() {
        return (MetricsIdentifierProvider) this.metricsIdentifierProvider.getValue();
    }

    private final UIAuthCoordinator getUiAuthCoordinator() {
        return (UIAuthCoordinator) this.uiAuthCoordinator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ICloudCoordinator iCloudCoordinator_delegate$lambda$5(AmsApiImpl amsApiImpl) {
        return new ICloudCoordinator(amsApiImpl.amsKit, amsApiImpl.getAccountManager(), amsApiImpl.dialogHandler, new E5.a(amsApiImpl, 7), new AmsApiImpl$iCloudCoordinator$2$2(amsApiImpl, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IdMSBagService.Environment iCloudCoordinator_delegate$lambda$5$lambda$4(AmsApiImpl amsApiImpl) {
        IdMSBagService.Environment idmsEnvironment;
        ICloudConfig iCloudConfig = amsApiImpl.iCloudConfig;
        return (iCloudConfig == null || (idmsEnvironment = iCloudConfig.getIdmsEnvironment()) == null) ? IdMSBagService.Environment.Production : idmsEnvironment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaTokenProvider mediaTokenProvider_delegate$lambda$6(AmsApiImpl amsApiImpl) {
        return new MediaTokenProvider(amsApiImpl.amsKit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MetricsIdentifierProvider metricsIdentifierProvider_delegate$lambda$7(AmsApiImpl amsApiImpl) {
        return new MetricsIdentifierProvider(amsApiImpl.amsKit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UIAuthCoordinator uiAuthCoordinator_delegate$lambda$3(AmsApiImpl amsApiImpl) {
        return new UIAuthCoordinator(amsApiImpl.amsKit, amsApiImpl.bundleInfo, amsApiImpl.getAccountManager(), amsApiImpl.getEnvironment, amsApiImpl.appPackageName);
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object acceptPrivacy(Continuation<? super ErrorCode> continuation) {
        return ErrorMappingKt.apiExceptionToErrorCode(new AnonymousClass2(null), continuation);
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        this.amsKit.close();
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object getMediaToken(Continuation<? super String> continuation) {
        return ErrorMappingKt.apiExceptionToOptional(new C41982(null), continuation);
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object getMetricsClientId(Continuation<? super String> continuation) {
        return ErrorMappingKt.apiExceptionToOptional(new C41992(null), continuation);
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public q<p<? super InterfaceC6988n, ? super Integer, Unit>, InterfaceC6988n, Integer, Unit> getPageViewWrapper$app_fuseRelease() {
        return this.pageViewWrapper;
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object loginToICloud(Continuation<? super String> continuation) {
        return ICloudCoordinator.loginToICloud$default(getICloudCoordinator(), false, continuation, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object needsPrivacyAcceptance(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object activeAccount$app_fuseRelease = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(activeAccount$app_fuseRelease);
            AccountManager accountManager = getAccountManager();
            anonymousClass1.label = 1;
            activeAccount$app_fuseRelease = accountManager.getActiveAccount$app_fuseRelease(anonymousClass1);
            if (activeAccount$app_fuseRelease == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(activeAccount$app_fuseRelease);
        }
        MediaAccount mediaAccount = (MediaAccount) activeAccount$app_fuseRelease;
        if (mediaAccount == null) {
            return Boolean.FALSE;
        }
        AcceptPrivacyTask acceptPrivacyTask = AcceptPrivacyTask.INSTANCE;
        AcceptPrivacyTask.PrivacyIdentifier.MusicIdentifier musicIdentifier = AcceptPrivacyTask.PrivacyIdentifier.MusicIdentifier.INSTANCE;
        return Boolean.valueOf(acceptPrivacyTask.getNeedsAcceptance(musicIdentifier, mediaAccount, new PrivacyProvider((Map<AcceptPrivacyTask.PrivacyIdentifier, z>) G.o(new Pair(musicIdentifier, new z(1L))))));
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object performBootstrapAuthenticateTask(Continuation<? super ErrorCode> continuation) {
        return ErrorMappingKt.apiExceptionToErrorCode(new C42002(null), continuation);
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object performHeartBeat(Continuation<? super ErrorCode> continuation) {
        return ErrorMappingKt.apiExceptionToErrorCode(new C42012(null), continuation);
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object performUISignIn$app_fuseRelease(Context context, Nj.G g10, AmsApi.AuthType authType, Bundle bundle, l<? super PageViewState, Unit> lVar, Continuation<? super ErrorCode> continuation) {
        return getUiAuthCoordinator().performUIAuth(context, g10, authType, bundle, lVar, continuation);
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public void reset() {
        synchronized (this) {
            this._idMSBagService = null;
            this.cachedIDMSEnv = null;
            Unit unit = Unit.f62964a;
        }
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object signIn(AmsApi.AuthType authType, Continuation<? super ErrorCode> continuation) {
        throw new UnsupportedOperationException("Use AuthenticationDialogAms composable for UI-based auth");
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object signOut(Continuation<? super ErrorCode> continuation) {
        return ErrorMappingKt.apiExceptionToErrorCode(new C42022(null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AmsApiImpl(AMSKit amsKit, AndroidBundleInfo bundleInfo, DialogHandler dialogHandler, ICloudConfig iCloudConfig, String appPackageName, p308oi.a<? extends IdMSBagService.Environment> getEnvironment, q<? super p<? super InterfaceC6988n, ? super Integer, Unit>, ? super InterfaceC6988n, ? super Integer, Unit> pageViewWrapper) {
        kotlin.jvm.internal.l.g(amsKit, "amsKit");
        kotlin.jvm.internal.l.g(bundleInfo, "bundleInfo");
        kotlin.jvm.internal.l.g(dialogHandler, "dialogHandler");
        kotlin.jvm.internal.l.g(appPackageName, "appPackageName");
        kotlin.jvm.internal.l.g(getEnvironment, "getEnvironment");
        kotlin.jvm.internal.l.g(pageViewWrapper, "pageViewWrapper");
        this.amsKit = amsKit;
        this.bundleInfo = bundleInfo;
        this.dialogHandler = dialogHandler;
        this.iCloudConfig = iCloudConfig;
        this.appPackageName = appPackageName;
        this.getEnvironment = getEnvironment;
        this.pageViewWrapper = pageViewWrapper;
        this.accountManager = p020ai.l.b(new C2142p(this, 7));
        int i10 = 5;
        this.uiAuthCoordinator = p020ai.l.b(new V(this, i10));
        this.iCloudCoordinator = p020ai.l.b(new Sa.r(this, i10));
        this.mediaTokenProvider = p020ai.l.b(new C2144s(this, 4));
        this.metricsIdentifierProvider = p020ai.l.b(new B(this, 8));
    }
}
