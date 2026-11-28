package com.apple.mediaservices.amskit.ageassurance;

import ai.C8541r;
import android.app.Activity;
import android.content.Context;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.utils.PlayExtensionsKt;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import je.C19515e;
import je.C19516f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p228Kf.AbstractC3296b;
import p228Kf.AbstractC3301g;
import p228Kf.C3299e;
import p228Kf.C3300f;
import p228Kf.C3303i;
import p228Kf.C3310p;
import p228Kf.C3311q;
import p228Kf.InterfaceC3298d;
import p452Ve.C7190F;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tB\t\b\u0016¢\u0006\u0004\b\b\u0010\nB\u0017\b\u0016\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\b\u0010\rJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsProvider;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsProvider;", "Lje/e;", "googleApiAvailability", "Lkotlin/Function1;", "Landroid/content/Context;", "LKf/d;", "ageSignalsManagerFactory", "<init>", "(Lje/e;Loi/l;)V", "()V", "Lkotlin/Function0;", "makeAgeSignalsManager", "(Loi/a;)V", "Landroid/app/Activity;", "activity", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;", "getAgeSignals", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lje/e;", "Loi/l;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GoogleAgeSignalsProvider implements ExternalAgeSignalsProvider {
    private final InterfaceC21233l<Context, InterfaceC3298d> ageSignalsManagerFactory;
    private final C19515e googleApiAvailability;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class C157601 extends C19980k implements InterfaceC21233l<Context, InterfaceC3298d> {
        public static final C157601 INSTANCE = new C157601();

        public C157601() {
            super(1, C3299e.class, "create", "create(Landroid/content/Context;)Lcom/google/android/play/agesignals/AgeSignalsManager;", 0);
        }

        @Override // p803oi.InterfaceC21233l
        public final InterfaceC3298d invoke(Context p8) {
            C19981l.m26525g(p8, "p0");
            return new C3303i(new C3310p(p8));
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider$getAgeSignals$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider", m24904f = "GoogleAgeSignalsProvider.kt", m24905l = {58, 83}, m24906m = "getAgeSignals")
    public static final class C157611 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C157611(Continuation<? super C157611> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleAgeSignalsProvider.this.getAgeSignals(null, this);
        }
    }

    public GoogleAgeSignalsProvider() {
        this(C19515e.f62742d, C157601.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3298d _init_$lambda$0(InterfaceC21222a interfaceC21222a, Context it) {
        C19981l.m26525g(it, "it");
        return (InterfaceC3298d) interfaceC21222a.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignalsProvider
    public Object getAgeSignals(Activity activity, Continuation<? super Expected<ExternalAgeSignalsResult>> continuation) {
        C157611 c157611;
        InterfaceC3298d interfaceC3298dInvoke;
        AbstractC3296b abstractC3296b;
        if (continuation instanceof C157611) {
            c157611 = (C157611) continuation;
            int i10 = c157611.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157611.label = i10 - Integer.MIN_VALUE;
            } else {
                c157611 = new C157611(continuation);
            }
        } else {
            c157611 = new C157611(continuation);
        }
        Object objAwait = c157611.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157611.label;
        try {
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        interfaceC3298dInvoke = (InterfaceC3298d) c157611.L$0;
                        C8541r.m11034b(objAwait);
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        abstractC3296b = (AbstractC3296b) c157611.L$0;
                        C8541r.m11034b(objAwait);
                    }
                    AbstractC3301g abstractC3301g = (AbstractC3301g) objAwait;
                    return Expected.INSTANCE.success(new GoogleAgeSignalsResult.Shared(new ExternalAgeSignals(abstractC3301g.mo5189a(), abstractC3301g.mo5191c()), new GoogleAgeSignals(abstractC3296b, abstractC3301g)));
                }
                C8541r.m11034b(objAwait);
                C19515e c19515e = this.googleApiAvailability;
                if ((c19515e != null ? c19515e.m25890b(activity.getApplicationContext(), C19516f.f62743a) : 0) != 0) {
                    return Expected.INSTANCE.success(ExternalAgeSignalsResult.PlayServicesUnavailable.INSTANCE);
                }
                InterfaceC21233l<Context, InterfaceC3298d> interfaceC21233l = this.ageSignalsManagerFactory;
                Context applicationContext = activity.getApplicationContext();
                C19981l.m26524f(applicationContext, "getApplicationContext(...)");
                interfaceC3298dInvoke = interfaceC21233l.invoke(applicationContext);
                C7190F c7190fMo5176a = interfaceC3298dInvoke.mo5176a(new C3311q(activity));
                C19981l.m26524f(c7190fMo5176a, "requestAgeSignalsAccess(...)");
                c157611.L$0 = interfaceC3298dInvoke;
                c157611.label = 1;
                objAwait = PlayExtensionsKt.await(c7190fMo5176a, c157611);
                if (objAwait == enumC18475a) {
                }
                return enumC18475a;
                AbstractC3296b abstractC3296b2 = (AbstractC3296b) objAwait;
                Integer numMo5175a = abstractC3296b2.mo5175a();
                if ((numMo5175a != null ? numMo5175a.intValue() : 0) != 1) {
                    return Expected.INSTANCE.success(new GoogleAgeSignalsResult.NotShared(new GoogleAgeSignals(abstractC3296b2, null)));
                }
                C7190F c7190fMo5177b = interfaceC3298dInvoke.mo5177b(new C3300f(0));
                C19981l.m26524f(c7190fMo5177b, "checkAgeSignals(...)");
                c157611.L$0 = abstractC3296b2;
                c157611.label = 2;
                objAwait = PlayExtensionsKt.await(c7190fMo5177b, c157611);
                if (objAwait != enumC18475a) {
                    abstractC3296b = abstractC3296b2;
                    AbstractC3301g abstractC3301g2 = (AbstractC3301g) objAwait;
                    return Expected.INSTANCE.success(new GoogleAgeSignalsResult.Shared(new ExternalAgeSignals(abstractC3301g2.mo5189a(), abstractC3301g2.mo5191c()), new GoogleAgeSignals(abstractC3296b, abstractC3301g2)));
                }
                return enumC18475a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception e11) {
                return Expected.INSTANCE.failure(new AMSException(AMSErrorCode.Generic.Unknown, "Calling Google Play Age Signals failed", (String) null, e11, (AMSAnyMap) null, 20, (C19976g) null));
            }
        } catch (CancellationException e12) {
            throw e12;
        } catch (Exception e13) {
            return Expected.INSTANCE.failure(new AMSException(AMSErrorCode.Generic.Unknown, "Requesting Google Play Age Signals Access failed", (String) null, e13, (AMSAnyMap) null, 20, (C19976g) null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GoogleAgeSignalsProvider(C19515e c19515e, InterfaceC21233l<? super Context, ? extends InterfaceC3298d> ageSignalsManagerFactory) {
        C19981l.m26525g(ageSignalsManagerFactory, "ageSignalsManagerFactory");
        this.googleApiAvailability = c19515e;
        this.ageSignalsManagerFactory = ageSignalsManagerFactory;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GoogleAgeSignalsProvider(InterfaceC21222a<? extends InterfaceC3298d> makeAgeSignalsManager) {
        this(null, new C15762a(0, makeAgeSignalsManager));
        C19981l.m26525g(makeAgeSignalsManager, "makeAgeSignalsManager");
    }
}
