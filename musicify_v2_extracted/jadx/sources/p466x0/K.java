package p466x0;

import Ba.d0;
import C4.f;
import Ck.W;
import F9.b;
import H0.h;
import I.B0;
import Nj.G;
import O0.c;
import O0.i;
import O1.q;
import S.C2076l;
import S1.C2116k;
import S1.T;
import T0.C2337e;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.K0;
import com.apple.mediaservices.amsuikit.pageview.sheets.C4288h;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p133g1.e;
import p173i1.M;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p446w0.d6;
import p446w0.i6;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {
    public static final void a(final d6 d6Var, final h hVar, final i6 i6Var, final h hVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        InterfaceC7000t0 interfaceC7000t0;
        boolean z10;
        i.a aVar = i.a.f14365a;
        C6994q c6994qI = interfaceC6988n.i(-1221877520);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(d6Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= (i10 & 512) == 0 ? c6994qI.O(i6Var) : c6994qI.C(i6Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(aVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(null) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i11 |= c6994qI.c(false) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.c(true) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.c(false) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c6994qI.C(hVar2) ? 67108864 : 33554432;
        }
        int i12 = i11;
        if (c6994qI.s(i12 & 1, (38347923 & i12) != 38347922)) {
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                S s10 = V.f85954a;
                objA = B0.f(c6994qI.p(), c6994qI);
            }
            G g10 = (G) objA;
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = f.h(Boolean.FALSE);
                c6994qI.t(objA2);
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA2;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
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
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            if (i6Var.b()) {
                c6994qI.P(-1891243071);
                interfaceC7000t0 = interfaceC7000t1;
                b(d6Var, i6Var, g10, false, interfaceC7000t0, hVar, c6994qI, (i12 & 14) | 196608 | ((i12 >> 3) & 112) | ((i12 >> 6) & 896) | ((i12 << 15) & 3670016));
                z10 = false;
                c6994qI.Y(false);
            } else {
                interfaceC7000t0 = interfaceC7000t1;
                z10 = false;
                c6994qI.P(-1890863476);
                c6994qI.Y(false);
            }
            c(i6Var, interfaceC7000t0, hVar2, c6994qI, ((i12 >> 18) & 14) | BR.showDescription | ((i12 >> 3) & 112) | ((i12 >> 12) & 7168) | (57344 & (i12 << 3)) | ((i12 >> 9) & 458752));
            c6994qI.Y(true);
            boolean z11 = ((i12 & 896) == 256 || ((i12 & 512) != 0 && c6994qI.C(i6Var))) ? true : z10;
            Object objA3 = c6994qI.A();
            if (z11 || objA3 == c0912a) {
                objA3 = new W(i6Var, 8);
                c6994qI.t(objA3);
            }
            V.c(i6Var, (p308oi.l) objA3, c6994qI);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: x0.A
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar3 = hVar;
                    h hVar4 = hVar2;
                    K.a(d6Var, hVar3, i6Var, hVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(d6 d6Var, final i6 i6Var, final G g10, final boolean z10, final InterfaceC7000t0 interfaceC7000t0, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        d6 d6Var2;
        C6994q c6994qI = interfaceC6988n.i(-1413720282);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(d6Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c6994qI.O(i6Var) : c6994qI.C(i6Var) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(null) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(g10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.c(z10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.O(interfaceC7000t0) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(hVar) ? 1048576 : 524288;
        }
        if (c6994qI.s(i11 & 1, (599187 & i11) != 599186)) {
            String strS = q.s(c6994qI, R.string.tooltip_description);
            boolean zC = ((i11 & 112) == 32 || ((i11 & 64) != 0 && c6994qI.C(i6Var))) | ((i11 & 896) == 256) | c6994qI.C(g10) | ((458752 & i11) == 131072);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new K0(i6Var, g10, interfaceC7000t0, 2);
                c6994qI.t(objA);
            }
            d6Var2 = d6Var;
            C2116k.a(d6Var2, (a) objA, new T(z10, 14), H0.i.c(-1287705660, true, new E(strS, hVar), c6994qI), c6994qI, (i11 & 14) | 3072, 0);
        } else {
            d6Var2 = d6Var;
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final d6 d6Var3 = d6Var2;
            s0A0.f85921d = new p() { // from class: x0.B
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar2 = hVar;
                    K.b(d6Var3, i6Var, g10, z10, interfaceC7000t0, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(i6 i6Var, InterfaceC7000t0 interfaceC7000t0, h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        i.a aVar = i.a.f14365a;
        C6994q c6994qI = interfaceC6988n.i(1873232064);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.c(true) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c6994qI.O(i6Var) : c6994qI.C(i6Var) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(interfaceC7000t0) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.c(false) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(aVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(hVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if (c6994qI.s(i11 & 1, (74899 & i11) != 74898)) {
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                S s10 = V.f85954a;
                objA = B0.f(c6994qI.p(), c6994qI);
            }
            G g10 = (G) objA;
            i iVarB = e.b(C2337e.a(M.b(M.b(aVar, i6Var, new G(i6Var)), i6Var, new H(i6Var)).d1(new k0(new C6756z(q.s(c6994qI, R.string.tooltip_label), g10, i6Var))), new d0(g10, 6, i6Var)), new J(i6Var, interfaceC7000t0));
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            B0.g((i11 >> 15) & 14, hVar, c6994qI, true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4288h(i6Var, interfaceC7000t0, hVar, i10);
        }
    }
}
