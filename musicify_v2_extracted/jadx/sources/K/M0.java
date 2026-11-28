package K;

import F7.C1131j;
import Nj.C1699g;
import android.view.View;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p291o1.AbstractC5558d0;
import p291o1.C5571k;
import p291o1.C5573l;
import p291o1.C5574l0;
import p291o1.InterfaceC5572k0;
import p291o1.InterfaceC5584t;
import p506z0.C7004v0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M0 extends O0.i.c implements InterfaceC5584t, p291o1.r, p291o1.G0, InterfaceC5572k0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p308oi.l<? super O1.c, U0.c> f9486L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p308oi.l<? super O1.h, Unit> f9487M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f9488Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f9489T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f9490U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f9491V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f9492W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f9493X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public c1 f9494Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public View f9495Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public O1.c f9496a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public b1 f9497b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p506z0.C0 f9498c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public p506z0.M f9499d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f9500e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public O1.l f9501f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Pj.c f9502g0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.MagnifierNode$onAttach$1", f = "Magnifier.android.kt", l = {382, 386}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9503a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return M0.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        /* JADX WARN: Code duplicated, block: B:13:0x0025  */
        /* JADX WARN: Code duplicated, block: B:16:0x002e  */
        /* JADX WARN: Code duplicated, block: B:18:0x0032  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0030 -> B:11:0x0021). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x003e -> B:21:0x0041). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f9503a
                r2 = 2
                r3 = 1
                K.M0 r4 = K.M0.this
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p020ai.r.b(r6)
                goto L41
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)
                goto L2e
            L1e:
                p020ai.r.b(r6)
            L21:
                Pj.c r6 = r4.f9502g0
                if (r6 == 0) goto L2e
                r5.f9503a = r3
                java.lang.Object r6 = r6.F(r5)
                if (r6 != r0) goto L2e
                goto L40
            L2e:
                K.b1 r6 = r4.f9497b0
                if (r6 == 0) goto L21
                Cc.a r6 = new Cc.a
                r1 = 1
                r6.<init>(r1)
                r5.f9503a = r2
                java.lang.Object r6 = p506z0.C6987m0.b(r6, r5)
                if (r6 != r0) goto L41
            L40:
                return r0
            L41:
                K.b1 r6 = r4.f9497b0
                if (r6 == 0) goto L21
                r6.c()
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: K.M0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public M0() {
        throw null;
    }

    public M0(p308oi.l lVar, p308oi.l lVar2, float f10, boolean z10, long j10, float f11, float f12, boolean z11, c1 c1Var) {
        this.f9486L = lVar;
        this.f9487M = lVar2;
        this.f9488Q = f10;
        this.f9489T = z10;
        this.f9490U = j10;
        this.f9491V = f11;
        this.f9492W = f12;
        this.f9493X = z11;
        this.f9494Y = c1Var;
        this.f9498c0 = new p506z0.C0(null, C7004v0.f86196a);
        this.f9500e0 = 9205357640488583168L;
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L l) {
        l.d(N0.f9509a, new L0(this, 0));
    }

    @Override // p291o1.r
    public final void i(p291o1.H h3) {
        h3.Z1();
        Pj.c cVar = this.f9502g0;
        if (cVar != null) {
            cVar.e(Unit.f62964a);
        }
    }

    @Override // O0.i.c
    public final void j2() {
        u0();
        this.f9502g0 = Pj.k.a(0, 7, null);
        C1699g.c(f2(), null, Nj.I.UNDISPATCHED, new a(null), 1);
    }

    @Override // O0.i.c
    public final void k2() {
        b1 b1Var = this.f9497b0;
        if (b1Var != null) {
            b1Var.dismiss();
        }
        this.f9497b0 = null;
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(AbstractC5558d0 abstractC5558d0) {
        this.f9498c0.setValue(abstractC5558d0);
    }

    public final long r2() {
        if (this.f9499d0 == null) {
            this.f9499d0 = C4.f.f(new C1131j(this, 1));
        }
        p506z0.M m10 = this.f9499d0;
        if (m10 != null) {
            return ((U0.c) m10.getValue()).f21743a;
        }
        return 9205357640488583168L;
    }

    public final void s2() {
        b1 b1Var = this.f9497b0;
        if (b1Var != null) {
            b1Var.dismiss();
        }
        View viewA = this.f9495Z;
        if (viewA == null) {
            viewA = C5573l.a(this);
        }
        View view = viewA;
        this.f9495Z = view;
        O1.c cVar = this.f9496a0;
        if (cVar == null) {
            cVar = C5571k.g(this).f66481b0;
        }
        O1.c cVar2 = cVar;
        this.f9496a0 = cVar2;
        this.f9497b0 = this.f9494Y.a(view, this.f9489T, this.f9490U, this.f9491V, this.f9492W, this.f9493X, cVar2, this.f9488Q);
        u2();
    }

    public final void t2() {
        O1.c cVar = this.f9496a0;
        if (cVar == null) {
            cVar = C5571k.g(this).f66481b0;
            this.f9496a0 = cVar;
        }
        long j10 = this.f9486L.invoke(cVar).f21743a;
        if ((j10 & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & r2()) == 9205357640488583168L) {
            this.f9500e0 = 9205357640488583168L;
            b1 b1Var = this.f9497b0;
            if (b1Var != null) {
                b1Var.dismiss();
                return;
            }
            return;
        }
        this.f9500e0 = U0.c.f(r2(), j10);
        if (this.f9497b0 == null) {
            s2();
        }
        b1 b1Var2 = this.f9497b0;
        if (b1Var2 != null) {
            b1Var2.b(this.f9500e0, 9205357640488583168L, this.f9488Q);
        }
        u2();
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
        C5574l0.a(this, new K0(this, 0));
    }

    public final void u2() {
        O1.c cVar;
        b1 b1Var = this.f9497b0;
        if (b1Var == null || (cVar = this.f9496a0) == null || O1.l.a(b1Var.a(), this.f9501f0)) {
            return;
        }
        p308oi.l<? super O1.h, Unit> lVar = this.f9487M;
        if (lVar != null) {
            lVar.invoke(new O1.h(cVar.C(O1.m.c(b1Var.a()))));
        }
        this.f9501f0 = new O1.l(b1Var.a());
    }
}
