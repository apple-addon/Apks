package Sb;

import H.C1182p0;
import I.C1250l0;
import I.C1251m;
import S.C2076l;
import com.apple.android.music.R;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I0 {
    public static final void a(O0.i iVar, final boolean z10, int i10, int i11, InterfaceC6988n interfaceC6988n, final int i12) {
        O0.i iVar2;
        final int i13;
        final int i14;
        C6994q c6994qI = interfaceC6988n.i(-2052096621);
        int i15 = i12 | (c6994qI.c(z10) ? 32 : 16) | 3456;
        if ((i15 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
            i13 = i10;
            i14 = i11;
        } else {
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            iVar2 = iVar;
            O0.i iVarC = O0.h.c(iVar2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            p446w0.R1.c(p411u1.f.b(R.drawable.ic_unchecked_17, c6994qI, 54), null, null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35616C, c6994qI, 48, 4);
            H.N0 n0B = C1182p0.d(13).b(C1182p0.e(null, 3));
            O0.e eVar = O0.c.a.f14343e;
            long j10 = 1;
            C1250l0 c1250l0E = C1251m.e(0.0f, 400.0f, new O1.l((j10 & 4294967295L) | (j10 << 32)), 1);
            if ((13 & 2) != 0) {
                eVar = O0.c.a.f14347i;
            }
            H.S.d(z10, null, n0B, C1182p0.j(c1250l0E, eVar, H.E0.f5601a).b(C1182p0.f(null, 3)), null, H0.i.c(-288103435, true, new H0(), c6994qI), c6994qI, ((i15 >> 3) & 14) | 200064, 18);
            c6994qI = c6994qI;
            c6994qI.Y(true);
            i13 = R.drawable.ic_checked_17;
            i14 = R.drawable.ic_unchecked_17;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final O0.i iVar3 = iVar2;
            s0A0.f85921d = new p308oi.p(z10, i13, i14, i12) { // from class: Sb.G0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f19493b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f19494c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f19495d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(7);
                    int i16 = this.f19494c;
                    int i17 = this.f19495d;
                    I0.a(this.f19492a, this.f19493b, i16, i17, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
