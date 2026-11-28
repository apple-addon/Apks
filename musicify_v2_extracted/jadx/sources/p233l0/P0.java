package p233l0;

import C4.f;
import K.N0;
import K.p1;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.I;
import Nj.J0;
import O.D0;
import O1.n;
import Qj.m0;
import U0.c;
import U0.d;
import V0.AbstractC2555v;
import V0.C2545k;
import V0.C2558y;
import V0.i0;
import com.apple.android.music.library3.C3682e;
import com.apple.android.music.library3.Q0;
import com.google.android.exoplayer2.util.Log;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.D;
import p042bi.y;
import p150gi.e;
import p150gi.i;
import p153h0.o;
import p213k0.b;
import p213k0.g;
import p251m0.AbstractC5427g;
import p251m0.C5429i;
import p251m0.q;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p291o1.AbstractC5558d0;
import p291o1.AbstractC5575m;
import p291o1.B;
import p291o1.C5567i;
import p291o1.C5583s;
import p291o1.G0;
import p291o1.InterfaceC5565h;
import p291o1.InterfaceC5584t;
import p291o1.r;
import p308oi.l;
import p308oi.p;
import p311p0.A0;
import p311p0.B0;
import p311p0.InterfaceC5635s;
import p312p1.C5675o0;
import p425ui.j;
import p447w1.K;
import p447w1.L;
import p507z1.Q;
import p507z1.V;
import p507z1.W;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P0 extends AbstractC5575m implements B, r, InterfaceC5565h, InterfaceC5584t, G0 {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f63076Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f63077T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public l1 f63078U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public m1 f63079V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public q f63080W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public i0 f63081X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f63082Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public p1 f63083Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public D0 f63084a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public p153h0.q f63085b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public InterfaceC5635s f63086c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public D f63087d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public J0 f63088e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public W f63089f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public d f63090g0 = new d(-1.0f, -1.0f, -1.0f, -1.0f);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f63091h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f63092i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final AbstractC5427g f63093j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final o f63094k0;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1", f = "TextFieldCoreModifier.kt", l = {619}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63095a;

        /* JADX INFO: renamed from: l0.P0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1$2", f = "TextFieldCoreModifier.kt", l = {621}, m = "invokeSuspend", v = 1)
        public static final class C0746a extends i implements p<Integer, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63097a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ int f63098b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ P0 f63099c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0746a(P0 p8, Continuation<? super C0746a> continuation) {
                super(2, continuation);
                this.f63099c = p8;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0746a c0746a = new C0746a(this.f63099c, continuation);
                c0746a.f63098b = ((Number) obj).intValue();
                return c0746a;
            }

            @Override // p308oi.p
            public final Object invoke(Integer num, Continuation<? super Unit> continuation) {
                return ((C0746a) create(Integer.valueOf(num.intValue()), continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                D d10;
                Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f63097a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    if (Math.abs(this.f63098b) == 1 && (d10 = this.f63099c.f63087d0) != null) {
                        this.f63097a = 1;
                        Object objE = H.e(new C(d10, null), this);
                        if (objE != obj2) {
                            objE = Unit.f62964a;
                        }
                        if (objE == obj2) {
                            return obj2;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return P0.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f63095a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                D d10 = new D();
                d10.f62967a = 1;
                P0 p8 = P0.this;
                m0 m0VarL = f.l(new L1.i(p8, 5, d10));
                C0746a c0746a = new C0746a(p8, null);
                this.f63095a = 1;
                if (Q0.k(m0VarL, c0746a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public P0(boolean z10, boolean z11, l1 l1Var, m1 m1Var, q qVar, i0 i0Var, boolean z12, p1 p1Var, D0 d10, p153h0.q qVar2, InterfaceC5635s interfaceC5635s) {
        this.f63076Q = z10;
        this.f63077T = z11;
        this.f63078U = l1Var;
        this.f63079V = m1Var;
        this.f63080W = qVar;
        this.f63081X = i0Var;
        this.f63082Y = z12;
        this.f63083Z = p1Var;
        this.f63084a0 = d10;
        this.f63085b0 = qVar2;
        this.f63086c0 = interfaceC5635s;
        boolean z13 = z10 || z11;
        K<p308oi.a<c>> k10 = N0.f9509a;
        C5429i c5429i = new C5429i(m1Var, qVar, l1Var, z13);
        r2(c5429i);
        this.f63093j0 = c5429i;
        o oVar = new o(this.f63085b0, new Q0(this, null), new R0(this, null), new C3682e(this, 3));
        r2(oVar);
        this.f63094k0 = oVar;
    }

    @Override // p291o1.G0
    public final void I0(L l) {
        this.f63093j0.I0(l);
    }

    @Override // p291o1.r
    public final void i(p291o1.H h3) throws Throwable {
        int iG;
        int iF;
        h3.Z1();
        b bVarD = this.f63079V.d();
        Q qC = this.f63078U.c();
        if (qC == null) {
            return;
        }
        Pair<g, W> pair = bVarD.f61741f;
        if (pair != null) {
            int i10 = pair.component1().f61755a;
            long j10 = pair.component2().f86329a;
            if (!W.d(j10)) {
                C2545k c2545kJ = qC.j(W.g(j10), W.f(j10));
                if (i10 == 1) {
                    X x10 = qC.f86313a.f86304b;
                    AbstractC2555v abstractC2555vD = x10.f86331a.f86281a.d();
                    if (abstractC2555vD != null) {
                        X0.e.A(h3, c2545kJ, abstractC2555vD, 0.2f, null, null, 0, 56);
                    } else {
                        long jB = x10.b();
                        if (jB == 16) {
                            jB = C2558y.f23304b;
                        }
                        X0.e.g0(h3, c2545kJ, C2558y.b(jB, C2558y.d(jB) * 0.2f), 0.0f, null, 60);
                    }
                } else {
                    X0.e.g0(h3, c2545kJ, ((A0) C5567i.a(this, B0.f67495a)).f67490b, 0.0f, null, 60);
                }
            }
        }
        long j11 = bVarD.f61739d;
        boolean zD = W.d(j11);
        Pair<g, W> pair2 = bVarD.f61741f;
        if (zD) {
            V.a(h3.E1().a(), qC);
            if (pair2 == null) {
                D d10 = this.f63087d0;
                float fA = d10 != null ? d10.f63025c.a() : 0.0f;
                if (fA != 0.0f && u2()) {
                    d dVarK = this.f63080W.k();
                    i0 i0Var = this.f63081X;
                    float f10 = dVarK.f21747c;
                    float f11 = dVarK.f21745a;
                    float f12 = f10 - f11;
                    h3.j0(i0Var, (((long) Float.floatToRawIntBits((f12 / 2.0f) + f11)) << 32) | (((long) Float.floatToRawIntBits(dVarK.f21746b)) & 4294967295L), dVarK.c(), f12, fA);
                }
            }
        } else {
            if (pair2 == null && (iG = W.g(j11)) != (iF = W.f(j11))) {
                X0.e.g0(h3, qC.j(iG, iF), ((A0) C5567i.a(this, B0.f67495a)).f67490b, 0.0f, null, 60);
            }
            V.a(h3.E1().a(), qC);
        }
        this.f63093j0.i(h3);
    }

    @Override // O0.i.c
    public final void j2() {
        if (this.f63076Q && u2()) {
            v2();
        }
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(AbstractC5558d0 abstractC5558d0) {
        this.f63078U.f63319d.setValue(abstractC5558d0);
        this.f63093j0.m(abstractC5558d0);
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(final InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        D0 d10 = this.f63084a0;
        D0 d11 = D0.Vertical;
        y yVar = y.f36259a;
        if (d10 == d11) {
            final y0 y0VarZ = z10.z(O1.a.a(j10, 0, 0, 0, Log.LOG_LEVEL_OFF, 7));
            final int iMin = Math.min(y0VarZ.f65020b, O1.a.g(j10));
            return interfaceC5440d0.G0(y0VarZ.f65019a, iMin, yVar, new l() { // from class: l0.O0
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    y0.a aVar = (y0.a) obj;
                    y0 y0Var = y0VarZ;
                    int i10 = y0Var.f65020b;
                    P0 p8 = this.f63072a;
                    p8.w2(aVar, iMin, i10, p8.f63079V.d().f61739d, interfaceC5440d0.getLayoutDirection());
                    y0.a.k(aVar, y0Var, 0, -p8.f63083Z.f9759a.p());
                    return Unit.f62964a;
                }
            });
        }
        final y0 y0VarZ2 = z10.z(O1.a.a(j10, 0, Log.LOG_LEVEL_OFF, 0, 0, 13));
        final int iMin2 = Math.min(y0VarZ2.f65019a, O1.a.h(j10));
        return interfaceC5440d0.G0(iMin2, y0VarZ2.f65020b, yVar, new l() { // from class: l0.N0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                y0.a aVar = (y0.a) obj;
                y0 y0Var = y0VarZ2;
                int i10 = y0Var.f65019a;
                P0 p8 = this.f63068a;
                p8.w2(aVar, iMin2, i10, p8.f63079V.d().f61739d, interfaceC5440d0.getLayoutDirection());
                y0.a.k(aVar, y0Var, -p8.f63083Z.f9759a.p(), 0);
                return Unit.f62964a;
            }
        });
    }

    public final boolean u2() {
        if (!this.f63082Y) {
            return false;
        }
        if (!this.f63076Q && !this.f63077T) {
            return false;
        }
        i0 i0Var = this.f63081X;
        float f10 = M0.f63067a;
        return i0Var == null || i0Var.f23277a != 16;
    }

    public final void v2() {
        if (this.f63087d0 == null) {
            this.f63087d0 = new D(((Boolean) C5567i.a(this, C5675o0.w)).booleanValue());
            C5583s.a(this);
        }
        this.f63088e0 = C1699g.c(f2(), null, null, new a(null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d3  */
    public final void w2(y0.a aVar, int i10, int i11, long j10, n nVar) {
        int i12;
        Q qC;
        float f10;
        this.f63083Z.f9760b.f(i10);
        this.f63083Z.f(i11 - i10);
        W w = this.f63089f0;
        if (w != null) {
            int i13 = W.f86328c;
            int i14 = (int) (j10 & 4294967295L);
            long j11 = w.f86329a;
            if (i14 == ((int) (j11 & 4294967295L))) {
                i12 = (int) (j10 >> 32);
                if (i12 == ((int) (j11 >> 32)) && i11 == this.f63091h0 && i10 == this.f63092i0) {
                    i12 = -1;
                }
            } else {
                int i15 = W.f86328c;
                i12 = (int) (j10 & 4294967295L);
            }
        } else {
            int i16 = W.f86328c;
            i12 = (int) (j10 & 4294967295L);
        }
        if (i12 < 0 || !u2() || (qC = this.f63078U.c()) == null) {
            return;
        }
        d dVarC = qC.c(j.i(i12, new p425ui.f(0, qC.f86313a.f86303a.f86347b.length(), 1)));
        boolean z10 = nVar == n.Rtl;
        int iX0 = aVar.x0(M0.f63067a);
        float f11 = dVarC.f21745a;
        float f12 = dVarC.f21747c;
        d dVarB = d.b(dVarC, z10 ? i11 - f12 : f11, z10 ? (i11 - f12) + iX0 : f11 + iX0, 10);
        d dVar = this.f63090g0;
        float f13 = dVar.f21745a;
        float f14 = dVarB.f21745a;
        float f15 = dVarB.f21746b;
        boolean z11 = (f14 == f13 && f15 == dVar.f21746b && i11 == this.f63091h0) ? false : true;
        if (z11 || i10 != this.f63092i0) {
            boolean z12 = this.f63084a0 == D0.Vertical;
            if (z12) {
                f14 = f15;
            }
            float f16 = z12 ? dVarB.f21748d : dVarB.f21747c;
            int iP = this.f63083Z.f9759a.p();
            float f17 = iP + i10;
            if (f16 > f17) {
                f10 = f16 - f17;
            } else {
                float f18 = iP;
                if (f14 >= f18 || f16 - f14 <= i10) {
                    f10 = (f14 >= f18 || f16 - f14 > ((float) i10)) ? 0.0f : f14 - f18;
                } else {
                    f10 = f16 - f17;
                }
            }
            this.f63089f0 = new W(j10);
            this.f63090g0 = dVarB;
            this.f63092i0 = i10;
            this.f63091h0 = i11;
            C1699g.c(f2(), null, I.UNDISPATCHED, new S0(this, f10, z11, dVarC, null), 1);
        }
    }
}
