package Sb;

import K.C1565w;
import S.C2062f1;
import S.C2076l;
import V0.C2558y;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2229l {
    public static final void a(final String text, final p308oi.a onClick, O0.i.a aVar, boolean z10, final long j10, p507z1.X x10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        int i12;
        O0.i.a aVar2;
        p507z1.X xD;
        final boolean z11;
        C6994q c6994q;
        final p507z1.X x11;
        final O0.i.a aVar3;
        final boolean z12;
        kotlin.jvm.internal.l.g(text, "text");
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(270440586);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.O(text) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(onClick) ? 32 : 16;
        }
        int i13 = i11 | 28032;
        if ((i10 & 196608) == 0) {
            i13 |= c6994qI.f(j10) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= 524288;
        }
        if ((599187 & i13) == 599186 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
            z12 = z10;
            c6994q = c6994qI;
            x11 = x10;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                i12 = i13 & (-3670017);
                aVar2 = O0.i.a.f14365a;
                xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI);
                z11 = true;
            } else {
                c6994qI.I();
                i12 = i13 & (-3670017);
                aVar2 = aVar;
                z11 = z10;
                xD = x10;
            }
            int i14 = i12;
            c6994qI.Z();
            c6994qI.P(-1607433194);
            long jB = C2558y.b(C2558y.f23310h, 0.2f);
            c6994qI.Y(false);
            O0.i iVarC = K.U.c(C1565w.b(Kf.f.f(aVar2, p003a0.h.f28635a), jB, V0.a0.f23213a), z11, null, null, onClick, 14);
            c6994qI.P(-1607421739);
            boolean z13 = (i14 & 7168) == 2048;
            Object objA = c6994qI.A();
            if (z13 || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.l() { // from class: Sb.j
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p447w1.L semantics = (p447w1.L) obj;
                        kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                        if (!z11) {
                            p447w1.H.a(semantics);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarG = S.O0.g(C2062f1.b(p447w1.v.b(iVarC, false, (p308oi.l) objA), 0.0f, C2236m.f20309a, 1), C2236m.f20310b, C2236m.f20311c);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            p446w0.S5.b(text, null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, xD, c6994qI, (i14 & 14) | ((i14 >> 9) & 896), 24576, 114682);
            c6994q = c6994qI;
            c6994q.Y(true);
            x11 = xD;
            aVar3 = aVar2;
            z12 = z11;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.k
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    long j11 = j10;
                    p507z1.X x12 = x11;
                    C2229l.a(text, onClick, aVar3, z12, j11, x12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
