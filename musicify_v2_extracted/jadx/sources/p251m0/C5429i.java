package p251m0;

import C4.f;
import I.C1231c;
import I.C1257p;
import K.M0;
import K.N0;
import K.e1;
import Nj.C1699g;
import Nj.G;
import Nj.J0;
import O1.l;
import Qj.InterfaceC1833h;
import Qj.m0;
import S.Q;
import U0.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p035bb.b;
import p150gi.e;
import p150gi.i;
import p233l0.l1;
import p233l0.m1;
import p291o1.AbstractC5558d0;
import p291o1.H;
import p291o1.InterfaceC5565h;
import p308oi.p;
import p311p0.X;
import p447w1.K;
import p447w1.L;
import p506z0.C0;

/* JADX INFO: renamed from: m0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5429i extends AbstractC5427g implements InterfaceC5565h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public m1 f64704Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public q f64705T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public l1 f64706U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f64707V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final C0 f64708W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final C1231c<c, C1257p> f64709X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final M0 f64710Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public J0 f64711Z;

    /* JADX INFO: renamed from: m0.i$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1", f = "AndroidTextFieldMagnifier.android.kt", l = {144}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f64713b;

        /* JADX INFO: renamed from: m0.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0767a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C5429i f64715a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ G f64716b;

            public C0767a(C5429i c5429i, G g10) {
                this.f64715a = c5429i;
                this.f64716b = g10;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                long j10 = ((c) obj).f21743a;
                C5429i c5429i = this.f64715a;
                long j11 = c5429i.f64709X.d().f21743a & 9223372034707292159L;
                C1231c<c, C1257p> c1231c = c5429i.f64709X;
                if (j11 == 9205357640488583168L || (9223372034707292159L & j10) == 9205357640488583168L || Float.intBitsToFloat((int) (c1231c.d().f21743a & 4294967295L)) == Float.intBitsToFloat((int) (j10 & 4294967295L))) {
                    Object objE = c1231c.e(new c(j10), continuation);
                    return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
                }
                C1699g.c(this.f64716b, null, null, new C5428h(c5429i, j10, null), 3);
                return Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C5429i.this.new a(continuation);
            aVar.f64713b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64712a;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.f64713b;
                C5429i c5429i = C5429i.this;
                m0 m0VarL = f.l(new b(c5429i, 6));
                C0767a c0767a = new C0767a(c5429i, g10);
                this.f64712a = 1;
                if (m0VarL.collect(c0767a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5429i(m1 m1Var, q qVar, l1 l1Var, boolean z10) {
        this.f64704Q = m1Var;
        this.f64705T = qVar;
        this.f64706U = l1Var;
        this.f64707V = z10;
        C0 c0H = f.h(new l(0L));
        this.f64708W = c0H;
        this.f64709X = new C1231c<>(new c(C5426f.a(this.f64704Q, this.f64705T, this.f64706U, ((l) c0H.getValue()).f14406a)), X.f67569b, new c(X.f67570c), 8);
        p035bb.a aVar = new p035bb.a(this, 4);
        Q q2 = new Q(this, 5);
        K<p308oi.a<c>> k10 = N0.f9509a;
        M0 m10 = new M0(aVar, q2, Float.NaN, true, 9205357640488583168L, Float.NaN, Float.NaN, true, e1.f9657a);
        r2(m10);
        this.f64710Y = m10;
    }

    @Override // p251m0.AbstractC5427g, p291o1.G0
    public final void I0(L l) {
        this.f64710Y.I0(l);
    }

    @Override // p251m0.AbstractC5427g, p291o1.r
    public final void i(H h3) {
        h3.Z1();
        this.f64710Y.i(h3);
    }

    @Override // O0.i.c
    public final void j2() {
        v2();
    }

    @Override // p251m0.AbstractC5427g, p252m1.InterfaceC5458m0
    public final void m(AbstractC5558d0 abstractC5558d0) {
        this.f64710Y.m(abstractC5558d0);
    }

    @Override // p251m0.AbstractC5427g
    public final void u2(m1 m1Var, q qVar, l1 l1Var, boolean z10) {
        m1 m1Var2 = this.f64704Q;
        q qVar2 = this.f64705T;
        l1 l1Var2 = this.f64706U;
        boolean z11 = this.f64707V;
        this.f64704Q = m1Var;
        this.f64705T = qVar;
        this.f64706U = l1Var;
        this.f64707V = z10;
        if (kotlin.jvm.internal.l.c(m1Var, m1Var2) && kotlin.jvm.internal.l.c(qVar, qVar2) && kotlin.jvm.internal.l.c(l1Var, l1Var2) && z10 == z11) {
            return;
        }
        v2();
    }

    public final void v2() {
        J0 j10 = this.f64711Z;
        if (j10 != null) {
            j10.a(null);
        }
        this.f64711Z = null;
        K<p308oi.a<c>> k10 = N0.f9509a;
        this.f64711Z = C1699g.c(f2(), null, null, new a(null), 3);
    }
}
