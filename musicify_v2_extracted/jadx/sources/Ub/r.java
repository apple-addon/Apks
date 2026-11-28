package Ub;

import I.B0;
import K.C1565w;
import K.E;
import S.C2062f1;
import S.C2076l;
import S.O0;
import kotlin.Unit;
import p242la.C5370r0;
import p242la.F1;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r {
    public static final void a(O0.i iVar, final C5370r0 c5370r0, O0.e eVar, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        float f10 = F1.f63542a;
        float f11 = F1.f63543b;
        float f12 = F1.f63544c;
        C6994q c6994qI = interfaceC6988n.i(-1648109034);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        }
        if (((i12 | (c6994qI.O(c5370r0) ? 32 : 16) | 196608) & 599187) == 599186 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i13 != 0) {
                iVar = O0.i.a.f14365a;
            }
            eVar = O0.c.a.f14343e;
            p003a0.g gVarA = p003a0.h.a(f12);
            O0.i iVarH = O0.h(E.a(c5370r0.f64147d, c5370r0.f64146c, C1565w.b(Kf.f.f(C2062f1.h(C2062f1.x(iVar, 3), f10, 0.0f, 2), gVarA), c5370r0.f64145b, gVarA), gVarA), f11, 0.0f, 2);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            B0.g(6, hVar, c6994qI, true);
        }
        final O0.i iVar2 = iVar;
        final O0.e eVar2 = eVar;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(iVar2, c5370r0, eVar2, hVar, i10, i11) { // from class: Ub.q

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ O0.i f22614a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C5370r0 f22615b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ O0.e f22616c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ H0.h f22617d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f22618e;

                {
                    float f13 = F1.f63542a;
                    float f14 = F1.f63542a;
                    float f15 = F1.f63542a;
                    this.f22618e = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1600897);
                    C5370r0 c5370r1 = this.f22615b;
                    float f13 = F1.f63542a;
                    float f14 = F1.f63542a;
                    float f15 = F1.f63542a;
                    r.a(this.f22614a, c5370r1, this.f22616c, this.f22617d, interfaceC6988n2, iM, this.f22618e);
                    return Unit.f62964a;
                }
            };
        }
    }
}
