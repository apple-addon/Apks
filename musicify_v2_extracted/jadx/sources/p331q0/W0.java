package p331q0;

import Aa.j;
import F3.m;
import F9.b;
import G4.C1135c;
import H0.h;
import I.B0;
import K.C1524b;
import O0.c;
import O0.e;
import O0.i;
import S.C2076l;
import S.O0;
import V0.C2558y;
import W.x0;
import com.apple.android.music.browse.k;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p003a0.a;
import p003a0.g;
import p252m1.D;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f69040c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f69042e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f69038a = 30;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f69039b = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f69041d = 6;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f69043f = 48;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f69044g = 68;

    static {
        float f10 = 8;
        f69040c = f10;
        f69042e = f10;
    }

    public static final void a(h hVar, h hVar2, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1302703572);
        int i11 = (c6994qI.C(hVar) ? 4 : 2) | i10 | (c6994qI.C(hVar2) ? 32 : 16);
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            i.a aVar = i.a.f14365a;
            i iVarJ = O0.j(aVar, f69039b, 0.0f, f69040c, 0.0f, 10);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new T0();
                c6994qI.t(objA);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA;
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarJ, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i iVarH = O0.h(D.b(aVar, MimeTypes.BASE_TYPE_TEXT), 0.0f, f69041d, 1);
            e eVar2 = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar2, false);
            int iK2 = c6994qI.K();
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK2))) {
                b.b(iK2, c6994qI, iK2, bVar);
            }
            H1.c(iVarC2, dVar, c6994qI);
            B0.g(i11 & 14, hVar, c6994qI, true);
            i iVarB = D.b(aVar, "action");
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar2, false);
            int iK3 = c6994qI.K();
            J0 j0T3 = c6994qI.T();
            i iVarC3 = O0.h.c(iVarB, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK3))) {
                b.b(iK3, c6994qI, iK3, bVar);
            }
            H1.c(iVarC3, dVar, c6994qI);
            C1135c.e((i11 >> 3) & 14, hVar2, c6994qI, true, true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new k(hVar, hVar2, i10, 1);
        }
    }

    public static final void b(final i iVar, final h hVar, final a aVar, final long j10, final long j11, final float f10, final h hVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-662779944);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(false) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(aVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.f(j10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.f(j11) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i11 |= c6994qI.d(f10) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.C(hVar2) ? 8388608 : 4194304;
        }
        if (c6994qI.s(i11 & 1, (4793491 & i11) != 4793490)) {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            int i12 = i11 >> 6;
            c6994q = c6994qI;
            c1.a(iVar, aVar, j10, j11, f10, H0.i.c(-1429068516, true, new p027b3.i(hVar, 1, hVar2), c6994qI), c6994q, (i11 & 14) | 1572864 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | ((i11 >> 3) & 458752), 16);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: q0.R0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar3 = hVar2;
                    W0.b(iVar, hVar, aVar, j10, j11, f10, hVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(final E0 e10, i iVar, a aVar, long j10, long j11, long j12, float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        final i iVar2;
        final a aVar2;
        final long j13;
        final long j14;
        final long j15;
        final float f11;
        i iVar3;
        final long jA;
        int i12;
        a aVar3;
        long j16;
        float f12;
        long j17;
        h hVarC;
        C6994q c6994qI = interfaceC6988n.i(258660814);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(e10) : c6994qI.C(e10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i13 = i11 | BR.textColorOverride;
        if ((i10 & 3072) == 0) {
            i13 = i11 | 1456;
        }
        if ((i10 & 24576) == 0) {
            i13 |= C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i13 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i13 |= 524288;
        }
        int i14 = 12582912;
        int i15 = i13 | 12582912;
        if (c6994qI.s(i15 & 1, (4793491 & i15) != 4793490)) {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                iVar3 = i.a.f14365a;
                g gVar = ((C0) c6994qI.y(D0.f68940a)).f68934a;
                E1 e11 = C5777p.f69253a;
                long jA2 = m.A(C2558y.b(((C5775o) c6994qI.y(e11)).a(), 0.8f), ((C5775o) c6994qI.y(e11)).c());
                long jC = ((C5775o) c6994qI.y(e11)).c();
                C5775o c5775o = (C5775o) c6994qI.y(e11);
                if (c5775o.d()) {
                    jA = m.A(C2558y.b(c5775o.c(), 0.6f), c5775o.b());
                } else {
                    jA = ((C2558y) c5775o.f69240b.getValue()).f23313a;
                }
                i12 = (-4193281) & i15;
                aVar3 = gVar;
                j16 = jC;
                f12 = 6;
                j17 = jA2;
            } else {
                c6994qI.I();
                iVar3 = iVar;
                aVar3 = aVar;
                j17 = j10;
                j16 = j11;
                f12 = f10;
                i14 = 12582912;
                i12 = i15 & (-4193281);
                jA = j12;
            }
            c6994qI.Z();
            final String strA = e10.a();
            if (strA != null) {
                c6994qI.P(593497188);
                hVarC = H0.i.c(1843479216, true, new p() { // from class: q0.P0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        int i16 = 2;
                        InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                            float f13 = C5767k.f69212a;
                            long j18 = C2558y.f23310h;
                            E1 e12 = C5777p.f69253a;
                            long jA3 = ((C5775o) interfaceC6988n2.y(e12)).a();
                            long j19 = ((C2558y) interfaceC6988n2.y(C5792x.f69329a)).f23313a;
                            if (((C5775o) interfaceC6988n2.y(e12)).d()) {
                                m.D(j19);
                            } else {
                                m.D(j19);
                            }
                            C5794y c5794y = new C5794y(j18, jA, j18, C2558y.b(jA3, 0.38f));
                            E0 e13 = e10;
                            boolean zC = interfaceC6988n2.C(e13);
                            Object objA = interfaceC6988n2.A();
                            if (zC || objA == InterfaceC6988n.a.f86081a) {
                                objA = new C1524b(e13, 5);
                                interfaceC6988n2.t(objA);
                            }
                            C5773n.a((p308oi.a) objA, i.a.f14365a, null, ((C0) interfaceC6988n2.y(D0.f68940a)).f68934a, c5794y, C5767k.f69214c, H0.i.c(-929149933, true, new j(strA, i16), interfaceC6988n2), interfaceC6988n2, C.ENCODING_PCM_32BIT);
                        } else {
                            interfaceC6988n2.I();
                        }
                        return Unit.f62964a;
                    }
                }, c6994qI);
                c6994qI.Y(false);
            } else {
                c6994qI.P(593796152);
                c6994qI.Y(false);
                hVarC = null;
            }
            c6994q = c6994qI;
            b(O0.f(iVar3, 12), hVarC, aVar3, j17, j16, f12, H0.i.c(-261845785, true, new Aa.o(e10, 5), c6994qI), c6994q, (i12 & 896) | i14 | ((i12 >> 3) & 3670016));
            j15 = jA;
            iVar2 = iVar3;
            aVar2 = aVar3;
            j13 = j17;
            j14 = j16;
            f11 = f12;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            iVar2 = iVar;
            aVar2 = aVar;
            j13 = j10;
            j14 = j11;
            j15 = j12;
            f11 = f10;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: q0.Q0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    long j18 = j15;
                    float f13 = f11;
                    W0.c(e10, iVar2, aVar2, j13, j14, j18, f13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(343813818);
        int i11 = (c6994qI.C(hVar) ? 4 : 2) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 3) != 2)) {
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = V0.f69034a;
                c6994qI.t(objA);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA;
            i.a aVar = i.a.f14365a;
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i iVarG = O0.g(aVar, f69039b, f69041d);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iK2 = c6994qI.K();
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarG, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK2))) {
                b.b(iK2, c6994qI, iK2, bVar);
            }
            H1.c(iVarC2, dVar, c6994qI);
            C1135c.e(i11 & 14, hVar, c6994qI, true, true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new x0(hVar, i10, 1);
        }
    }
}
