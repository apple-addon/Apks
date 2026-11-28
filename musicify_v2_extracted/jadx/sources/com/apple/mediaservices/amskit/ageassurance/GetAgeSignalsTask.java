package com.apple.mediaservices.amskit.ageassurance;

import Fj.n;
import N5.b0;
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
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GetAgeSignalsTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;", "activity", "Landroid/app/Activity;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "account", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "bag", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GetAgeSignalsTask {
    public static final GetAgeSignalsTask INSTANCE = new GetAgeSignalsTask();

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask", f = "GetAgeSignalsTask.kt", l = {35, 60}, m = "perform")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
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
        l.f(ageSignals, "get(...)");
        return companion.fromNative(ageSignals, googleAgeSignals);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object perform(Activity activity, AMSKit aMSKit, MediaAccount mediaAccount, BagService bagService, Continuation<? super Expected<AgeSignals>> continuation) {
        AnonymousClass1 anonymousClass1;
        Pair pair;
        AutoCloseable autoCloseable;
        Throwable th2;
        GoogleAgeSignals googleAgeSignals;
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
        Object ageSignals = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(ageSignals);
            ExternalAgeSignalsProvider externalAgeSignalsProvider = aMSKit.get_externalAgeSignalsProvider();
            anonymousClass1.L$0 = aMSKit;
            anonymousClass1.L$1 = mediaAccount;
            anonymousClass1.L$2 = bagService;
            anonymousClass1.label = 1;
            ageSignals = externalAgeSignalsProvider.getAgeSignals(activity, anonymousClass1);
            if (ageSignals != aVar) {
            }
            return aVar;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            autoCloseable = (AutoCloseable) anonymousClass1.L$1;
            googleAgeSignals = (GoogleAgeSignals) anonymousClass1.L$0;
            try {
                r.b(ageSignals);
                Expected map = ExpectedKt.map((Expected) ageSignals, new n(googleAgeSignals, 8));
                b0.b(autoCloseable, null);
                return map;
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    throw th2;
                } catch (Throwable th4) {
                    b0.b(autoCloseable, th2);
                    throw th4;
                }
            }
        }
        bagService = (BagService) anonymousClass1.L$2;
        mediaAccount = (MediaAccount) anonymousClass1.L$1;
        aMSKit = (AMSKit) anonymousClass1.L$0;
        r.b(ageSignals);
        Expected expected = (Expected) ageSignals;
        if (!(expected instanceof Expected.Success)) {
            if (!(expected instanceof Expected.Failure)) {
                throw new p020ai.n();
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
            if (!l.c(externalAgeSignalsResult, ExternalAgeSignalsResult.NoAgeSignals.INSTANCE) && !l.c(externalAgeSignalsResult, ExternalAgeSignalsResult.PlayServicesUnavailable.INSTANCE)) {
                throw new p020ai.n();
            }
            pair = new Pair(null, null);
        }
        ExternalAgeSignals externalAgeSignals = (ExternalAgeSignals) pair.component1();
        GoogleAgeSignals googleAgeSignals2 = (GoogleAgeSignals) pair.component2();
        ExternalAgeSignalsOptional nativeExternalSignals = ExternalAgeSignalsNativeKt.toNativeExternalSignals(externalAgeSignals);
        try {
            Session sessionOrThrow = aMSKit.getSessionOrThrow();
            MediaAccountAdaptor internal = mediaAccount.getInternal();
            l.e(bagService, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl");
            AgeSignalsOptionalTask ageSignalsOptionalTaskPerformGetAgeSignalsTask = AppleMediaServicesCore.performGetAgeSignalsTask(sessionOrThrow, internal, ((BagServiceImpl) bagService).getBag(), nativeExternalSignals);
            anonymousClass1.L$0 = googleAgeSignals2;
            anonymousClass1.L$1 = nativeExternalSignals;
            anonymousClass1.L$2 = null;
            anonymousClass1.label = 2;
            Object objAwait = ageSignalsOptionalTaskPerformGetAgeSignalsTask.await(null, anonymousClass1);
            if (objAwait != aVar) {
                autoCloseable = nativeExternalSignals;
                ageSignals = objAwait;
                googleAgeSignals = googleAgeSignals2;
                Expected map2 = ExpectedKt.map((Expected) ageSignals, new n(googleAgeSignals, 8));
                b0.b(autoCloseable, null);
                return map2;
            }
            return aVar;
        } catch (Throwable th5) {
            autoCloseable = nativeExternalSignals;
            th2 = th5;
            throw th2;
        }
    }
}
