package V0;

import kotlin.Unit;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.y0;
import p291o1.AbstractC5558d0;
import p291o1.C5571k;
import p291o1.G0;

/* JADX INFO: renamed from: V0.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2553t extends O0.i.c implements p291o1.B, G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p308oi.l<? super M, Unit> f23297L;

    /* JADX INFO: renamed from: V0.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y0 f23298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C2553t f23299b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y0 y0Var, C2553t c2553t) {
            super(1);
            this.f23298a = y0Var;
            this.f23299b = c2553t;
        }

        @Override // p308oi.l
        public final Unit invoke(y0.a aVar) {
            y0.a.p(aVar, this.f23298a, 0, 0, this.f23299b.f23297L, 4);
            return Unit.f62964a;
        }
    }

    public C2553t(p308oi.l<? super M, Unit> lVar) {
        this.f23297L = lVar;
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L l) {
        f0 f0Var;
        boolean z10;
        AbstractC5558d0 abstractC5558d0E = C5571k.e(this, 2);
        if (abstractC5558d0E.f66727k0) {
            f0Var = abstractC5558d0E.f66725i0;
            z10 = abstractC5558d0E.f66726j0;
        } else {
            c0 c0Var = L.f23196a;
            if (c0Var == null) {
                L.f23196a = new c0();
            } else {
                c0Var.b();
            }
            c0 c0Var2 = L.f23196a;
            kotlin.jvm.internal.l.d(c0Var2);
            c0Var2.f23224U = abstractC5558d0E.f66708M.f66481b0;
            c0Var2.f23223T = O1.m.c(abstractC5558d0E.f65021c);
            M0.g gVarA = M0.g.a.a();
            p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
            M0.g gVarB = M0.g.a.b(gVarA);
            try {
                this.f23297L.invoke(c0Var2);
                Unit unit = Unit.f62964a;
                M0.g.a.d(gVarA, gVarB, lVarE);
                f0Var = c0Var2.f23220L;
                z10 = c0Var2.f23221M;
            } catch (Throwable th2) {
                M0.g.a.d(gVarA, gVarB, lVarE);
                throw th2;
            }
        }
        if (z10) {
            p447w1.H.o(l, f0Var);
        }
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        y0 y0VarZ = z10.z(j10);
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.y.f36259a, new a(y0VarZ, this));
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f23297L + ')';
    }

    @Override // p291o1.G0
    public final boolean w() {
        return false;
    }
}
