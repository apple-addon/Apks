package Sb;

import K.C1565w;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2100x0;
import V0.C2558y;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.C6503t5;
import p447w1.C6557l;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Q4 {
    public static final void a(final O0.i modifier, final String str, final boolean z10, final p308oi.l onSwitchUpdated, InterfaceC6988n interfaceC6988n, final int i10) {
        kotlin.jvm.internal.l.g(modifier, "modifier");
        kotlin.jvm.internal.l.g(onSwitchUpdated, "onSwitchUpdated");
        C6994q c6994qI = interfaceC6988n.i(1984867233);
        if (((i10 | (c6994qI.O(modifier) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.c(z10) ? 256 : 128) | (c6994qI.C(onSwitchUpdated) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024)) & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            kotlin.jvm.internal.B b10 = new kotlin.jvm.internal.B();
            b10.f62965a = z10;
            float f10 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35822g;
            O0.i iVarJ = S.O0.j(modifier, 0.0f, f10, 0.0f, 0.0f, 13);
            c6994qI.P(1325518460);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new O4(0);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarF = C2062f1.f(Z.g.b(p447w1.v.b(iVarJ, true, (p308oi.l) objA), b10.f62965a, new C6557l(2), new K.H(b10, 1, onSwitchUpdated)), 60);
            p506z0.E1 e10 = Rb.n.f17009d;
            O0.i iVarB = C1565w.b(iVarF, C2558y.b(((p036bc.a) c6994qI.y(e10)).l, 0.08f), p003a0.h.a(f10));
            C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14348j, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            String str2 = str == null ? "" : str;
            long j10 = ((p036bc.a) c6994qI.y(e10)).l;
            p507z1.X xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            p446w0.S5.b(str2, S.O0.h(C2062f1.e(new C2100x0(1.0f, false), 1.0f), f10, 0.0f, 2).d1(new S.r1()), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 131064);
            c6994qI = c6994qI;
            C6503t5.a(b10.f62965a, null, S.O0.h(new S.r1(), f10, 0.0f, 2), false, null, c6994qI, 48, 120);
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, z10, onSwitchUpdated, i10) { // from class: Sb.P4

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f19697b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f19698c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f19699d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    boolean z11 = this.f19698c;
                    p308oi.l lVar = this.f19699d;
                    Q4.a(this.f19696a, this.f19697b, z11, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
