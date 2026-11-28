package S0;

import J3.C1336f;
import V0.I;
import p291o1.C5571k;
import p291o1.C5574l0;
import p291o1.C5583s;
import p291o1.H;
import p291o1.InterfaceC5572k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends O0.i.c implements c, InterfaceC5572k0, b {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final f f18913L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f18914M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public t f18915Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p308oi.l<? super f, p248lh.f> f18916T;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<I> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final I invoke() {
            d dVar = d.this;
            t tVar = dVar.f18915Q;
            if (tVar == null) {
                tVar = new t();
                dVar.f18915Q = tVar;
            }
            if (tVar.f18953b == null) {
                I graphicsContext = C5571k.h(dVar).getGraphicsContext();
                tVar.d();
                tVar.f18953b = graphicsContext;
            }
            return tVar;
        }
    }

    public d(f fVar, p308oi.l<? super f, p248lh.f> lVar) {
        this.f18913L = fVar;
        this.f18916T = lVar;
        fVar.f18920a = this;
        fVar.f18923d = new a();
    }

    @Override // S0.c
    public final void W0() {
        t tVar = this.f18915Q;
        if (tVar != null) {
            tVar.d();
        }
        this.f18914M = false;
        this.f18913L.f18921b = null;
        C5583s.a(this);
    }

    @Override // p291o1.InterfaceC5569j
    public final void Z() {
        W0();
    }

    @Override // S0.b
    public final long c() {
        return O1.m.c(C5571k.e(this, 4).f65021c);
    }

    @Override // S0.b
    public final O1.c getDensity() {
        return C5571k.g(this).f66481b0;
    }

    @Override // S0.b
    public final O1.n getLayoutDirection() {
        return C5571k.g(this).f66483c0;
    }

    @Override // p291o1.r
    public final void i(H h3) {
        boolean z10 = this.f18914M;
        f fVar = this.f18913L;
        if (!z10) {
            fVar.f18921b = null;
            fVar.f18922c = h3;
            C5574l0.a(this, new e(this, fVar));
            if (fVar.f18921b == null) {
                throw C1336f.a("DrawResult not defined, did you forget to call onDraw?");
            }
            this.f18914M = true;
        }
        p248lh.f fVar2 = fVar.f18921b;
        kotlin.jvm.internal.l.d(fVar2);
        ((p308oi.l) fVar2.f64508a).invoke(h3);
    }

    @Override // O0.i.c
    public final void k2() {
        t tVar = this.f18915Q;
        if (tVar != null) {
            tVar.d();
        }
    }

    @Override // O0.i.c
    public final void l2() {
        W0();
    }

    @Override // p291o1.r
    public final void o1() {
        W0();
    }

    @Override // p291o1.InterfaceC5569j, p291o1.D0
    public final void p() {
        W0();
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
        W0();
    }
}
