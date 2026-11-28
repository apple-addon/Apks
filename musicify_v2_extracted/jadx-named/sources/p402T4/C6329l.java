package p402T4;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.C4128t0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.CancelableChannelFlowKt$cancelableChannelFlow$1", m24904f = "CancelableChannelFlow.kt", m24905l = {33}, m24906m = "invokeSuspend")
public final class C6329l extends AbstractC18781i implements InterfaceC21237p<InterfaceC6338p0<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21270a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21271b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4128t0 f21272c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f21273d;

    /* JADX INFO: renamed from: T4.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC6338p0<Object> f21274a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC6338p0<Object> interfaceC6338p0) {
            super(1);
            this.f21274a = interfaceC6338p0;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            this.f21274a.mo6941H(null);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6329l(C4128t0 c4128t0, InterfaceC21237p interfaceC21237p, Continuation continuation) {
        super(2, continuation);
        this.f21272c = c4128t0;
        this.f21273d = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6329l c6329l = new C6329l(this.f21272c, this.f21273d, continuation);
        c6329l.f21271b = obj;
        return c6329l;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC6338p0<Object> interfaceC6338p0, Continuation<? super Unit> continuation) {
        return ((C6329l) create(interfaceC6338p0, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21270a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC6338p0 interfaceC6338p0 = (InterfaceC6338p0) this.f21271b;
            this.f21272c.mo6129G(new a(interfaceC6338p0));
            this.f21270a = 1;
            if (this.f21273d.invoke(interfaceC6338p0, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
