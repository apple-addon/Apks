package Sb;

import S.C2062f1;
import com.apple.android.music.common.views.DancingProgressBar;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M0 {
    public static final void a(final long j10, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(751196849);
        int i11 = (c6994qI.f(j10) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarN = C2062f1.n(O0.i.a.f14365a, J0.f19583a);
            c6994qI.P(-431721374);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new Q7.b(2);
                c6994qI.t(objA);
            }
            p308oi.l lVar = (p308oi.l) objA;
            Object objD = J3.C.d(-431714255, c6994qI, false);
            if (objD == c0912a) {
                objD = new Sa.T(1);
                c6994qI.t(objD);
            }
            p308oi.l lVar2 = (p308oi.l) objD;
            c6994qI.Y(false);
            c6994qI.P(-431719324);
            boolean z10 = (i11 & 14) == 4;
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: Sb.K0
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        DancingProgressBar view = (DancingProgressBar) obj;
                        kotlin.jvm.internal.l.g(view, "view");
                        view.setBarColor(F3.m.L(j10));
                        if (!view.f42264j) {
                            view.b();
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            R1.e.a(lVar, iVarN, null, lVar2, (p308oi.l) objA2, c6994qI, 3126, 4);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(j10, i10) { // from class: Sb.L0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ long f19610a;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    M0.a(this.f19610a, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
