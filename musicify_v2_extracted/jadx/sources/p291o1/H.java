package p291o1;

import J3.C1336f;
import O0.i;
import O1.m;
import V0.AbstractC2555v;
import V0.C2559z;
import V0.InterfaceC2557x;
import V0.O;
import V0.X;
import V0.i0;
import V0.j0;
import X0.c;
import X0.e;
import X0.f;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements e, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X0.a f66522a = new X0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f66523b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<e, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ r f66525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l<e, Unit> f66526c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(r rVar, l<? super e, Unit> lVar) {
            super(1);
            this.f66525b = rVar;
            this.f66526c = lVar;
        }

        @Override // p308oi.l
        public final Unit invoke(e eVar) throws Throwable {
            r rVar;
            e eVar2 = eVar;
            H h3 = H.this;
            r rVar2 = h3.f66523b;
            X0.a aVar = h3.f66522a;
            h3.f66523b = this.f66525b;
            try {
                O1.c cVarB = eVar2.E1().b();
                O1.n nVarC = eVar2.E1().c();
                InterfaceC2557x interfaceC2557xA = eVar2.E1().a();
                long jD = eVar2.E1().d();
                Y0.e eVar3 = eVar2.E1().f25375b;
                l<e, Unit> lVar = this.f66526c;
                O1.c cVarB2 = aVar.f25367b.b();
                O1.n nVarC2 = aVar.f25367b.c();
                InterfaceC2557x interfaceC2557xA2 = aVar.f25367b.a();
                long jD2 = aVar.f25367b.d();
                X0.a.b bVar = aVar.f25367b;
                try {
                    Y0.e eVar4 = bVar.f25375b;
                    bVar.f(cVarB);
                    bVar.g(nVarC);
                    bVar.e(interfaceC2557xA);
                    bVar.h(jD);
                    bVar.f25375b = eVar3;
                    interfaceC2557xA.save();
                    try {
                        lVar.invoke(h3);
                        interfaceC2557xA.g();
                        X0.a.b bVar2 = aVar.f25367b;
                        bVar2.f(cVarB2);
                        bVar2.g(nVarC2);
                        bVar2.e(interfaceC2557xA2);
                        bVar2.h(jD2);
                        bVar2.f25375b = eVar4;
                        h3.f66523b = rVar2;
                        return Unit.f62964a;
                    } catch (Throwable th2) {
                        rVar = rVar2;
                        try {
                            interfaceC2557xA.g();
                            X0.a.b bVar3 = aVar.f25367b;
                            bVar3.f(cVarB2);
                            bVar3.g(nVarC2);
                            bVar3.e(interfaceC2557xA2);
                            bVar3.h(jD2);
                            bVar3.f25375b = eVar4;
                            throw th2;
                        } catch (Throwable th3) {
                            th = th3;
                            h3.f66523b = rVar;
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    rVar = rVar2;
                }
            } catch (Throwable th5) {
                th = th5;
                rVar = rVar2;
            }
        }
    }

    @Override // O1.c
    public final float A1(float f10) {
        return this.f66522a.getDensity() * f10;
    }

    @Override // O1.c
    public final long B(float f10) {
        return this.f66522a.B(f10);
    }

    @Override // O1.c
    public final long C(long j10) {
        return this.f66522a.C(j10);
    }

    @Override // X0.e
    public final void D(AbstractC2555v abstractC2555v, long j10, long j11, long j12, float f10, f fVar, C2559z c2559z, int i10) {
        this.f66522a.D(abstractC2555v, j10, j11, j12, f10, fVar, c2559z, i10);
    }

    @Override // X0.e
    public final void D0(AbstractC2555v abstractC2555v, long j10, long j11, f fVar) {
        this.f66522a.D0(abstractC2555v, j10, j11, fVar);
    }

    @Override // X0.e
    public final void E0(j0 j0Var, long j10, long j11, f fVar) {
        this.f66522a.E0(j0Var, j10, j11, fVar);
    }

    @Override // X0.e
    public final X0.a.b E1() {
        return this.f66522a.f25367b;
    }

    @Override // O1.c
    public final float H0(long j10) {
        return this.f66522a.H0(j10);
    }

    @Override // O1.c
    public final float K(long j10) {
        return this.f66522a.K(j10);
    }

    @Override // X0.e
    public final void M(long j10, long j11, long j12, float f10, int i10) {
        this.f66522a.M(j10, j11, j12, f10, i10);
    }

    @Override // X0.e
    public final void P0(AbstractC2555v abstractC2555v, long j10, long j11, float f10, f fVar, C2559z c2559z, int i10) {
        this.f66522a.P0(abstractC2555v, j10, j11, f10, fVar, c2559z, i10);
    }

    @Override // X0.e
    public final void R(X x10, long j10, float f10, f fVar) {
        this.f66522a.R(x10, j10, f10, fVar);
    }

    @Override // O1.c
    public final long U(float f10) {
        return this.f66522a.U(f10);
    }

    @Override // O1.c
    public final long U1(long j10) {
        return this.f66522a.U1(j10);
    }

    @Override // X0.e
    public final void V1(O o10, long j10, long j11, long j12, long j13, float f10, f fVar, C2559z c2559z, int i10, int i11) {
        this.f66522a.V1(o10, j10, j11, j12, j13, f10, fVar, c2559z, i10, i11);
    }

    @Override // X0.c
    public final void Z1() {
        X0.a aVar = this.f66522a;
        InterfaceC2557x interfaceC2557xA = aVar.f25367b.a();
        r rVar = this.f66523b;
        if (rVar == null) {
            throw C1336f.a("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        i.c cVarB = rVar.g().f14372f;
        if (cVarB != null && (cVarB.f14370d & 4) != 0) {
            while (true) {
                if (cVarB != null) {
                    int i10 = cVarB.f14369c;
                    if ((i10 & 2) == 0) {
                        if ((i10 & 4) != 0) {
                            break;
                        } else {
                            cVarB = cVarB.f14372f;
                        }
                    }
                }
                cVarB = null;
                break;
            }
        } else {
            cVarB = null;
            break;
        }
        if (cVarB == null) {
            AbstractC5558d0 abstractC5558d0E = C5571k.e(rVar, 4);
            if (abstractC5558d0E.n1() == rVar.g()) {
                abstractC5558d0E = abstractC5558d0E.f66711U;
                kotlin.jvm.internal.l.d(abstractC5558d0E);
            }
            abstractC5558d0E.Q1(interfaceC2557xA, aVar.f25367b.f25375b);
            return;
        }
        B0.c cVar = null;
        while (cVarB != null) {
            if (cVarB instanceof r) {
                r rVar2 = (r) cVarB;
                Y0.e eVar = aVar.f25367b.f25375b;
                AbstractC5558d0 abstractC5558d0E2 = C5571k.e(rVar2, 4);
                long jC = m.c(abstractC5558d0E2.f65021c);
                E e10 = abstractC5558d0E2.f66708M;
                e10.getClass();
                I.a(e10).getSharedDrawScope().b(interfaceC2557xA, jC, abstractC5558d0E2, rVar2, eVar);
            } else if ((cVarB.f14369c & 4) != 0 && (cVarB instanceof AbstractC5575m)) {
                int i11 = 0;
                for (i.c cVar2 = ((AbstractC5575m) cVarB).f66782M; cVar2 != null; cVar2 = cVar2.f14372f) {
                    if ((cVar2.f14369c & 4) != 0) {
                        i11++;
                        if (i11 == 1) {
                            cVarB = cVar2;
                        } else {
                            if (cVar == null) {
                                cVar = new B0.c(0, new i.c[16]);
                            }
                            if (cVarB != null) {
                                cVar.e(cVarB);
                                cVarB = null;
                            }
                            cVar.e(cVar2);
                        }
                    }
                }
                if (i11 == 1) {
                }
            }
            cVarB = C5571k.b(cVar);
        }
    }

    @Override // X0.e
    public final void a0(long j10, long j11, long j12, long j13, f fVar, C2559z c2559z) {
        this.f66522a.a0(j10, j11, j12, j13, fVar, c2559z);
    }

    public final void b(InterfaceC2557x interfaceC2557x, long j10, AbstractC5558d0 abstractC5558d0, r rVar, Y0.e eVar) {
        r rVar2 = this.f66523b;
        this.f66523b = rVar;
        O1.n nVar = abstractC5558d0.f66708M.f66483c0;
        X0.a aVar = this.f66522a;
        O1.c cVarB = aVar.f25367b.b();
        X0.a.b bVar = aVar.f25367b;
        O1.n nVarC = bVar.c();
        InterfaceC2557x interfaceC2557xA = bVar.a();
        long jD = bVar.d();
        Y0.e eVar2 = bVar.f25375b;
        bVar.f(abstractC5558d0);
        bVar.g(nVar);
        bVar.e(interfaceC2557x);
        bVar.h(j10);
        bVar.f25375b = eVar;
        interfaceC2557x.save();
        try {
            rVar.i(this);
            interfaceC2557x.g();
            bVar.f(cVarB);
            bVar.g(nVarC);
            bVar.e(interfaceC2557xA);
            bVar.h(jD);
            bVar.f25375b = eVar2;
            this.f66523b = rVar2;
        } catch (Throwable th2) {
            interfaceC2557x.g();
            bVar.f(cVarB);
            bVar.g(nVarC);
            bVar.e(interfaceC2557xA);
            bVar.h(jD);
            bVar.f25375b = eVar2;
            throw th2;
        }
    }

    @Override // X0.e
    public final void b0(O o10, long j10, float f10, f fVar, C2559z c2559z, int i10) {
        this.f66522a.b0(o10, j10, f10, fVar, c2559z, i10);
    }

    @Override // X0.e
    public final void b2(X x10, AbstractC2555v abstractC2555v, float f10, f fVar, C2559z c2559z, int i10) {
        this.f66522a.b2(x10, abstractC2555v, f10, fVar, c2559z, i10);
    }

    @Override // X0.e
    public final long c() {
        return this.f66522a.c();
    }

    @Override // X0.e
    public final void c2(long j10, float f10, long j11, f fVar, C2559z c2559z, int i10) {
        this.f66522a.c2(j10, f10, j11, fVar, c2559z, i10);
    }

    @Override // X0.e
    public final void d0(long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, f fVar, C2559z c2559z, int i10) {
        this.f66522a.d0(j10, f10, f11, z10, j11, j12, f12, fVar, c2559z, i10);
    }

    @Override // O1.c
    public final float getDensity() {
        return this.f66522a.getDensity();
    }

    @Override // X0.e
    public final O1.n getLayoutDirection() {
        return this.f66522a.f25366a.f25371b;
    }

    @Override // X0.e
    public final void h0(AbstractC2555v abstractC2555v, float f10, long j10, f fVar, int i10) {
        this.f66522a.h0(abstractC2555v, f10, j10, fVar, i10);
    }

    @Override // X0.e
    public final void h1(long j10, Y0.e eVar, l lVar) {
        eVar.g(this, getLayoutDirection(), j10, new a(this.f66523b, lVar));
    }

    @Override // X0.e
    public final void i0(long j10, long j11, long j12, float f10, f fVar, int i10) {
        this.f66522a.i0(j10, j11, j12, f10, fVar, i10);
    }

    @Override // X0.e
    public final void j0(i0 i0Var, long j10, long j11, float f10, float f11) {
        this.f66522a.j0(i0Var, j10, j11, f10, f11);
    }

    @Override // O1.c
    public final float q1(int i10) {
        return this.f66522a.q1(i10);
    }

    @Override // O1.c
    public final float r1(float f10) {
        return f10 / this.f66522a.getDensity();
    }

    @Override // X0.e
    public final long t() {
        return this.f66522a.t();
    }

    @Override // O1.c
    public final int x0(float f10) {
        return this.f66522a.x0(f10);
    }

    @Override // O1.c
    public final float y1() {
        return this.f66522a.y1();
    }
}
