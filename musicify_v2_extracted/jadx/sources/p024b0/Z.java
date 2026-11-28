package p024b0;

import H0.h;
import O0.i;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p035bb.a;
import p132g0.u;
import p153h0.m;
import p251m0.q;
import p308oi.p;
import p311p0.h0;
import p311p0.i0;
import p311p0.j0;
import p311p0.p0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z {
    public static final void a(final q qVar, final boolean z10, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        i iVarA;
        C6994q c6994qI = interfaceC6988n.i(-1442752422);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(qVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            c6994qI.P(-1299459355);
            if (z10) {
                c6994qI.P(-1299415211);
                boolean zC = c6994qI.C(qVar);
                Object objA = c6994qI.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new Y(qVar, null);
                    c6994qI.t(objA);
                }
                iVarA = p153h0.i.a((p) objA);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1298836224);
                c6994qI.Y(false);
                iVarA = i.a.f14365a;
            }
            u.b(iVarA, hVar, c6994qI, (i11 >> 3) & 112);
            c6994qI.Y(false);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: b0.W
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar2 = hVar;
                    Z.a(qVar, z10, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(p0 p0Var, h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(1533506138);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(p0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            c6994qI.P(-885604480);
            u.b(!p0Var.k() ? i.a.f14365a : m.a(p153h0.i.a(new h0(p0Var, null)), p0Var.f67681z, new i0(p0Var, null), new j0(p0Var, null), new a(p0Var, 5)), hVar, c6994qI, i11 & 112);
            c6994qI.Y(false);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new X(p0Var, hVar, i10);
        }
    }
}
