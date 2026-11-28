package com.apple.android.music.settings2.fragment;

import E1.M;
import F7.C1128g;
import J3.C1366x;
import K.C1565w;
import K.U;
import Nj.C1735z;
import O.W0;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import Sa.O;
import Sa.d0;
import V0.C2558y;
import V0.a0;
import Z2.C2762k;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import p024b0.C3026n0;
import p291o1.InterfaceC5563g;
import p446w0.C1;
import p446w0.C6529x3;
import p446w0.C6543z3;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.C7015c;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class AccountSettingsSubscriptionFragmentKt {
    public static final void a(String str, C1128g c1128g, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(921853477);
        int i11 = i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.C(c1128g) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            S5.b(str, O0.h(U.c(Kf.f.f(C2062f1.e(O0.i.a.f14365a, 1.0f), ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35684i), false, null, null, c1128g, 15), 0.0f, M.f(c6994qI, R.dimen.settings_list_item_vertical_padding), 1), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35623J, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35710n.d(c6994qI), c6994q, i11 & 14, 0, 130040);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2762k(i10, 1, str, c1128g);
        }
    }

    public static final void b(H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1820129264);
        if ((i10 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarB = C1565w.b(Kf.f.f(O0.i.a.f14365a, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35684i), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q, a0.f23213a);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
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
            hVar.invoke(S.B.f18549a, c6994qI, 54);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new W0(hVar, i10, 1);
        }
    }

    public static final void c(final O o10, final boolean z10, final p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z11;
        C6994q c6994qI = interfaceC6988n.i(-318279523);
        if (((i10 | (c6994qI.O(o10) ? 4 : 2) | (c6994qI.c(z10) ? 32 : 16) | (c6994qI.C(aVar) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVarG = O0.g(U.c(C2062f1.h(C2062f1.e(aVar2, 1.0f), M.f(c6994qI, R.dimen.preference_view_height), 0.0f, 2), false, null, null, aVar, 15), M.f(c6994qI, R.dimen.settings_list_item_horizontal_padding), M.f(c6994qI, R.dimen.settings_list_item_vertical_padding));
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(c2100x0, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            S5.b(o10.f19224b, null, E0.x.m(c6994qI).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E0.x.n(c6994qI).l.d(c6994qI), c6994qI, 0, 0, 131066);
            c6994qI = c6994qI;
            c6994qI.P(-2146313635);
            String str = o10.f19225c;
            if (str != null) {
                M.c(C2062f1.f(aVar2, M.f(c6994qI, R.dimen.smaller_margin_3)), c6994qI);
                p140g8.a aVar4 = E0.x.n(c6994qI).w;
                X xD = E0.x.n(c6994qI).w.d(c6994qI);
                c6994qI.P(-2146300966);
                Integer num = o10.f19226d;
                C2558y c2558y = num == null ? null : new C2558y(p411u1.a.a(c6994qI, num.intValue()));
                c6994qI.Y(false);
                c6994qI.P(-2146301764);
                long j10 = c2558y == null ? E0.x.m(c6994qI).f35614A : c2558y.f23313a;
                c6994qI.Y(false);
                S5.b(str, null, j10, 0L, null, null, null, 0L, null, null, aVar4.f58664b, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 129018);
                c6994qI = c6994qI;
                Unit unit = Unit.f62964a;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            c6994qI.P(-133491960);
            String str2 = o10.f19227e;
            if (str2 != null) {
                C6994q c6994q = c6994qI;
                S5.b(str2, O0.j(aVar2, M.f(c6994qI, R.dimen.padding_8), 0.0f, 0.0f, 0.0f, 14), E0.x.m(c6994qI).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E0.x.n(c6994qI).l.d(c6994qI), c6994q, 0, 0, 131064);
                c6994qI = c6994q;
                Unit unit2 = Unit.f62964a;
            }
            c6994qI.Y(false);
            c6994qI.P(-133480934);
            if (z10) {
                C6543z3.a(o10.f19228f, O0.j(aVar2, M.f(c6994qI, R.dimen.padding_8), 0.0f, 0.0f, 0.0f, 14), false, new C6529x3(E0.x.m(c6994qI).f35623J, E0.x.m(c6994qI).w, E0.x.m(c6994qI).w, E0.x.m(c6994qI).w), c6994qI, 48, 40);
                z11 = false;
            } else {
                z11 = false;
            }
            c6994qI.Y(z11);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(z10, aVar, i10) { // from class: com.apple.android.music.settings2.fragment.d

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f49540b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f49541c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    boolean z12 = this.f49540b;
                    p308oi.a aVar5 = this.f49541c;
                    AccountSettingsSubscriptionFragmentKt.c(this.f49539a, z12, aVar5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1773080018);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C1.a(O0.j(O0.i.a.f14365a, M.f(c6994qI, R.dimen.settings_list_item_horizontal_padding), 0.0f, 0.0f, 0.0f, 14), M.f(c6994qI, R.dimen.horizontal_divider_thickness), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35620G, c6994qI, 0, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4072c();
        }
    }

    public static final void e(C7015c c7015c, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-784978038);
        int i11 = i10 | (c6994qI.O(c7015c) ? 4 : 2);
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            S5.c(c7015c, O0.g(ExtensionsKt.b(O0.i.a.f14365a, "preference_summary", c6994qI), M.f(c6994qI, R.dimen.default_padding), M.f(c6994qI, R.dimen.padding_8)), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35614A, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35716t.d(c6994qI), c6994q, i11 & 14, 0, 262136);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3026n0(i10, 2, c7015c);
        }
    }

    public static final void f(final String str, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-17869556);
        if ((((c6994qI.O(str) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.l.f(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            kotlin.jvm.internal.l.f(upperCase, "toUpperCase(...)");
            c6994q = c6994qI;
            S5.b(upperCase, O0.g(ExtensionsKt.b(O0.i.a.f14365a, "preference_category_".concat(upperCase), c6994qI), M.f(c6994qI, R.dimen.default_padding), M.f(c6994qI, R.dimen.padding_8)), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35716t.d(c6994qI), c6994q, 0, 0, 131064);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, i10) { // from class: com.apple.android.music.settings2.fragment.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f49538a;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    AccountSettingsSubscriptionFragmentKt.f(this.f49538a, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void g(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-238038500);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            M.c(C2062f1.f(O0.i.a.f14365a, M.f(c6994qI, R.dimen.default_padding)), c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C1735z(i10);
        }
    }

    public static final void h(d0 d0Var, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(386221328);
        if (((i10 | (c6994qI.O(d0Var) ? 4 : 2)) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarG = O0.g(C2062f1.e(aVar, 1.0f), M.f(c6994qI, R.dimen.settings_list_item_horizontal_padding), M.f(c6994qI, R.dimen.settings_list_item_vertical_padding));
            boolean z10 = false;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-771440783);
            Iterator it = p042bi.n.P(new String[]{d0Var.f19273a, d0Var.f19274b}).iterator();
            while (it.hasNext()) {
                C6994q c6994q2 = c6994qI;
                S5.b((String) it.next(), null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI), c6994q2, 0, 0, 131066);
                z10 = z10;
                aVar = aVar;
                c6994qI = c6994q2;
            }
            O0.i.a aVar3 = aVar;
            c6994q = c6994qI;
            boolean z11 = z10;
            c6994q.Y(z11);
            c6994q.P(-771431293);
            for (String str : p042bi.n.P(new String[]{d0Var.f19275c, d0Var.f19276d})) {
                M.c(C2062f1.f(aVar3, M.f(c6994q, R.dimen.smaller_margin_3)), c6994q);
                C6994q c6994q3 = c6994q;
                S5.b(str, null, ((p036bc.a) c6994q.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994q.y(Rb.n.f17010e)).w.d(c6994q), c6994q3, 0, 0, 131066);
                c6994q = c6994q3;
            }
            c6994q.Y(z11);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4070a(d0Var, i10);
        }
    }
}
