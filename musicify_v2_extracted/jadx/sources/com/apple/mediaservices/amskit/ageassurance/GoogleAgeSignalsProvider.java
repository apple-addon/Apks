package com.apple.mediaservices.amskit.ageassurance;

import Kf.b;
import Kf.d;
import Kf.e;
import Kf.f;
import Kf.g;
import Kf.i;
import Kf.p;
import Kf.q;
import Ve.F;
import android.app.Activity;
import android.content.Context;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.utils.PlayExtensionsKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.C5267k;
import p020ai.r;
import p150gi.c;
import p206je.C5158e;
import p206je.C5159f;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tB\t\b\u0016¢\u0006\u0004\b\b\u0010\nB\u0017\b\u0016\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\b\u0010\rJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;", "Lje/e;", "googleApiAvailability", "Lkotlin/Function1;", "Landroid/content/Context;", "LKf/d;", "ageSignalsManagerFactory", "<init>", "(Lje/e;Loi/l;)V", "()V", "Lkotlin/Function0;", "makeAgeSignalsManager", "(Loi/a;)V", "Landroid/app/Activity;", "activity", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "getAgeSignals", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lje/e;", "Loi/l;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleAgeSignalsProvider implements ExternalAgeSignalsProvider {
    private final l<Context, d> ageSignalsManagerFactory;
    private final C5158e googleApiAvailability;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends C5267k implements l<Context, d> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, e.class, "create", "create(Landroid/content/Context;)Lcom/google/android/play/agesignals/AgeSignalsManager;", 0);
        }

        @Override // p308oi.l
        public final d invoke(Context p8) {
            kotlin.jvm.internal.l.g(p8, "p0");
            return new i(new p(p8));
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider$getAgeSignals$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider", f = "GoogleAgeSignalsProvider.kt", l = {58, 83}, m = "getAgeSignals")
    public static final class C42221 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C42221(Continuation<? super C42221> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleAgeSignalsProvider.this.getAgeSignals(null, this);
        }
    }

    public GoogleAgeSignalsProvider() {
        this(C5158e.f61153d, AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d _init_$lambda$0(p308oi.a aVar, Context it) {
        kotlin.jvm.internal.l.g(it, "it");
        return (d) aVar.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider
    public Object getAgeSignals(Activity activity, Continuation<? super Expected<ExternalAgeSignalsResult>> continuation) {
        C42221 c42221;
        d dVarInvoke;
        b bVar;
        if (continuation instanceof C42221) {
            c42221 = (C42221) continuation;
            int i10 = c42221.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42221.label = i10 - Integer.MIN_VALUE;
            } else {
                c42221 = new C42221(continuation);
            }
        } else {
            c42221 = new C42221(continuation);
        }
        Object objAwait = c42221.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42221.label;
        try {
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        dVarInvoke = (d) c42221.L$0;
                        r.b(objAwait);
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar = (b) c42221.L$0;
                        r.b(objAwait);
                    }
                    g gVar = (g) objAwait;
                    return Expected.INSTANCE.success(new GoogleAgeSignalsResult.Shared(new ExternalAgeSignals(gVar.a(), gVar.c()), new GoogleAgeSignals(bVar, gVar)));
                }
                r.b(objAwait);
                C5158e c5158e = this.googleApiAvailability;
                if ((c5158e != null ? c5158e.b(activity.getApplicationContext(), C5159f.f61154a) : 0) != 0) {
                    return Expected.INSTANCE.success(ExternalAgeSignalsResult.PlayServicesUnavailable.INSTANCE);
                }
                l<Context, d> lVar = this.ageSignalsManagerFactory;
                Context applicationContext = activity.getApplicationContext();
                kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
                dVarInvoke = lVar.invoke(applicationContext);
                F fA = dVarInvoke.a(new q(activity));
                kotlin.jvm.internal.l.f(fA, "requestAgeSignalsAccess(...)");
                c42221.L$0 = dVarInvoke;
                c42221.label = 1;
                objAwait = PlayExtensionsKt.await(fA, c42221);
                if (objAwait == aVar) {
                }
                return aVar;
                b bVar2 = (b) objAwait;
                Integer numA = bVar2.a();
                if ((numA != null ? numA.intValue() : 0) != 1) {
                    return Expected.INSTANCE.success(new GoogleAgeSignalsResult.NotShared(new GoogleAgeSignals(bVar2, null)));
                }
                F fB = dVarInvoke.b(new f(0));
                kotlin.jvm.internal.l.f(fB, "checkAgeSignals(...)");
                c42221.L$0 = bVar2;
                c42221.label = 2;
                objAwait = PlayExtensionsKt.await(fB, c42221);
                if (objAwait != aVar) {
                    bVar = bVar2;
                    g gVar2 = (g) objAwait;
                    return Expected.INSTANCE.success(new GoogleAgeSignalsResult.Shared(new ExternalAgeSignals(gVar2.a(), gVar2.c()), new GoogleAgeSignals(bVar, gVar2)));
                }
                return aVar;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception e11) {
                return Expected.INSTANCE.failure(new AMSException(AMSErrorCode.Generic.Unknown, "Calling Google Play Age Signals failed", (String) null, e11, (AMSAnyMap) null, 20, (C5263g) null));
            }
        } catch (CancellationException e12) {
            throw e12;
        } catch (Exception e13) {
            return Expected.INSTANCE.failure(new AMSException(AMSErrorCode.Generic.Unknown, "Requesting Google Play Age Signals Access failed", (String) null, e13, (AMSAnyMap) null, 20, (C5263g) null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GoogleAgeSignalsProvider(C5158e c5158e, l<? super Context, ? extends d> ageSignalsManagerFactory) {
        kotlin.jvm.internal.l.g(ageSignalsManagerFactory, "ageSignalsManagerFactory");
        this.googleApiAvailability = c5158e;
        this.ageSignalsManagerFactory = ageSignalsManagerFactory;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GoogleAgeSignalsProvider(p308oi.a<? extends d> makeAgeSignalsManager) {
        this(null, new a(0, makeAgeSignalsManager));
        kotlin.jvm.internal.l.g(makeAgeSignalsManager, "makeAgeSignalsManager");
    }
}
