package X0;

import V0.AbstractC2555v;
import V0.B;
import V0.C2559z;
import V0.InterfaceC2557x;
import V0.O;
import V0.X;
import V0.i0;
import V0.j0;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface e extends O1.c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<e, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l<e, Unit> f25380b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(l<? super e, Unit> lVar) {
            super(1);
            this.f25380b = lVar;
        }

        @Override // p308oi.l
        public final Unit invoke(e eVar) {
            X0.a.b bVarE1;
            e eVar2 = eVar;
            O1.c cVarB = eVar2.E1().b();
            O1.n nVarC = eVar2.E1().c();
            InterfaceC2557x interfaceC2557xA = eVar2.E1().a();
            long jD = eVar2.E1().d();
            Y0.e eVar3 = eVar2.E1().f25375b;
            l<e, Unit> lVar = this.f25380b;
            e eVar4 = e.this;
            O1.c cVarB2 = eVar4.E1().b();
            O1.n nVarC2 = eVar4.E1().c();
            InterfaceC2557x interfaceC2557xA2 = eVar4.E1().a();
            long jD2 = eVar4.E1().d();
            Y0.e eVar5 = eVar4.E1().f25375b;
            X0.a.b bVarE2 = eVar4.E1();
            bVarE2.f(cVarB);
            bVarE2.g(nVarC);
            bVarE2.e(interfaceC2557xA);
            bVarE2.h(jD);
            bVarE2.f25375b = eVar3;
            interfaceC2557xA.save();
            try {
                lVar.invoke(eVar4);
                return Unit.f62964a;
            } finally {
                interfaceC2557xA.g();
                bVarE1 = eVar4.E1();
                bVarE1.f(cVarB2);
                bVarE1.g(nVarC2);
                bVarE1.e(interfaceC2557xA2);
                bVarE1.h(jD2);
                bVarE1.f25375b = eVar5;
            }
        }
    }

    static /* synthetic */ void A(e eVar, X x10, AbstractC2555v abstractC2555v, float f10, f fVar, C2559z c2559z, int i10, int i11) {
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i11 & 8) != 0) {
            fVar = i.f25382a;
        }
        f fVar2 = fVar;
        if ((i11 & 16) != 0) {
            c2559z = null;
        }
        C2559z c2559z2 = c2559z;
        if ((i11 & 32) != 0) {
            i10 = 3;
        }
        eVar.b2(x10, abstractC2555v, f11, fVar2, c2559z2, i10);
    }

    static /* synthetic */ void J1(e eVar, AbstractC2555v abstractC2555v, long j10, long j11, float f10, f fVar, C2559z c2559z, int i10, int i11) {
        if ((i11 & 2) != 0) {
            j10 = 0;
        }
        long j12 = j10;
        eVar.P0(abstractC2555v, j12, (i11 & 4) != 0 ? v1(eVar.c(), j12) : j11, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? i.f25382a : fVar, (i11 & 32) != 0 ? null : c2559z, (i11 & 64) != 0 ? 3 : i10);
    }

    static /* synthetic */ void M1(e eVar, AbstractC2555v abstractC2555v, float f10, long j10, i iVar, int i10, int i11) {
        if ((i11 & 2) != 0) {
            f10 = U0.f.c(eVar.c()) / 2.0f;
        }
        float f11 = f10;
        if ((i11 & 4) != 0) {
            j10 = eVar.t();
        }
        long j11 = j10;
        if ((i11 & 16) != 0) {
            iVar = i.f25382a;
        }
        i iVar2 = iVar;
        if ((i11 & 64) != 0) {
            i10 = 3;
        }
        eVar.h0(abstractC2555v, f11, j11, iVar2, i10);
    }

    static /* synthetic */ void O1(e eVar, AbstractC2555v abstractC2555v, long j10, long j11, long j12, float f10, f fVar, C2559z c2559z, int i10, int i11) {
        long j13 = (i11 & 2) != 0 ? 0L : j10;
        eVar.D(abstractC2555v, j13, (i11 & 4) != 0 ? v1(eVar.c(), j13) : j11, j12, (i11 & 16) != 0 ? 1.0f : f10, (i11 & 32) != 0 ? i.f25382a : fVar, (i11 & 64) != 0 ? null : c2559z, (i11 & 128) != 0 ? 3 : i10);
    }

    static /* synthetic */ void U0(e eVar, O o10, long j10, float f10, C2559z c2559z, int i10, int i11) {
        if ((i11 & 2) != 0) {
            j10 = 0;
        }
        long j11 = j10;
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        i iVar = i.f25382a;
        if ((i11 & 16) != 0) {
            c2559z = null;
        }
        C2559z c2559z2 = c2559z;
        if ((i11 & 32) != 0) {
            i10 = 3;
        }
        eVar.b0(o10, j11, f11, iVar, c2559z2, i10);
    }

    static void b1(e eVar, O o10, long j10, long j11, long j12, long j13, float f10, f fVar, C2559z c2559z, int i10, int i11, int i12) {
        eVar.V1(o10, (i12 & 2) != 0 ? 0L : j10, j11, (i12 & 8) != 0 ? 0L : j12, (i12 & 16) != 0 ? j11 : j13, (i12 & 32) != 0 ? 1.0f : f10, (i12 & 64) != 0 ? i.f25382a : fVar, c2559z, (i12 & 256) != 0 ? 3 : i10, (i12 & 512) != 0 ? 1 : i11);
    }

    static /* synthetic */ void f0(e eVar, long j10, long j11, long j12, long j13, f fVar, B b10, int i10) {
        long j14 = (i10 & 2) != 0 ? 0L : j11;
        eVar.a0(j10, j14, (i10 & 4) != 0 ? v1(eVar.c(), j14) : j12, j13, (i10 & 16) != 0 ? i.f25382a : fVar, (i10 & 64) != 0 ? null : b10);
    }

    static /* synthetic */ void g0(e eVar, X x10, long j10, float f10, f fVar, int i10) {
        if ((i10 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i10 & 8) != 0) {
            fVar = i.f25382a;
        }
        eVar.R(x10, j10, f11, fVar);
    }

    static /* synthetic */ void k1(e eVar, long j10, float f10, long j11, f fVar, B b10, int i10, int i11) {
        if ((i11 & 2) != 0) {
            f10 = U0.f.c(eVar.c()) / 2.0f;
        }
        float f11 = f10;
        if ((i11 & 4) != 0) {
            j11 = eVar.t();
        }
        eVar.c2(j10, f11, j11, (i11 & 16) != 0 ? i.f25382a : fVar, (i11 & 32) != 0 ? null : b10, (i11 & 64) != 0 ? 3 : i10);
    }

    static /* synthetic */ void u1(e eVar, long j10, long j11, long j12, float f10, int i10, int i11) {
        long j13 = (i11 & 2) != 0 ? 0L : j11;
        eVar.i0(j10, j13, (i11 & 4) != 0 ? v1(eVar.c(), j13) : j12, (i11 & 8) != 0 ? 1.0f : f10, i.f25382a, (i11 & 64) != 0 ? 3 : i10);
    }

    static long v1(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (j11 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static /* synthetic */ void w1(e eVar, long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, f fVar, int i10, int i11) {
        long j13;
        long jV1;
        if ((i11 & 32) != 0) {
            j13 = j11;
            jV1 = v1(eVar.c(), j13);
        } else {
            j13 = j11;
            jV1 = j12;
        }
        eVar.d0(j10, f10, f11, z10, j13, jV1, (i11 & 64) != 0 ? 1.0f : f12, (i11 & 128) != 0 ? i.f25382a : fVar, null, (i11 & 512) != 0 ? 3 : i10);
    }

    void D(AbstractC2555v abstractC2555v, long j10, long j11, long j12, float f10, f fVar, C2559z c2559z, int i10);

    void D0(AbstractC2555v abstractC2555v, long j10, long j11, f fVar);

    void E0(j0 j0Var, long j10, long j11, f fVar);

    X0.a.b E1();

    void M(long j10, long j11, long j12, float f10, int i10);

    void P0(AbstractC2555v abstractC2555v, long j10, long j11, float f10, f fVar, C2559z c2559z, int i10);

    void R(X x10, long j10, float f10, f fVar);

    default void V1(O o10, long j10, long j11, long j12, long j13, float f10, f fVar, C2559z c2559z, int i10, int i11) {
        b1(this, o10, j10, j11, j12, j13, f10, fVar, c2559z, i10, 0, 512);
    }

    void a0(long j10, long j11, long j12, long j13, f fVar, C2559z c2559z);

    void b0(O o10, long j10, float f10, f fVar, C2559z c2559z, int i10);

    void b2(X x10, AbstractC2555v abstractC2555v, float f10, f fVar, C2559z c2559z, int i10);

    default long c() {
        return E1().d();
    }

    void c2(long j10, float f10, long j11, f fVar, C2559z c2559z, int i10);

    void d0(long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, f fVar, C2559z c2559z, int i10);

    O1.n getLayoutDirection();

    void h0(AbstractC2555v abstractC2555v, float f10, long j10, f fVar, int i10);

    default void h1(long j10, Y0.e eVar, l lVar) {
        eVar.g(this, getLayoutDirection(), j10, new a(lVar));
    }

    void i0(long j10, long j11, long j12, float f10, f fVar, int i10);

    void j0(i0 i0Var, long j10, long j11, float f10, float f11);

    default long t() {
        return J2.a.g(E1().d());
    }
}
