package p457W;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p149Gj.C1725p;
import p170I.AbstractC2146s;
import p170I.C2079T0;
import p170I.C2118i1;
import p170I.C2126l0;
import p170I.C2128m;
import p170I.C2131n;
import p170I.C2134o;
import p170I.C2156v0;
import p253M0.AbstractC3574g;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.InterfaceC4289c;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: W.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7329h0 {

    /* JADX INFO: renamed from: a */
    public C4059J0 f24829a;

    /* JADX INFO: renamed from: b */
    public C2131n<Float, C2134o> f24830b;

    /* JADX INFO: renamed from: W.h0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.layout.LazyLayoutScrollDeltaBetweenPasses$updateScrollDeltaForApproach$2$1", m24904f = "LazyLayoutScrollDeltaBetweenPasses.kt", m24905l = {79}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f24831a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7329h0.this.new a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f24831a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C2131n<Float, C2134o> c2131n = C7329h0.this.f24830b;
                Float f10 = new Float(0.0f);
                C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 400.0f, new Float(0.5f), 1);
                this.f24831a = 1;
                if (C2156v0.m3536f(c2131n, f10, c2126l0M3508e, true, null, this, 8) == enumC18475a) {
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

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public C7329h0() {
        C2079T0 c2079t0 = C2118i1.f6833a;
        Object objValueOf = Float.valueOf(0.0f);
        this.f24830b = new C2131n<>(c2079t0, objValueOf, (AbstractC2146s) c2079t0.f6744a.invoke((T) objValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m9784a(float f10, InterfaceC4289c interfaceC4289c, InterfaceC4052G interfaceC4052G) {
        if (f10 <= interfaceC4289c.mo6312A1(C7331i0.f24836a)) {
            return;
        }
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            float fFloatValue = ((Number) this.f24830b.f6868b.getValue()).floatValue();
            C4059J0 c4059j0 = this.f24829a;
            if (c4059j0 != null) {
                c4059j0.mo6132a(null);
            }
            C2131n<Float, C2134o> c2131n = this.f24830b;
            if (c2131n.f6872f) {
                this.f24830b = C1725p.m2945e(c2131n, fFloatValue - f10, 0.0f, 30);
            } else {
                this.f24830b = new C2131n<>(C2118i1.f6833a, Float.valueOf(-f10), null, 60);
            }
            this.f24829a = C4101g.m6221c(interfaceC4052G, null, null, new a(null), 3);
            Unit unit = Unit.f64582a;
        } finally {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
        }
    }
}
