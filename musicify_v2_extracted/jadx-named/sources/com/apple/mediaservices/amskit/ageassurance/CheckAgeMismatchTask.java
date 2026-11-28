package com.apple.mediaservices.amskit.ageassurance;

import ai.C8537n;
import ai.C8541r;
import android.app.Activity;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bag.BagServiceImpl;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.network.FinanceRequestHandler;
import com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor;
import com.apple.mediaservices.amskit.network.IHandlerAdaptorKt;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p279N5.C3874b0;
import p292Nj.C4050F;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0087@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/CheckAgeMismatchTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "activity", "Landroid/app/Activity;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "bag", "Lcom/apple/mediaservices/amskit/bag/BagService;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "handler", "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;", "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CheckAgeMismatchTask {
    public static final CheckAgeMismatchTask INSTANCE = new CheckAgeMismatchTask();

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask$perform$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amskit/bindings/Expected;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask$perform$2", m24904f = "CheckAgeMismatchTask.kt", m24905l = {41, 72}, m24906m = "invokeSuspend")
    public static final class C157582 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Expected<Unit>>, Object> {
        final /* synthetic */ MediaAccount $account;
        final /* synthetic */ Activity $activity;
        final /* synthetic */ AMSKit $amsKit;
        final /* synthetic */ BagService $bag;
        final /* synthetic */ FinanceRequestHandler $handler;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C157582(AMSKit aMSKit, Activity activity, FinanceRequestHandler financeRequestHandler, MediaAccount mediaAccount, BagService bagService, Continuation<? super C157582> continuation) {
            super(2, continuation);
            this.$amsKit = aMSKit;
            this.$activity = activity;
            this.$handler = financeRequestHandler;
            this.$account = mediaAccount;
            this.$bag = bagService;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C157582 c157582 = new C157582(this.$amsKit, this.$activity, this.$handler, this.$account, this.$bag, continuation);
            c157582.L$0 = obj;
            return c157582;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r1v20 */
        /* JADX WARN: Type inference failed for: r9v0, types: [com.apple.mediaservices.amskit.ageassurance.CheckAgeMismatchTask$perform$2, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference failed for: r9v16 */
        /* JADX WARN: Type inference failed for: r9v19 */
        /* JADX WARN: Type inference failed for: r9v26 */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Throwable th2;
            ?? r10;
            InterfaceC4052G interfaceC4052G;
            Throwable th3;
            AutoCloseable autoCloseable;
            AutoCloseable autoCloseable2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    interfaceC4052G = (InterfaceC4052G) this.L$0;
                    ExternalAgeSignalsProvider externalAgeSignalsProvider = this.$amsKit.get_externalAgeSignalsProvider();
                    Activity activity = this.$activity;
                    this.L$0 = interfaceC4052G;
                    this.label = 1;
                    obj = externalAgeSignalsProvider.getAgeSignals(activity, this);
                    if (obj != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    autoCloseable = (AutoCloseable) this.L$1;
                    autoCloseable2 = (AutoCloseable) this.L$0;
                    try {
                        C8541r.m11034b(obj);
                        autoCloseable2 = autoCloseable2;
                        Expected expected = (Expected) obj;
                        C3874b0.m5957b(autoCloseable, null);
                        C3874b0.m5957b(autoCloseable2, null);
                        return expected;
                    } catch (Throwable th4) {
                        th3 = th4;
                        this = autoCloseable2;
                        try {
                            throw th3;
                        } catch (Throwable th5) {
                            C3874b0.m5957b(autoCloseable, th3);
                            throw th5;
                        }
                    }
                }
                interfaceC4052G = (InterfaceC4052G) this.L$0;
                C8541r.m11034b(obj);
                Expected expected2 = (Expected) obj;
                if (!(expected2 instanceof Expected.Success)) {
                    if (!(expected2 instanceof Expected.Failure)) {
                        throw new C8537n();
                    }
                    return Expected.INSTANCE.failure(new AMSException(AMSErrorCode.AgeAssurance.ExternalAgeSignalsProviderFailed, "Getting external age signals failed", "", ((Expected.Failure) expected2).getException(), (AMSAnyMap) null));
                }
                ExternalAgeSignalsResult externalAgeSignalsResult = (ExternalAgeSignalsResult) ((Expected.Success) expected2).getValue();
                if (!(externalAgeSignalsResult instanceof GoogleAgeSignalsResult.Shared)) {
                    if (C19981l.m26521c(externalAgeSignalsResult, ExternalAgeSignalsResult.NoAgeSignals.INSTANCE) || C19981l.m26521c(externalAgeSignalsResult, ExternalAgeSignalsResult.PlayServicesUnavailable.INSTANCE) || (externalAgeSignalsResult instanceof GoogleAgeSignalsResult.NotShared)) {
                        return Expected.INSTANCE.success(Unit.f64582a);
                    }
                    throw new C8537n();
                }
                ExternalAgeSignals signals = ((GoogleAgeSignalsResult.Shared) externalAgeSignalsResult).getSignals();
                FinanceRequestHandler financeRequestHandler = this.$handler;
                AMSKit aMSKit = this.$amsKit;
                C7858c c7858c = C4087Y.f13770a;
                FinanceRequestHandlerAdaptor financeRequestHandlerAdaptorWrap = IHandlerAdaptorKt.wrap(financeRequestHandler, aMSKit, (InterfaceC4052G) new C6877d(interfaceC4052G.getCoroutineContext().plus(ExecutorC7857b.f26834b).plus(new C4050F("CheckAgeMismatchTask"))));
                AMSKit aMSKit2 = this.$amsKit;
                MediaAccount mediaAccount = this.$account;
                BagService bagService = this.$bag;
                try {
                    ExternalAgeSignalsOptional nativeExternalSignals = ExternalAgeSignalsNativeKt.toNativeExternalSignals(signals);
                    try {
                        Session sessionOrThrow = aMSKit2.getSessionOrThrow();
                        MediaAccountAdaptor internal = mediaAccount.getInternal();
                        C19981l.m26523e(bagService, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl");
                        UnitTask unitTaskPerformCheckAgeMismatchTask = AppleMediaServicesCore.performCheckAgeMismatchTask(sessionOrThrow, internal, ((BagServiceImpl) bagService).getBag(), financeRequestHandlerAdaptorWrap, nativeExternalSignals);
                        this.L$0 = financeRequestHandlerAdaptorWrap;
                        this.L$1 = nativeExternalSignals;
                        this.label = 2;
                        Object objAwait = unitTaskPerformCheckAgeMismatchTask.await(null, this);
                        if (objAwait != enumC18475a) {
                            obj = objAwait;
                            autoCloseable2 = financeRequestHandlerAdaptorWrap;
                            autoCloseable = nativeExternalSignals;
                            Expected expected3 = (Expected) obj;
                            C3874b0.m5957b(autoCloseable, null);
                            C3874b0.m5957b(autoCloseable2, null);
                            return expected3;
                        }
                        return enumC18475a;
                    } catch (Throwable th6) {
                        th3 = th6;
                        this = financeRequestHandlerAdaptorWrap;
                        autoCloseable = nativeExternalSignals;
                        throw th3;
                    }
                } catch (Throwable th7) {
                    th2 = th7;
                    r10 = financeRequestHandlerAdaptorWrap;
                    try {
                        throw th2;
                    } catch (Throwable th8) {
                        C3874b0.m5957b(r10, th2);
                        throw th8;
                    }
                }
            } catch (Throwable th9) {
                th2 = th9;
                r10 = this;
            }
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Expected<Unit>> continuation) {
            return ((C157582) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    private CheckAgeMismatchTask() {
    }

    public final Object perform(Activity activity, AMSKit aMSKit, BagService bagService, MediaAccount mediaAccount, FinanceRequestHandler financeRequestHandler, Continuation<? super Expected<Unit>> continuation) {
        return C4054H.m6146e(new C157582(aMSKit, activity, financeRequestHandler, mediaAccount, bagService, null), continuation);
    }
}
