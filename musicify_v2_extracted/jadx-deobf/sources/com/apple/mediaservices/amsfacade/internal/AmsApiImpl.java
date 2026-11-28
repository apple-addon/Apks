package com.apple.mediaservices.amsfacade.internal;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.C8549z;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import bi.C10055G;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.playback.C13449BR;
import com.apple.applemediaservices.onboardingkit.OnBoardingKit;
import com.apple.applemediaservices.onboardingkit.PrivacyBundle;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.DialogHandler;
import com.apple.mediaservices.amsfacade.Error;
import com.apple.mediaservices.amsfacade.ErrorCode;
import com.apple.mediaservices.amsfacade.ICloudConfig;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.accounts.SignOutTask;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.idms.HeartBeatTask;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amskit.mediaapi.MediaToken;
import com.apple.mediaservices.amskit.mediaapi.MediaTokenProvider;
import com.apple.mediaservices.amskit.metrics.MetricsIdentifierKey;
import com.apple.mediaservices.amskit.metrics.MetricsIdentifierProvider;
import com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask;
import com.apple.mediaservices.amskit.privacy.PrivacyProvider;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0673V;
import p093E5.C0999a;
import p279N5.C3847B;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p388Sa.C5811p;
import p388Sa.C5813r;
import p388Sa.C5814s;
import p437V.C6928b0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018JH\u0010#\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0014\u0010 \u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020\u00100\u000fH\u0090@¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b'\u0010%J\u0010\u0010)\u001a\u00020(H\u0096@¢\u0006\u0004\b)\u0010%J\u0012\u0010*\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b*\u0010%J\u0012\u0010+\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b+\u0010%J\u0010\u0010,\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b,\u0010%J\u0010\u0010-\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b-\u0010%J\u000f\u0010.\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00106R,\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f\u0012\u0004\u0012\u00020\u00100\u000f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0011\u00107\u001a\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010A\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010A\u001a\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010A\u001a\u0004\bQ\u0010RR\u001b\u0010X\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010A\u001a\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010Z¨\u0006\\"}, m26487d2 = {"Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;", "Lcom/apple/mediaservices/amsfacade/AmsApi;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "dialogHandler", "Lcom/apple/mediaservices/amsfacade/ICloudConfig;", "iCloudConfig", "", "appPackageName", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "getEnvironment", "Lkotlin/Function1;", "", "pageViewWrapper", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/DialogHandler;Lcom/apple/mediaservices/amsfacade/ICloudConfig;Ljava/lang/String;Loi/a;Loi/q;)V", "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "signIn", "(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Landroid/os/Bundle;", "signInBundle", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "onPageViewState", "performUISignIn$app_fuseRelease", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performUISignIn", "signOut", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginToICloud", "acceptPrivacy", "", "needsPrivacyAcceptance", "getMetricsClientId", "getMediaToken", "performHeartBeat", "performBootstrapAuthenticateTask", "reset", "()V", "close", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "Lcom/apple/mediaservices/amsfacade/ICloudConfig;", "Ljava/lang/String;", "Loi/a;", "Loi/q;", "getPageViewWrapper$app_fuseRelease", "()Loi/q;", "cachedIDMSEnv", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "_idMSBagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "accountManager$delegate", "Lai/k;", "getAccountManager", "()Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "accountManager", "Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;", "uiAuthCoordinator$delegate", "getUiAuthCoordinator", "()Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;", "uiAuthCoordinator", "Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;", "iCloudCoordinator$delegate", "getICloudCoordinator", "()Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;", "iCloudCoordinator", "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;", "mediaTokenProvider$delegate", "getMediaTokenProvider", "()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;", "mediaTokenProvider", "Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;", "metricsIdentifierProvider$delegate", "getMetricsIdentifierProvider", "()Lcom/apple/mediaservices/amskit/metrics/MetricsIdentifierProvider;", "metricsIdentifierProvider", "getIdMSBagService", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AmsApiImpl extends AmsApi {
    public static final int $stable = 8;
    private IdMSBagService _idMSBagService;

    /* JADX INFO: renamed from: accountManager$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k accountManager;
    private final AMSKit amsKit;
    private final String appPackageName;
    private final AndroidBundleInfo bundleInfo;
    private IdMSBagService.Environment cachedIDMSEnv;
    private final DialogHandler dialogHandler;
    private final InterfaceC21222a<IdMSBagService.Environment> getEnvironment;
    private final ICloudConfig iCloudConfig;

    /* JADX INFO: renamed from: iCloudCoordinator$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k iCloudCoordinator;

    /* JADX INFO: renamed from: mediaTokenProvider$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mediaTokenProvider;

    /* JADX INFO: renamed from: metricsIdentifierProvider$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k metricsIdentifierProvider;
    private final InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>, InterfaceC25604n, Integer, Unit> pageViewWrapper;

    /* JADX INFO: renamed from: uiAuthCoordinator$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k uiAuthCoordinator;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$acceptPrivacy$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m26487d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$acceptPrivacy$2", m24904f = "AmsApiImpl.kt", m24905l = {142, C13449BR.fullName}, m24906m = "invokeSuspend")
    public static final class C157162 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super ErrorCode>, Object> {
        int label;

        public C157162(Continuation<? super C157162> continuation) {
            super(1, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AmsApiImpl.this.new C157162(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0092, code lost:
        
            if (r15 == r0) goto L19;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AccountManager accountManager = AmsApiImpl.this.getAccountManager();
                this.label = 1;
                obj = accountManager.getActiveAccount$app_fuseRelease(this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Expected expected = (Expected) obj;
            if (expected instanceof Expected.Success) {
                return new ErrorCode(Error.Success, null, null, 6, null);
            }
            if (expected instanceof Expected.Failure) {
                return ErrorMappingKt.mapAmsException(((Expected.Failure) expected).getException());
            }
            throw new C8537n();
            MediaAccount mediaAccount = (MediaAccount) obj;
            if (mediaAccount == null) {
                return new ErrorCode(Error.AuthFailed, "No active account", null, 4, null);
            }
            BagService bagServiceInvoke$default = BagService.Companion.invoke$default(BagService.INSTANCE, AmsApiImpl.this.amsKit, AmsApiImpl.this.bundleInfo, null, 4, null);
            OnBoardingKit onBoardingKit = OnBoardingKit.INSTANCE;
            PrivacyBundle music = PrivacyBundle.INSTANCE.getMusic();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            int privacyContentVersion = onBoardingKit.getPrivacyContentVersion(music, AppleMusicApplication.C10541a.m15193a());
            AcceptPrivacyTask acceptPrivacyTask = AcceptPrivacyTask.INSTANCE;
            AMSKit aMSKit = AmsApiImpl.this.amsKit;
            AcceptPrivacyTask.PrivacyIdentifier.MusicIdentifier musicIdentifier = AcceptPrivacyTask.PrivacyIdentifier.MusicIdentifier.INSTANCE;
            AcceptPrivacyTask.SyncOptions.Sync sync = new AcceptPrivacyTask.SyncOptions.Sync(bagServiceInvoke$default);
            PrivacyProvider privacyProvider = new PrivacyProvider((Map<AcceptPrivacyTask.PrivacyIdentifier, C8549z>) C10055G.m14318o(new Pair(musicIdentifier, new C8549z(privacyContentVersion))));
            this.label = 2;
            obj = acceptPrivacyTask.accept(aMSKit, musicIdentifier, mediaAccount, sync, privacyProvider, this);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super ErrorCode> continuation) {
            return ((C157162) create(continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMediaToken$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, m26487d2 = {"<anonymous>", ""}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMediaToken$2", m24904f = "AmsApiImpl.kt", m24905l = {207}, m24906m = "invokeSuspend")
    public static final class C157172 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super String>, Object> {
        int label;

        public C157172(Continuation<? super C157172> continuation) {
            super(1, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AmsApiImpl.this.new C157172(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AndroidBundleInfo.BagProfile bagProfile = AmsApiImpl.this.bundleInfo.getBagProfile();
                String str = bagProfile != null ? bagProfile.name : null;
                AndroidBundleInfo.BagProfile bagProfile2 = AmsApiImpl.this.bundleInfo.getBagProfile();
                String str2 = bagProfile2 != null ? bagProfile2.version : null;
                MediaTokenProvider mediaTokenProvider = AmsApiImpl.this.getMediaTokenProvider();
                this.label = 1;
                obj = MediaTokenProvider.load$default(mediaTokenProvider, str, str2, null, this, 4, null);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return ((MediaToken) obj).getToken();
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C157172) create(continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMetricsClientId$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, m26487d2 = {"<anonymous>", ""}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$getMetricsClientId$2", m24904f = "AmsApiImpl.kt", m24905l = {C13449BR.imageUrl, C13449BR.indicatorColor}, m24906m = "invokeSuspend")
    public static final class C157182 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super String>, Object> {
        int label;

        public C157182(Continuation<? super C157182> continuation) {
            super(1, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AmsApiImpl.this.new C157182(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
        
            if (r0 == r6) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objMake;
            Object metricsIdentifier;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                BagService bagServiceInvoke$default = BagService.Companion.invoke$default(BagService.INSTANCE, AmsApiImpl.this.amsKit, AmsApiImpl.this.bundleInfo, null, 4, null);
                MetricsIdentifierKey.Companion companion = MetricsIdentifierKey.INSTANCE;
                AccountIdentity accountIdentityLocal = AccountIdentity.INSTANCE.local();
                this.label = 1;
                objMake = companion.make(bagServiceInvoke$default, "bagNamespace", accountIdentityLocal, "clientDomain", this);
                if (objMake != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                objMake = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                metricsIdentifier = obj;
            }
            Object orThrow = ((Expected) metricsIdentifier).getOrThrow();
            return orThrow;
            MetricsIdentifierProvider metricsIdentifierProvider = AmsApiImpl.this.getMetricsIdentifierProvider();
            this.label = 2;
            metricsIdentifier = metricsIdentifierProvider.getMetricsIdentifier((MetricsIdentifierKey) objMake, this);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super String> continuation) {
            return ((C157182) create(continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$needsPrivacyAcceptance$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl", m24904f = "AmsApiImpl.kt", m24905l = {C13449BR.hideEndMargin}, m24906m = "needsPrivacyAcceptance")
    public static final class C157191 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C157191(Continuation<? super C157191> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AmsApiImpl.this.needsPrivacyAcceptance(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performBootstrapAuthenticateTask$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m26487d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performBootstrapAuthenticateTask$2", m24904f = "AmsApiImpl.kt", m24905l = {224, C13449BR.isGreyedOut}, m24906m = "invokeSuspend")
    public static final class C157202 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super ErrorCode>, Object> {
        int label;

        public C157202(Continuation<? super C157202> continuation) {
            super(1, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AmsApiImpl.this.new C157202(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
        
            if (r0 == r6) goto L19;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object activeAccount$app_fuseRelease;
            Object objPerform;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AccountManager accountManager = AmsApiImpl.this.getAccountManager();
                this.label = 1;
                activeAccount$app_fuseRelease = accountManager.getActiveAccount$app_fuseRelease(this);
                if (activeAccount$app_fuseRelease != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                activeAccount$app_fuseRelease = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                objPerform = obj;
            }
            Objects.toString((AuthenticateResult) ((Expected) objPerform).getOrThrow());
            return new ErrorCode(Error.Success, null, null, 6, null);
            MediaAccount mediaAccount = (MediaAccount) activeAccount$app_fuseRelease;
            if (mediaAccount == null) {
                return new ErrorCode(Error.AuthFailed, "No active account", null, 4, null);
            }
            BagService bagServiceInvoke$default = BagService.Companion.invoke$default(BagService.INSTANCE, AmsApiImpl.this.amsKit, AmsApiImpl.this.bundleInfo, null, 4, null);
            BootstrapAuthenticateTask bootstrapAuthenticateTask = BootstrapAuthenticateTask.INSTANCE;
            AMSKit aMSKit = AmsApiImpl.this.amsKit;
            IdMSBagService idMSBagService = AmsApiImpl.this.getIdMSBagService();
            this.label = 2;
            objPerform = bootstrapAuthenticateTask.perform(aMSKit, bagServiceInvoke$default, idMSBagService, mediaAccount, this);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super ErrorCode> continuation) {
            return ((C157202) create(continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performHeartBeat$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m26487d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$performHeartBeat$2", m24904f = "AmsApiImpl.kt", m24905l = {C13449BR.isDarkBackground, C13449BR.isDigitalMaster}, m24906m = "invokeSuspend")
    public static final class C157212 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super ErrorCode>, Object> {
        int label;

        public C157212(Continuation<? super C157212> continuation) {
            super(1, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AmsApiImpl.this.new C157212(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
        
            if (r10 == r0) goto L19;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AccountManager accountManager = AmsApiImpl.this.getAccountManager();
                this.label = 1;
                obj = accountManager.getActiveAccount$app_fuseRelease(this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Objects.toString((Chrono.TimePoint) ((Expected) obj).getOrThrow());
            return new ErrorCode(Error.Success, null, null, 6, null);
            MediaAccount mediaAccount = (MediaAccount) obj;
            if (mediaAccount == null) {
                return new ErrorCode(Error.AuthFailed, "No active account", null, 4, null);
            }
            HeartBeatTask heartBeatTask = HeartBeatTask.INSTANCE;
            AMSKit aMSKit = AmsApiImpl.this.amsKit;
            IdMSBagService idMSBagService = AmsApiImpl.this.getIdMSBagService();
            this.label = 2;
            obj = heartBeatTask.perform(aMSKit, idMSBagService, mediaAccount, this);
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super ErrorCode> continuation) {
            return ((C157212) create(continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.AmsApiImpl$signOut$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m26487d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.AmsApiImpl$signOut$2", m24904f = "AmsApiImpl.kt", m24905l = {C13449BR.displayTextTitle, C13449BR.elapsedTimeFormatted, 126}, m24906m = "invokeSuspend")
    public static final class C157222 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super ErrorCode>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C157222(Continuation<? super C157222> continuation) {
            super(1, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AmsApiImpl.this.new C157222(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:28:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:30:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:32:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ff  */
        /* JADX WARN: Type inference failed for: r1v6, types: [T, com.apple.mediaservices.amsfacade.ErrorCode] */
        /* JADX WARN: Type inference failed for: r9v0, types: [T, com.apple.mediaservices.amsfacade.ErrorCode] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object activeAccount$app_fuseRelease;
            C19964F c19964f;
            Object objPerform;
            MediaAccount mediaAccount;
            Expected expected;
            AmsApiImpl amsApiImpl;
            AccountManager accountManager;
            C19964F c19964f2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AccountManager accountManager2 = AmsApiImpl.this.getAccountManager();
                this.label = 1;
                activeAccount$app_fuseRelease = accountManager2.getActiveAccount$app_fuseRelease(this);
                if (activeAccount$app_fuseRelease != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                activeAccount$app_fuseRelease = obj;
            } else {
                if (i10 == 2) {
                    C19964F c19964f3 = (C19964F) this.L$1;
                    mediaAccount = (MediaAccount) this.L$0;
                    C8541r.m11034b(obj);
                    c19964f = c19964f3;
                    objPerform = obj;
                    expected = (Expected) objPerform;
                    amsApiImpl = AmsApiImpl.this;
                    if (expected instanceof Expected.Success) {
                        amsApiImpl.reset();
                        accountManager = amsApiImpl.getAccountManager();
                        this.L$0 = c19964f;
                        this.L$1 = null;
                        this.label = 3;
                        if (accountManager.removeAccount$app_fuseRelease(mediaAccount, this) != enumC18475a) {
                            c19964f2 = c19964f;
                        }
                        return enumC18475a;
                    }
                    if (expected instanceof Expected.Failure) {
                        throw new C8537n();
                    }
                    C4060K.m6151c(Log.e("AmsApiImpl", "ams signOut: failure", ((Expected.Failure) expected).getException()));
                    return c19964f.f64587a;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19964f2 = (C19964F) this.L$0;
                C8541r.m11034b(obj);
            }
            c19964f2.f64587a = new ErrorCode(Error.Success, null, null, 6, null);
            c19964f = c19964f2;
            return c19964f.f64587a;
            MediaAccount mediaAccount2 = (MediaAccount) activeAccount$app_fuseRelease;
            if (mediaAccount2 == null) {
                return new ErrorCode(Error.Success, null, null, 6, null);
            }
            c19964f = new C19964F();
            c19964f.f64587a = new ErrorCode(Error.DefaultFailure, null, null, 6, null);
            BagService bagServiceInvoke$default = BagService.Companion.invoke$default(BagService.INSTANCE, AmsApiImpl.this.amsKit, AmsApiImpl.this.bundleInfo, null, 4, null);
            String accountClientIdentifier = AmsApiImpl.this.bundleInfo.getAccountClientIdentifier();
            C19981l.m26522d(accountClientIdentifier);
            mediaAccount2.setIsActive(false, accountClientIdentifier);
            SignOutTask signOutTask = SignOutTask.INSTANCE;
            AMSKit aMSKit = AmsApiImpl.this.amsKit;
            IdMSBagService idMSBagService = AmsApiImpl.this.getIdMSBagService();
            this.L$0 = mediaAccount2;
            this.L$1 = c19964f;
            this.label = 2;
            objPerform = signOutTask.perform(aMSKit, bagServiceInvoke$default, idMSBagService, mediaAccount2, this);
            if (objPerform != enumC18475a) {
                mediaAccount = mediaAccount2;
                expected = (Expected) objPerform;
                amsApiImpl = AmsApiImpl.this;
                if (expected instanceof Expected.Success) {
                    amsApiImpl.reset();
                    accountManager = amsApiImpl.getAccountManager();
                    this.L$0 = c19964f;
                    this.L$1 = null;
                    this.label = 3;
                    if (accountManager.removeAccount$app_fuseRelease(mediaAccount, this) != enumC18475a) {
                        c19964f2 = c19964f;
                        c19964f2.f64587a = new ErrorCode(Error.Success, null, null, 6, null);
                        c19964f = c19964f2;
                    }
                } else {
                    if (expected instanceof Expected.Failure) {
                        throw new C8537n();
                    }
                    C4060K.m6151c(Log.e("AmsApiImpl", "ams signOut: failure", ((Expected.Failure) expected).getException()));
                }
                return c19964f.f64587a;
            }
            return enumC18475a;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Continuation<? super ErrorCode> continuation) {
            return ((C157222) create(continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public /* synthetic */ AmsApiImpl(AMSKit aMSKit, AndroidBundleInfo androidBundleInfo, DialogHandler dialogHandler, ICloudConfig iCloudConfig, String str, InterfaceC21222a interfaceC21222a, InterfaceC21238q interfaceC21238q, int i10, C19976g c19976g) {
        this(aMSKit, androidBundleInfo, dialogHandler, iCloudConfig, (i10 & 16) != 0 ? "" : str, (i10 & 32) != 0 ? new C6928b0(3) : interfaceC21222a, interfaceC21238q);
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
                C19981l.m26522d(idMSBagService);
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
        return new ICloudCoordinator(amsApiImpl.amsKit, amsApiImpl.getAccountManager(), amsApiImpl.dialogHandler, new C0999a(amsApiImpl, 7), new AmsApiImpl$iCloudCoordinator$2$2(amsApiImpl, null));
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
        return ErrorMappingKt.apiExceptionToErrorCode(new C157162(null), continuation);
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        this.amsKit.close();
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object getMediaToken(Continuation<? super String> continuation) {
        return ErrorMappingKt.apiExceptionToOptional(new C157172(null), continuation);
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object getMetricsClientId(Continuation<? super String> continuation) {
        return ErrorMappingKt.apiExceptionToOptional(new C157182(null), continuation);
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>, InterfaceC25604n, Integer, Unit> getPageViewWrapper$app_fuseRelease() {
        return this.pageViewWrapper;
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object loginToICloud(Continuation<? super String> continuation) {
        return ICloudCoordinator.loginToICloud$default(getICloudCoordinator(), false, continuation, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object needsPrivacyAcceptance(Continuation<? super Boolean> continuation) {
        C157191 c157191;
        if (continuation instanceof C157191) {
            c157191 = (C157191) continuation;
            int i10 = c157191.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157191.label = i10 - Integer.MIN_VALUE;
            } else {
                c157191 = new C157191(continuation);
            }
        } else {
            c157191 = new C157191(continuation);
        }
        Object activeAccount$app_fuseRelease = c157191.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157191.label;
        if (i11 == 0) {
            C8541r.m11034b(activeAccount$app_fuseRelease);
            AccountManager accountManager = getAccountManager();
            c157191.label = 1;
            activeAccount$app_fuseRelease = accountManager.getActiveAccount$app_fuseRelease(c157191);
            if (activeAccount$app_fuseRelease == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(activeAccount$app_fuseRelease);
        }
        MediaAccount mediaAccount = (MediaAccount) activeAccount$app_fuseRelease;
        if (mediaAccount == null) {
            return Boolean.FALSE;
        }
        AcceptPrivacyTask acceptPrivacyTask = AcceptPrivacyTask.INSTANCE;
        AcceptPrivacyTask.PrivacyIdentifier.MusicIdentifier musicIdentifier = AcceptPrivacyTask.PrivacyIdentifier.MusicIdentifier.INSTANCE;
        return Boolean.valueOf(acceptPrivacyTask.getNeedsAcceptance(musicIdentifier, mediaAccount, new PrivacyProvider((Map<AcceptPrivacyTask.PrivacyIdentifier, C8549z>) C10055G.m14318o(new Pair(musicIdentifier, new C8549z(1L))))));
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object performBootstrapAuthenticateTask(Continuation<? super ErrorCode> continuation) {
        return ErrorMappingKt.apiExceptionToErrorCode(new C157202(null), continuation);
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object performHeartBeat(Continuation<? super ErrorCode> continuation) {
        return ErrorMappingKt.apiExceptionToErrorCode(new C157212(null), continuation);
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object performUISignIn$app_fuseRelease(Context context, InterfaceC4052G interfaceC4052G, AmsApi.AuthType authType, Bundle bundle, InterfaceC21233l<? super PageViewState, Unit> interfaceC21233l, Continuation<? super ErrorCode> continuation) {
        return getUiAuthCoordinator().performUIAuth(context, interfaceC4052G, authType, bundle, interfaceC21233l, continuation);
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public void reset() {
        synchronized (this) {
            this._idMSBagService = null;
            this.cachedIDMSEnv = null;
            Unit unit = Unit.f64582a;
        }
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object signIn(AmsApi.AuthType authType, Continuation<? super ErrorCode> continuation) {
        throw new UnsupportedOperationException("Use AuthenticationDialogAms composable for UI-based auth");
    }

    @Override // com.apple.mediaservices.amsfacade.AmsApi
    public Object signOut(Continuation<? super ErrorCode> continuation) {
        return ErrorMappingKt.apiExceptionToErrorCode(new C157222(null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AmsApiImpl(AMSKit amsKit, AndroidBundleInfo bundleInfo, DialogHandler dialogHandler, ICloudConfig iCloudConfig, String appPackageName, InterfaceC21222a<? extends IdMSBagService.Environment> getEnvironment, InterfaceC21238q<? super InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>, ? super InterfaceC25604n, ? super Integer, Unit> pageViewWrapper) {
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        C19981l.m26525g(dialogHandler, "dialogHandler");
        C19981l.m26525g(appPackageName, "appPackageName");
        C19981l.m26525g(getEnvironment, "getEnvironment");
        C19981l.m26525g(pageViewWrapper, "pageViewWrapper");
        this.amsKit = amsKit;
        this.bundleInfo = bundleInfo;
        this.dialogHandler = dialogHandler;
        this.iCloudConfig = iCloudConfig;
        this.appPackageName = appPackageName;
        this.getEnvironment = getEnvironment;
        this.pageViewWrapper = pageViewWrapper;
        this.accountManager = C8535l.m11031b(new C5811p(this, 7));
        int i10 = 5;
        this.uiAuthCoordinator = C8535l.m11031b(new C0673V(this, i10));
        this.iCloudCoordinator = C8535l.m11031b(new C5813r(this, i10));
        this.mediaTokenProvider = C8535l.m11031b(new C5814s(this, 4));
        this.metricsIdentifierProvider = C8535l.m11031b(new C3847B(this, 8));
    }
}
