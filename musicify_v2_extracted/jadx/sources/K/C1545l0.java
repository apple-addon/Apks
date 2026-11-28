package K;

import Nj.C1699g;
import Nj.InterfaceC1688a0;
import Nj.InterfaceC1721r0;
import Uj.C2505d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p252m1.InterfaceC5477w0;
import p291o1.AbstractC5558d0;
import p291o1.AbstractC5575m;
import p291o1.C5571k;
import p291o1.C5574l0;
import p291o1.InterfaceC5565h;
import p291o1.InterfaceC5572k0;
import p291o1.InterfaceC5584t;
import p447w1.C6546a;
import p447w1.C6561p;

/* JADX INFO: renamed from: K.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1545l0 extends AbstractC5575m implements p291o1.G0, InterfaceC5584t, InterfaceC5565h, InterfaceC5572k0, p291o1.L0 {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final a f9729Y = new a();

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Q.k f9730Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p308oi.l<Boolean, Unit> f9731T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Q.d f9732U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public InterfaceC5477w0.a f9733V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public AbstractC5558d0 f9734W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final T0.I f9735X;

    /* JADX INFO: renamed from: K.l0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: K.l0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b extends C5267k implements p308oi.a<Boolean> {
        @Override // p308oi.a
        public final Boolean invoke() {
            return Boolean.valueOf(((C1545l0) this.receiver).f9735X.v(7));
        }
    }

    /* JADX INFO: renamed from: K.l0$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.FocusableNode$emitWithFallback$1", f = "Focusable.kt", l = {322}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f9737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Q.j f9738c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1688a0 f9739d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Q.k kVar, Q.j jVar, InterfaceC1688a0 interfaceC1688a0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9737b = kVar;
            this.f9738c = jVar;
            this.f9739d = interfaceC1688a0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f9737b, this.f9738c, this.f9739d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f9736a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f9736a = 1;
                if (this.f9737b.b(this.f9738c, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            InterfaceC1688a0 interfaceC1688a0 = this.f9739d;
            if (interfaceC1688a0 != null) {
                interfaceC1688a0.dispose();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: K.l0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class d extends C5267k implements p308oi.p<T0.G, T0.G, Unit> {
        @Override // p308oi.p
        public final Unit invoke(T0.G g10, T0.G g11) {
            boolean zA;
            T0.G g12 = g10;
            T0.G g13 = g11;
            C1545l0 c1545l0 = (C1545l0) this.receiver;
            if (c1545l0.f14366H && (zA = g13.a()) != g12.a()) {
                p308oi.l<Boolean, Unit> lVar = c1545l0.f9731T;
                if (lVar != null) {
                    lVar.invoke(Boolean.valueOf(zA));
                }
                if (zA) {
                    C1699g.c(c1545l0.f2(), null, null, new C1547m0(c1545l0, null), 3);
                    kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
                    C5574l0.a(c1545l0, new C1543k0(f10, 0, c1545l0));
                    InterfaceC5477w0 interfaceC5477w0 = (InterfaceC5477w0) f10.f62969a;
                    c1545l0.f9733V = interfaceC5477w0 != null ? interfaceC5477w0.a() : null;
                    AbstractC5558d0 abstractC5558d0 = c1545l0.f9734W;
                    if (abstractC5558d0 != null && abstractC5558d0.n1().f14366H && c1545l0.v2() != null) {
                        throw null;
                    }
                } else {
                    InterfaceC5477w0.a aVar = c1545l0.f9733V;
                    if (aVar != null) {
                        aVar.release();
                    }
                    c1545l0.f9733V = null;
                    if (c1545l0.v2() != null) {
                        throw null;
                    }
                }
                C5571k.g(c1545l0).Q();
                Q.k kVar = c1545l0.f9730Q;
                if (kVar != null) {
                    if (zA) {
                        Q.d dVar = c1545l0.f9732U;
                        if (dVar != null) {
                            c1545l0.u2(kVar, new Q.e(dVar));
                            c1545l0.f9732U = null;
                        }
                        Q.d dVar2 = new Q.d();
                        c1545l0.u2(kVar, dVar2);
                        c1545l0.f9732U = dVar2;
                    } else {
                        Q.d dVar3 = c1545l0.f9732U;
                        if (dVar3 != null) {
                            c1545l0.u2(kVar, new Q.e(dVar3));
                            c1545l0.f9732U = null;
                        }
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    public C1545l0() {
        throw null;
    }

    public C1545l0(Q.k kVar, int i10, p308oi.l lVar) {
        this.f9730Q = kVar;
        this.f9731T = lVar;
        T0.J j10 = new T0.J(i10, new d(2, this, C1545l0.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0), 10);
        r2(j10);
        this.f9735X = j10;
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L l) {
        boolean zA = ((T0.H) this.f9735X.H()).a();
        p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
        p447w1.K<Boolean> k10 = p447w1.D.f80076k;
        p445vi.l<Object> lVar = p447w1.H.f80111a[4];
        l.d(k10, Boolean.valueOf(zA));
        l.d(C6561p.w, new C6546a(null, new b(0, this, C1545l0.class, "requestFocus", "requestFocus()Z", 0)));
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // O0.i.c
    public final void l2() {
        InterfaceC5477w0.a aVar = this.f9733V;
        if (aVar != null) {
            aVar.release();
        }
        this.f9733V = null;
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(AbstractC5558d0 abstractC5558d0) {
        this.f9734W = abstractC5558d0;
        if (((T0.H) this.f9735X.H()).a()) {
            if (!abstractC5558d0.n1().f14366H) {
                if (v2() != null) {
                    throw null;
                }
                return;
            }
            AbstractC5558d0 abstractC5558d1 = this.f9734W;
            if (abstractC5558d1 != null && abstractC5558d1.n1().f14366H && v2() != null) {
                throw null;
            }
        }
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
        kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        C5574l0.a(this, new C1543k0(f10, 0, this));
        InterfaceC5477w0 interfaceC5477w0 = (InterfaceC5477w0) f10.f62969a;
        if (((T0.H) this.f9735X.H()).a()) {
            InterfaceC5477w0.a aVar = this.f9733V;
            if (aVar != null) {
                aVar.release();
            }
            this.f9733V = interfaceC5477w0 != null ? interfaceC5477w0.a() : null;
        }
    }

    public final void u2(Q.k kVar, Q.j jVar) {
        if (!this.f14366H) {
            kVar.a(jVar);
            return;
        }
        InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) ((C2505d) f2()).f22923a.get(InterfaceC1721r0.a.f13653a);
        C1699g.c(f2(), null, null, new c(kVar, jVar, interfaceC1721r0 != null ? interfaceC1721r0.G(new C1541j0(kVar, 0, jVar)) : null, null), 3);
    }

    public final C1549n0 v2() {
        if (!this.f14366H) {
            return null;
        }
        p291o1.L0 l0H = R6.b.h(this, C1549n0.f9747L);
        if (l0H instanceof C1549n0) {
            return (C1549n0) l0H;
        }
        return null;
    }

    public final void w2(Q.k kVar) {
        Q.d dVar;
        if (kotlin.jvm.internal.l.c(this.f9730Q, kVar)) {
            return;
        }
        Q.k kVar2 = this.f9730Q;
        if (kVar2 != null && (dVar = this.f9732U) != null) {
            kVar2.a(new Q.e(dVar));
        }
        this.f9732U = null;
        this.f9730Q = kVar;
    }

    @Override // p291o1.L0
    public final Object x() {
        return f9729Y;
    }

    public /* synthetic */ C1545l0(Q.k kVar, Ck.j0 j0Var, int i10) {
        this(kVar, 1, (i10 & 4) != 0 ? null : j0Var);
    }
}
