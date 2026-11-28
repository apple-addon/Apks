package com.apple.mediaservices.amskit.purchase;

import ai.C8531h;
import ai.C8541r;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.PurchaseTaskResultTask;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¨\u0006\u0002"}, m26487d2 = {"T", "LNj/G;", "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2", "<anonymous>"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.purchase.PurchaseTask$perform$$inlined$launchWithCancellationListener$1", m24904f = "PurchaseTask.kt", m24905l = {37}, m24906m = "invokeSuspend")
public final class PurchaseTask$perform$$inlined$launchWithCancellationListener$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Expected<PurchaseTaskResult>>, Object> {
    final /* synthetic */ AMSKit $amsKit$inlined;
    final /* synthetic */ PurchaseTask.Options $options$inlined;
    final /* synthetic */ PurchaseTask.Options $options$inlined$1;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.purchase.PurchaseTask$perform$$inlined$launchWithCancellationListener$1$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V", "com/apple/mediaservices/amskit/utils/AsyncUtilsKt$launchWithCancellationListener$2$1"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.purchase.PurchaseTask$perform$$inlined$launchWithCancellationListener$1$1", m24904f = "PurchaseTask.kt", m24905l = {27}, m24906m = "invokeSuspend")
    public static final class C158961 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ PurchaseTask.Options $options$inlined;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158961(Continuation continuation, PurchaseTask.Options options) {
            super(2, continuation);
            this.$options$inlined = options;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C158961(continuation, this.$options$inlined);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.label = 1;
                    if (C4075S.m6177a(this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                throw new C8531h();
            } catch (CancellationException e10) {
                C4054H.m6144c(this.$options$inlined.getHandlerCoroutineScope(), "cleaning up PurchaseTask", e10);
                return Unit.f64582a;
            }
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C158961) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseTask$perform$$inlined$launchWithCancellationListener$1(Continuation continuation, AMSKit aMSKit, PurchaseTask.Options options, PurchaseTask.Options options2) {
        super(2, continuation);
        this.$amsKit$inlined = aMSKit;
        this.$options$inlined = options;
        this.$options$inlined$1 = options2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PurchaseTask$perform$$inlined$launchWithCancellationListener$1 purchaseTask$perform$$inlined$launchWithCancellationListener$1 = new PurchaseTask$perform$$inlined$launchWithCancellationListener$1(continuation, this.$amsKit$inlined, this.$options$inlined, this.$options$inlined$1);
        purchaseTask$perform$$inlined$launchWithCancellationListener$1.L$0 = obj;
        return purchaseTask$perform$$inlined$launchWithCancellationListener$1;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        InterfaceC4124r0 interfaceC4124r0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4059J0 c4059j0 = null;
            try {
                C4059J0 c4059j0M6221c = C4101g.m6221c((InterfaceC4052G) this.L$0, null, EnumC4056I.UNDISPATCHED, new C158961(null, this.$options$inlined$1), 1);
                try {
                    PurchaseTaskResultTask purchaseTaskResultTaskPerformPurchaseTask = AppleMediaServicesCore.performPurchaseTask(this.$amsKit$inlined.getSessionOrThrow(), this.$options$inlined.getInternal());
                    this.L$0 = c4059j0M6221c;
                    this.label = 1;
                    Object objAwait = purchaseTaskResultTaskPerformPurchaseTask.await(null, this);
                    if (objAwait == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objAwait;
                    interfaceC4124r0 = c4059j0M6221c;
                } catch (Throwable th3) {
                    th = th3;
                    c4059j0 = c4059j0M6221c;
                    th2 = th;
                    interfaceC4124r0 = c4059j0;
                    if (interfaceC4124r0 != null) {
                        interfaceC4124r0.mo6132a(new CancellationException(C1938a.m3233c(Expected.class, "cleaning up task for ")));
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4124r0 = (InterfaceC4124r0) this.L$0;
            try {
                C8541r.m11034b(obj);
            } catch (Throwable th5) {
                th2 = th5;
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.mo6132a(new CancellationException(C1938a.m3233c(Expected.class, "cleaning up task for ")));
                }
                throw th2;
            }
        }
        Expected map = ExpectedKt.map((Expected) obj, new InterfaceC21233l<com.apple.mediaservices.amskit.bindings.PurchaseTaskResult, PurchaseTaskResult>() { // from class: com.apple.mediaservices.amskit.purchase.PurchaseTask$perform$3$1
            @Override // p803oi.InterfaceC21233l
            public final PurchaseTaskResult invoke(com.apple.mediaservices.amskit.bindings.PurchaseTaskResult purchaseTaskResult) {
                C19981l.m26522d(purchaseTaskResult);
                return new PurchaseTaskResult(purchaseTaskResult);
            }
        });
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(new CancellationException(C1938a.m3233c(Expected.class, "cleaning up task for ")));
        }
        return map;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Expected<PurchaseTaskResult>> continuation) {
        return ((PurchaseTask$perform$$inlined$launchWithCancellationListener$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }
}
