package Vb;

import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import com.apple.android.music.R;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.C1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G {
    public static final void a(O0.i.a aVar, final String str, final boolean z10, final p308oi.a onLinkClicked, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z11;
        final O0.i.a aVar2;
        kotlin.jvm.internal.l.g(onLinkClicked, "onLinkClicked");
        C6994q c6994qI = interfaceC6988n.i(981480772);
        int i11 = i10 | 6 | (c6994qI.O(str) ? 32 : 16) | (c6994qI.c(z10) ? 256 : 128) | (c6994qI.C(onLinkClicked) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            O0.i.a aVar3 = O0.i.a.f14365a;
            O0.i iVarH = C2062f1.h(C2062f1.e(aVar3, 1.0f), H.f23761a, 0.0f, 2);
            c6994qI.P(706433558);
            boolean z12 = (i11 & 7168) == 2048;
            Object objA = c6994qI.A();
            if (z12 || objA == InterfaceC6988n.a.f86081a) {
                objA = new F5.j(onLinkClicked, 2);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarC = K.U.c(iVarH, false, null, null, (p308oi.a) objA, 15);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(2125295037);
            if (z10) {
                z11 = true;
                C1.a(null, E1.M.f(c6994qI, R.dimen.line_divider_stroke), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35622I, c6994qI, 0, 1);
            } else {
                z11 = true;
            }
            c6994qI.Y(false);
            float f10 = H.f23762b;
            S5.b(str, O0.j(aVar3, 0.0f, f10, H.f23763c, f10, 1), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI), c6994qI, (i11 >> 3) & 14, 0, 131064);
            c6994qI = c6994qI;
            c6994qI.Y(z11);
            aVar2 = aVar3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, z10, onLinkClicked, i10) { // from class: Vb.F

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f23757b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f23758c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f23759d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    String str2 = this.f23757b;
                    boolean z13 = this.f23758c;
                    p308oi.a aVar5 = this.f23759d;
                    G.a(this.f23756a, str2, z13, aVar5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
