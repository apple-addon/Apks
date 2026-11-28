package p263mc;

import E1.M;
import K.C1565w;
import Kf.f;
import O.T0;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import Sb.C2273r2;
import V0.a0;
import V0.f0;
import Z2.C2744b;
import com.apple.android.music.R;
import com.apple.android.music.settings2.model.b;
import com.google.android.exoplayer2.C;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p036bc.g;
import p042bi.o;
import p202ja.E0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.C1;
import p446w0.R1;
import p446w0.S5;
import p447w1.C6557l;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L {
    public static final void a(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-2092680422);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            float f10 = M.f(c6994qI, R.dimen.horizontal_divider_thickness);
            i.a aVar = i.a.f14365a;
            i iVarF = C2062f1.f(aVar, f10);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarF, c6994qI);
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
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            E1 e10 = n.f17009d;
            C1.a(null, f10, ((a) c6994qI.y(e10)).f35659q, c6994qI, 0, 1);
            C1.a(O0.j(aVar, M.f(c6994qI, R.dimen.settings_list_item_horizontal_padding), 0.0f, 0.0f, 0.0f, 14), f10, ((a) c6994qI.y(e10)).f35620G, c6994qI, 0, 0);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2744b(i10);
        }
    }

    public static final void b(List items, E0 preferencesManager, i iVar, InterfaceC6988n interfaceC6988n, int i10) {
        l.g(items, "items");
        l.g(preferencesManager, "preferencesManager");
        C6994q c6994qI = interfaceC6988n.i(-286197430);
        int i11 = (c6994qI.C(items) ? 4 : 2) | i10 | (c6994qI.C(preferencesManager) ? 32 : 16) | 3456;
        if ((i11 & 1171) != 1170 || !c6994qI.j()) {
            iVar = i.a.f14365a;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(79159157);
            Iterator it = items.iterator();
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    c6994qI.Y(false);
                    c6994qI.Y(true);
                    break;
                }
                Object next = it.next();
                int i13 = i12 + 1;
                if (i12 < 0) {
                    o.z();
                    throw null;
                }
                b.AbstractC0601b abstractC0601b = (b.AbstractC0601b) next;
                boolean z10 = i12 == o.s(items);
                C2273r2.a(abstractC0601b, null, preferencesManager, C1565w.b(f.f(iVar, d(i12 == 0, z10, c6994qI)), ((a) c6994qI.y(n.f17009d)).f35659q, a0.f23213a), c6994qI, 48 | ((i11 << 3) & 896), 0);
                c6994qI.P(79174926);
                if (!z10 && abstractC0601b.b()) {
                    a(c6994qI, 0);
                }
                c6994qI.Y(false);
                i12 = i13;
            }
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new T0(items, preferencesManager, iVar, i10);
        }
    }

    public static final void c(final int i10, final i iVar, final String title, final p308oi.a onClick, InterfaceC6988n interfaceC6988n, final boolean z10) {
        C6994q c6994q;
        l.g(title, "title");
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(1614700063);
        int i11 = i10 | (c6994qI.O(title) ? 4 : 2) | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.C(onClick) ? 256 : 128) | (c6994qI.O(iVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            i iVarH = O0.h(Z.c.b(C2062f1.h(C2062f1.e(iVar, 1.0f), M.f(c6994qI, R.dimen.preference_view_height), 0.0f, 2), z10, false, new C6557l(3), onClick, 10), M.f(c6994qI, R.dimen.settings_list_item_horizontal_padding), 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            X xD = ((g) c6994qI.y(n.f17010e)).l.d(c6994qI);
            E1 e10 = n.f17009d;
            S5.b(title, c2100x0, ((a) c6994qI.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, i11 & 14, 0, 131064);
            c6994q = c6994qI;
            c6994q.P(-1196514139);
            if (z10) {
                R1.b(p411u1.c.a(R.drawable.ic_checkmark, c6994q, 6), null, null, ((a) c6994q.y(e10)).f35623J, c6994q, 56, 4);
            }
            c6994q.Y(false);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, iVar, title, onClick, z10) { // from class: mc.K

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f65259a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f65260b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f65261c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ i f65262d;

                {
                    this.f65259a = title;
                    this.f65260b = z10;
                    this.f65261c = onClick;
                    this.f65262d = iVar;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p308oi.a aVar2 = this.f65261c;
                    L.c(iM, this.f65262d, this.f65259a, aVar2, (InterfaceC6988n) obj, this.f65260b);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final f0 d(boolean z10, boolean z11, InterfaceC6988n interfaceC6988n) {
        f0 f0VarB;
        interfaceC6988n.P(937247412);
        float f10 = M.f(interfaceC6988n, R.dimen.corner_radius_xl);
        if (z10 && z11) {
            f0VarB = p003a0.h.a(f10);
        } else if (z10) {
            f0VarB = p003a0.h.b(f10, f10, 0.0f, 0.0f, 12);
        } else {
            f0VarB = z11 ? p003a0.h.b(0.0f, 0.0f, f10, f10, 3) : a0.f23213a;
        }
        interfaceC6988n.J();
        return f0VarB;
    }
}
