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
import com.apple.mediaservices.amskit.bindings.AgeSignalsOptional;
import com.apple.mediaservices.amskit.bindings.AgeSignalsOptionalTask;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1465n;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;", "activity", "Landroid/app/Activity;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "bag", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GetAgeSignalsTask {
    public static final GetAgeSignalsTask INSTANCE = new GetAgeSignalsTask();

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask$perform$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask", m24904f = "GetAgeSignalsTask.kt", m24905l = {35, 60}, m24906m = "perform")
    public static final class C157591 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C157591(Continuation<? super C157591> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GetAgeSignalsTask.this.perform(null, null, null, null, this);
        }
    }

    private GetAgeSignalsTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgeSignals perform$lambda$2$lambda$1(GoogleAgeSignals googleAgeSignals, AgeSignalsOptional ageSignalsOptional) {
        if (!ageSignalsOptional.has_value()) {
            return null;
        }
        AgeSignals.Companion companion = AgeSignals.INSTANCE;
        com.apple.mediaservices.amskit.bindings.AgeSignals ageSignals = ageSignalsOptional.get();
        C19981l.m26524f(ageSignals, "get(...)");
        return companion.fromNative(ageSignals, googleAgeSignals);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object perform(Activity activity, AMSKit aMSKit, MediaAccount mediaAccount, BagService bagService, Continuation<? super Expected<AgeSignals>> continuation) {
        C157591 c157591;
        Pair pair;
        AutoCloseable autoCloseable;
        Throwable th2;
        GoogleAgeSignals googleAgeSignals;
        if (continuation instanceof C157591) {
            c157591 = (C157591) continuation;
            int i10 = c157591.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157591.label = i10 - Integer.MIN_VALUE;
            } else {
                c157591 = new C157591(continuation);
            }
        } else {
            c157591 = new C157591(continuation);
        }
        Object ageSignals = c157591.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157591.label;
        if (i11 == 0) {
            C8541r.m11034b(ageSignals);
            ExternalAgeSignalsProvider externalAgeSignalsProvider = aMSKit.get_externalAgeSignalsProvider();
            c157591.L$0 = aMSKit;
            c157591.L$1 = mediaAccount;
            c157591.L$2 = bagService;
            c157591.label = 1;
            ageSignals = externalAgeSignalsProvider.getAgeSignals(activity, c157591);
            if (ageSignals != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            autoCloseable = (AutoCloseable) c157591.L$1;
            googleAgeSignals = (GoogleAgeSignals) c157591.L$0;
            try {
                C8541r.m11034b(ageSignals);
                Expected map = ExpectedKt.map((Expected) ageSignals, new C1465n(googleAgeSignals, 8));
                C3874b0.m5957b(autoCloseable, null);
                return map;
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    throw th2;
                } catch (Throwable th4) {
                    C3874b0.m5957b(autoCloseable, th2);
                    throw th4;
                }
            }
        }
        bagService = (BagService) c157591.L$2;
        mediaAccount = (MediaAccount) c157591.L$1;
        aMSKit = (AMSKit) c157591.L$0;
        C8541r.m11034b(ageSignals);
        Expected expected = (Expected) ageSignals;
        if (!(expected instanceof Expected.Success)) {
            if (!(expected instanceof Expected.Failure)) {
                throw new C8537n();
            }
            return Expected.INSTANCE.failure(new AMSException(AMSErrorCode.AgeAssurance.ExternalAgeSignalsProviderFailed, "Getting external age signals failed", "", ((Expected.Failure) expected).getException(), (AMSAnyMap) null));
        }
        ExternalAgeSignalsResult externalAgeSignalsResult = (ExternalAgeSignalsResult) ((Expected.Success) expected).getValue();
        if (externalAgeSignalsResult instanceof GoogleAgeSignalsResult.Shared) {
            GoogleAgeSignalsResult.Shared shared = (GoogleAgeSignalsResult.Shared) externalAgeSignalsResult;
            pair = new Pair(shared.getSignals(), shared.getGoogleSignals());
        } else if (externalAgeSignalsResult instanceof GoogleAgeSignalsResult.NotShared) {
            pair = new Pair(null, ((GoogleAgeSignalsResult.NotShared) externalAgeSignalsResult).getGoogleSignals());
        } else {
            if (!C19981l.m26521c(externalAgeSignalsResult, ExternalAgeSignalsResult.NoAgeSignals.INSTANCE) && !C19981l.m26521c(externalAgeSignalsResult, ExternalAgeSignalsResult.PlayServicesUnavailable.INSTANCE)) {
                throw new C8537n();
            }
            pair = new Pair(null, null);
        }
        ExternalAgeSignals externalAgeSignals = (ExternalAgeSignals) pair.component1();
        GoogleAgeSignals googleAgeSignals2 = (GoogleAgeSignals) pair.component2();
        ExternalAgeSignalsOptional nativeExternalSignals = ExternalAgeSignalsNativeKt.toNativeExternalSignals(externalAgeSignals);
        try {
            Session sessionOrThrow = aMSKit.getSessionOrThrow();
            MediaAccountAdaptor internal = mediaAccount.getInternal();
            C19981l.m26523e(bagService, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl");
            AgeSignalsOptionalTask ageSignalsOptionalTaskPerformGetAgeSignalsTask = AppleMediaServicesCore.performGetAgeSignalsTask(sessionOrThrow, internal, ((BagServiceImpl) bagService).getBag(), nativeExternalSignals);
            c157591.L$0 = googleAgeSignals2;
            c157591.L$1 = nativeExternalSignals;
            c157591.L$2 = null;
            c157591.label = 2;
            Object objAwait = ageSignalsOptionalTaskPerformGetAgeSignalsTask.await(null, c157591);
            if (objAwait != enumC18475a) {
                autoCloseable = nativeExternalSignals;
                ageSignals = objAwait;
                googleAgeSignals = googleAgeSignals2;
                Expected map2 = ExpectedKt.map((Expected) ageSignals, new C1465n(googleAgeSignals, 8));
                C3874b0.m5957b(autoCloseable, null);
                return map2;
            }
            return enumC18475a;
        } catch (Throwable th5) {
            autoCloseable = nativeExternalSignals;
            th2 = th5;
            throw th2;
        }
    }
}
