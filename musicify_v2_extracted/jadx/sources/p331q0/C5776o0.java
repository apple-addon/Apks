package p331q0;

import H1.n;
import I.C;
import I.C1251m;
import I.C1270w;
import I.D;
import I.O;
import I.T0;
import I.V;
import I.i1;
import K.f1;
import O0.i;
import O1.c;
import S.C2062f1;
import Sa.E;
import V0.C2558y;
import X0.e;
import X0.j;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p312p1.C5675o0;
import p447w1.v;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: q0.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5776o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f69251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1270w f69252b;

    static {
        int i10 = C5770l0.f69219a;
        f69251a = 40;
        new C1270w(0.2f, 0.0f, 0.8f, 1.0f);
        new C1270w(0.4f, 0.0f, 1.0f, 1.0f);
        new C1270w(0.0f, 0.0f, 0.65f, 1.0f);
        new C1270w(0.1f, 0.0f, 0.45f, 1.0f);
        f69252b = new C1270w(0.4f, 0.0f, 0.2f, 1.0f);
    }

    public static final void a(final i iVar, final long j10, final float f10, long j11, int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        C6994q c6994q;
        final long j12;
        final int i12;
        int i13;
        long j13;
        int i14;
        final long j14;
        C6994q c6994qI = interfaceC6988n.i(-1119119072);
        int i15 = i11 | (c6994qI.f(j10) ? 32 : 16) | 11264;
        if (c6994qI.s(i15 & 1, (i15 & 9363) != 9362)) {
            c6994qI.z0();
            if ((i11 & 1) == 0 || c6994qI.g0()) {
                i13 = i15 & (-57345);
                j13 = C2558y.f23310h;
                i14 = 2;
            } else {
                c6994qI.I();
                i13 = i15 & (-57345);
                j13 = j11;
                i14 = i10;
            }
            c6994qI.Z();
            final j jVar = new j(i14, 0, ((c) c6994qI.y(C5675o0.f67966h)).A1(f10), 0.0f, 26);
            O oC = V.c(null, c6994qI, 1);
            T0 t9 = i1.f6769b;
            C c10 = D.f6597d;
            final O.a aVarB = V.b(oC, 0, 5, t9, C1251m.a(C1251m.f(6660, 0, c10, 2), null, 6), null, c6994qI, 33208, 16);
            final O.a aVarA = V.a(oC, 0.0f, 286.0f, C1251m.a(C1251m.f(1332, 0, c10, 2), null, 6), null, c6994qI, 4536, 8);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new Sa.D(5);
                c6994qI.t(objA);
            }
            final O.a aVarA2 = V.a(oC, 0.0f, 290.0f, C1251m.a(C1251m.b((l) objA), null, 6), null, c6994qI, 4536, 8);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new E(6);
                c6994qI.t(objA2);
            }
            final O.a aVarA3 = V.a(oC, 0.0f, 290.0f, C1251m.a(C1251m.b((l) objA2), null, 6), null, c6994qI, 4536, 8);
            c6994q = c6994qI;
            boolean z10 = true;
            i iVarN = C2062f1.n(v.b(iVar, true, new f1(0)), f69251a);
            boolean zC = c6994q.C(jVar) | c6994q.O(aVarB) | c6994q.O(aVarA2) | c6994q.O(aVarA3) | c6994q.O(aVarA);
            if ((((i13 & 112) ^ 48) <= 32 || !c6994q.f(j10)) && (i13 & 48) != 32) {
                z10 = false;
            }
            boolean z11 = zC | z10;
            Object objA3 = c6994q.A();
            if (z11 || objA3 == c0912a) {
                j14 = j13;
                l lVar = new l() { // from class: q0.m0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        float f11;
                        e eVar = (e) obj;
                        j jVar2 = jVar;
                        C5776o0.b(eVar, 0.0f, 360.0f, j14, jVar2);
                        float fIntValue = (((Number) aVarB.f6645d.getValue()).intValue() * 216.0f) % 360.0f;
                        float fFloatValue = ((Number) aVarA2.f6645d.getValue()).floatValue();
                        O.a aVar = aVarA3;
                        float fAbs = Math.abs(fFloatValue - ((Number) aVar.f6645d.getValue()).floatValue());
                        float fFloatValue2 = ((Number) aVar.f6645d.getValue()).floatValue() + ((Number) aVarA.f6645d.getValue()).floatValue() + (fIntValue - 90.0f);
                        if (jVar2.f25385c == 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = ((f10 / (C5776o0.f69251a / 2)) * 57.29578f) / 2.0f;
                        }
                        C5776o0.b(eVar, fFloatValue2 + f11, Math.max(fAbs, 0.1f), j10, jVar2);
                        return Unit.f62964a;
                    }
                };
                c6994q.t(lVar);
                objA3 = lVar;
            } else {
                j14 = j13;
            }
            n.c(iVarN, (l) objA3, c6994q, 0);
            j12 = j14;
            i12 = i14;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            j12 = j11;
            i12 = i10;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(j10, f10, j12, i12, i11) { // from class: q0.n0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f69235b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f69236c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f69237d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f69238e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(391);
                    long j15 = this.f69237d;
                    int i16 = this.f69238e;
                    C5776o0.a(this.f69234a, this.f69235b, this.f69236c, j15, i16, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(e eVar, float f10, float f11, long j10, j jVar) {
        float f12 = 2;
        float f13 = jVar.f25383a / f12;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32)) - (f12 * f13);
        e.w1(eVar, j10, f10, f11, false, (((long) Float.floatToRawIntBits(f13)) & 4294967295L) | (Float.floatToRawIntBits(f13) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), 0.0f, jVar, 0, 832);
    }
}
