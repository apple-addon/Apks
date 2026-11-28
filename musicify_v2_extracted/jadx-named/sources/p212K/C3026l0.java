package p212K;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0697j0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4090a0;
import p292Nj.InterfaceC4124r0;
import p335Q.C4702d;
import p335Q.C4703e;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p363R6.C5033b;
import p398T0.C6228J;
import p398T0.EnumC6226H;
import p398T0.InterfaceC6225G;
import p398T0.InterfaceC6227I;
import p436Uj.C6877d;
import p757m1.InterfaceC20552w0;
import p786o1.AbstractC20995d0;
import p786o1.AbstractC21012m;
import p786o1.C21008k;
import p786o1.C21011l0;
import p786o1.InterfaceC20961G0;
import p786o1.InterfaceC20971L0;
import p786o1.InterfaceC21002h;
import p786o1.InterfaceC21009k0;
import p786o1.InterfaceC21026t;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.InterfaceC24253L;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: K.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3026l0 extends AbstractC21012m implements InterfaceC20961G0, InterfaceC21026t, InterfaceC21002h, InterfaceC21009k0, InterfaceC20971L0 {

    /* JADX INFO: renamed from: Y */
    public static final a f9841Y = new a();

    /* JADX INFO: renamed from: Q */
    public InterfaceC4709k f9842Q;

    /* JADX INFO: renamed from: T */
    public final InterfaceC21233l<Boolean, Unit> f9843T;

    /* JADX INFO: renamed from: U */
    public C4702d f9844U;

    /* JADX INFO: renamed from: V */
    public InterfaceC20552w0.a f9845V;

    /* JADX INFO: renamed from: W */
    public AbstractC20995d0 f9846W;

    /* JADX INFO: renamed from: X */
    public final InterfaceC6227I f9847X;

    /* JADX INFO: renamed from: K.l0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: K.l0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b extends C19980k implements InterfaceC21222a<Boolean> {
        @Override // p803oi.InterfaceC21222a
        public final Boolean invoke() {
            return Boolean.valueOf(((C3026l0) this.receiver).f9847X.mo8508v(7));
        }
    }

    /* JADX INFO: renamed from: K.l0$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.FocusableNode$emitWithFallback$1", m24904f = "Focusable.kt", m24905l = {322}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f9848a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4709k f9849b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC4708j f9850c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC4090a0 f9851d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC4709k interfaceC4709k, InterfaceC4708j interfaceC4708j, InterfaceC4090a0 interfaceC4090a0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9849b = interfaceC4709k;
            this.f9850c = interfaceC4708j;
            this.f9851d = interfaceC4090a0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f9849b, this.f9850c, this.f9851d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f9848a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f9848a = 1;
                if (this.f9849b.mo6986b(this.f9850c, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            InterfaceC4090a0 interfaceC4090a0 = this.f9851d;
            if (interfaceC4090a0 != null) {
                interfaceC4090a0.dispose();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: K.l0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class d extends C19980k implements InterfaceC21237p<InterfaceC6225G, InterfaceC6225G, Unit> {
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC6225G interfaceC6225G, InterfaceC6225G interfaceC6225G2) {
            boolean zMo8505a;
            InterfaceC6225G interfaceC6225G3 = interfaceC6225G;
            InterfaceC6225G interfaceC6225G4 = interfaceC6225G2;
            C3026l0 c3026l0 = (C3026l0) this.receiver;
            if (c3026l0.f14548H && (zMo8505a = interfaceC6225G4.mo8505a()) != interfaceC6225G3.mo8505a()) {
                InterfaceC21233l<Boolean, Unit> interfaceC21233l = c3026l0.f9843T;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke(Boolean.valueOf(zMo8505a));
                }
                if (zMo8505a) {
                    C4101g.m6221c(c3026l0.m6437f2(), null, null, new C3029m0(c3026l0, null), 3);
                    C19964F c19964f = new C19964F();
                    C21011l0.m27773a(c3026l0, new C3023k0(c19964f, 0, c3026l0));
                    InterfaceC20552w0 interfaceC20552w0 = (InterfaceC20552w0) c19964f.f64587a;
                    c3026l0.f9845V = interfaceC20552w0 != null ? interfaceC20552w0.mo9778a() : null;
                    AbstractC20995d0 abstractC20995d0 = c3026l0.f9846W;
                    if (abstractC20995d0 != null && abstractC20995d0.mo27548n1().f14548H && c3026l0.m4860v2() != null) {
                        throw null;
                    }
                } else {
                    InterfaceC20552w0.a aVar = c3026l0.f9845V;
                    if (aVar != null) {
                        aVar.release();
                    }
                    c3026l0.f9845V = null;
                    if (c3026l0.m4860v2() != null) {
                        throw null;
                    }
                }
                C21008k.m27770g(c3026l0).m27572Q();
                InterfaceC4709k interfaceC4709k = c3026l0.f9842Q;
                if (interfaceC4709k != null) {
                    if (zMo8505a) {
                        C4702d c4702d = c3026l0.f9844U;
                        if (c4702d != null) {
                            c3026l0.m4859u2(interfaceC4709k, new C4703e(c4702d));
                            c3026l0.f9844U = null;
                        }
                        C4702d c4702d2 = new C4702d();
                        c3026l0.m4859u2(interfaceC4709k, c4702d2);
                        c3026l0.f9844U = c4702d2;
                    } else {
                        C4702d c4702d3 = c3026l0.f9844U;
                        if (c4702d3 != null) {
                            c3026l0.m4859u2(interfaceC4709k, new C4703e(c4702d3));
                            c3026l0.f9844U = null;
                        }
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    public C3026l0() {
        throw null;
    }

    public C3026l0(InterfaceC4709k interfaceC4709k, int i10, InterfaceC21233l interfaceC21233l) {
        this.f9842Q = interfaceC4709k;
        this.f9843T = interfaceC21233l;
        C6228J c6228j = new C6228J(i10, new d(2, this, C3026l0.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0), 10);
        m27774r2(c6228j);
        this.f9847X = c6228j;
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        boolean zMo8505a = ((EnumC6226H) this.f9847X.mo8507H()).mo8505a();
        InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
        C24252K<Boolean> c24252k = C24245D.f81899k;
        InterfaceC23823l<Object> interfaceC23823l = C24249H.f81936a[4];
        interfaceC24253L.mo11527d(c24252k, Boolean.valueOf(zMo8505a));
        interfaceC24253L.mo11527d(C24275p.f82000w, new C24260a(null, new b(0, this, C3026l0.class, "requestFocus", "requestFocus()Z", 0)));
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: l2 */
    public final void mo3015l2() {
        InterfaceC20552w0.a aVar = this.f9845V;
        if (aVar != null) {
            aVar.release();
        }
        this.f9845V = null;
    }

    @Override // p786o1.InterfaceC21026t
    /* JADX INFO: renamed from: m */
    public final void mo4792m(AbstractC20995d0 abstractC20995d0) {
        this.f9846W = abstractC20995d0;
        if (((EnumC6226H) this.f9847X.mo8507H()).mo8505a()) {
            if (!abstractC20995d0.mo27548n1().f14548H) {
                if (m4860v2() != null) {
                    throw null;
                }
                return;
            }
            AbstractC20995d0 abstractC20995d1 = this.f9846W;
            if (abstractC20995d1 != null && abstractC20995d1.mo27548n1().f14548H && m4860v2() != null) {
                throw null;
            }
        }
    }

    @Override // p786o1.InterfaceC21009k0
    /* JADX INFO: renamed from: u0 */
    public final void mo4796u0() {
        C19964F c19964f = new C19964F();
        C21011l0.m27773a(this, new C3023k0(c19964f, 0, this));
        InterfaceC20552w0 interfaceC20552w0 = (InterfaceC20552w0) c19964f.f64587a;
        if (((EnumC6226H) this.f9847X.mo8507H()).mo8505a()) {
            InterfaceC20552w0.a aVar = this.f9845V;
            if (aVar != null) {
                aVar.release();
            }
            this.f9845V = interfaceC20552w0 != null ? interfaceC20552w0.mo9778a() : null;
        }
    }

    /* JADX INFO: renamed from: u2 */
    public final void m4859u2(InterfaceC4709k interfaceC4709k, InterfaceC4708j interfaceC4708j) {
        if (!this.f14548H) {
            interfaceC4709k.mo6985a(interfaceC4708j);
            return;
        }
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) ((C6877d) m6437f2()).f23215a.get(InterfaceC4124r0.a.f13827a);
        C4101g.m6221c(m6437f2(), null, null, new c(interfaceC4709k, interfaceC4708j, interfaceC4124r0 != null ? interfaceC4124r0.mo6129G(new C3020j0(interfaceC4709k, 0, interfaceC4708j)) : null, null), 3);
    }

    /* JADX INFO: renamed from: v2 */
    public final C3032n0 m4860v2() {
        if (!this.f14548H) {
            return null;
        }
        InterfaceC20971L0 interfaceC20971L0M7332h = C5033b.m7332h(this, C3032n0.f9859L);
        if (interfaceC20971L0M7332h instanceof C3032n0) {
            return (C3032n0) interfaceC20971L0M7332h;
        }
        return null;
    }

    /* JADX INFO: renamed from: w2 */
    public final void m4861w2(InterfaceC4709k interfaceC4709k) {
        C4702d c4702d;
        if (C19981l.m26521c(this.f9842Q, interfaceC4709k)) {
            return;
        }
        InterfaceC4709k interfaceC4709k2 = this.f9842Q;
        if (interfaceC4709k2 != null && (c4702d = this.f9844U) != null) {
            interfaceC4709k2.mo6985a(new C4703e(c4702d));
        }
        this.f9844U = null;
        this.f9842Q = interfaceC4709k;
    }

    @Override // p786o1.InterfaceC20971L0
    /* JADX INFO: renamed from: x */
    public final Object mo4831x() {
        return f9841Y;
    }

    public /* synthetic */ C3026l0(InterfaceC4709k interfaceC4709k, C0697j0 c0697j0, int i10) {
        this(interfaceC4709k, 1, (i10 & 4) != 0 ? null : c0697j0);
    }
}
