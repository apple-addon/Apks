package S;

import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: S.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2076l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F.K<O0.c, InterfaceC5434a0> f18798a = c(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F.K<O0.c, InterfaceC5434a0> f18799b = c(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2082o f18800c = new C2082o(O0.c.a.f14339a, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f18801d = a.f18802a;

    /* JADX INFO: renamed from: S.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5434a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f18802a = new a();

        @Override // p252m1.InterfaceC5434a0
        public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends p252m1.Z> list, long j10) {
            return interfaceC5440d0.G0(O1.a.j(j10), O1.a.i(j10), p042bi.y.f36259a, new C2074k(0));
        }
    }

    public static final void a(final O0.i iVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-211209833);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c6994qI.s(i11 & 1, (i11 & 3) != 2)) {
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            p506z0.J0 j0T = c6994qI.T();
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(f18801d, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            c6994qI.Y(true);
        } else {
            c6994qI.I();
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: S.j
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    C2076l.a(iVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(m1.y0.a aVar, p252m1.y0 y0Var, p252m1.Z z10, O1.n nVar, int i10, int i11, O0.c cVar) {
        O0.e eVar;
        Object objD = z10.d();
        C2069i c2069i = objD instanceof C2069i ? (C2069i) objD : null;
        m1.y0.a.j(aVar, y0Var, ((c2069i == null || (eVar = c2069i.f18780L) == null) ? cVar : eVar).a((((long) y0Var.f65019a) << 32) | (((long) y0Var.f65020b) & 4294967295L), (((long) i10) << 32) | (((long) i11) & 4294967295L), nVar));
    }

    public static final F.K<O0.c, InterfaceC5434a0> c(boolean z10) {
        F.K<O0.c, InterfaceC5434a0> k10 = new F.K<>(9);
        O0.e eVar = O0.c.a.f14339a;
        k10.m(eVar, new C2082o(eVar, z10));
        O0.e eVar2 = O0.c.a.f14340b;
        k10.m(eVar2, new C2082o(eVar2, z10));
        O0.e eVar3 = O0.c.a.f14341c;
        k10.m(eVar3, new C2082o(eVar3, z10));
        O0.e eVar4 = O0.c.a.f14342d;
        k10.m(eVar4, new C2082o(eVar4, z10));
        O0.e eVar5 = O0.c.a.f14343e;
        k10.m(eVar5, new C2082o(eVar5, z10));
        O0.e eVar6 = O0.c.a.f14344f;
        k10.m(eVar6, new C2082o(eVar6, z10));
        O0.e eVar7 = O0.c.a.f14345g;
        k10.m(eVar7, new C2082o(eVar7, z10));
        O0.e eVar8 = O0.c.a.f14346h;
        k10.m(eVar8, new C2082o(eVar8, z10));
        O0.e eVar9 = O0.c.a.f14347i;
        k10.m(eVar9, new C2082o(eVar9, z10));
        return k10;
    }

    public static final InterfaceC5434a0 d(O0.c cVar, boolean z10) {
        InterfaceC5434a0 interfaceC5434a0D = (z10 ? f18798a : f18799b).d(cVar);
        return interfaceC5434a0D == null ? new C2082o(cVar, z10) : interfaceC5434a0D;
    }
}
