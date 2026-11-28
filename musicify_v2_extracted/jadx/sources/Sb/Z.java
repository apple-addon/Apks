package Sb;

import C3.C0993k;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p331q0.C5775o;
import p331q0.C5777p;
import p331q0.C5780q0;
import p331q0.C5781r0;
import p331q0.C5792x;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f19988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f19990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O0.i f19991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Boolean, Unit> f19992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f19993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ H0.h f19994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f19995h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f19996j;

    public Z(boolean z10, boolean z11, boolean z12, O0.i iVar, p308oi.l lVar, H0.h hVar, H0.h hVar2, String str, String str2) {
        this.f19988a = z10;
        this.f19989b = z11;
        this.f19990c = z12;
        this.f19991d = iVar;
        this.f19992e = lVar;
        this.f19993f = hVar;
        this.f19994g = hVar2;
        this.f19995h = str;
        this.f19996j = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        int i10 = 0;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-838770097);
            boolean z10 = this.f19988a;
            boolean zC = interfaceC6988n2.c(z10);
            boolean z11 = this.f19989b;
            boolean zC2 = zC | interfaceC6988n2.c(z11);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC2 || objA == c0912a) {
                if (!z10) {
                    z11 = false;
                }
                objA = C4.f.h(Boolean.valueOf(z11));
                interfaceC6988n2.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            interfaceC6988n2.J();
            final String strB = ((Boolean) interfaceC7000t0.getValue()).booleanValue() ? C0993k.b(interfaceC6988n2, -231908835, R.string.selected, interfaceC6988n2) : C0993k.b(interfaceC6988n2, -231833381, R.string.unselected, interfaceC6988n2);
            final boolean z12 = this.f19990c;
            boolean z13 = z12 && z10;
            interfaceC6988n2.P(-838705757);
            interfaceC6988n2.P(-838729609);
            float f10 = 1.0f;
            O0.i iVarE = C2062f1.e(this.f19991d, 1.0f);
            interfaceC6988n2.P(-838744277);
            if (!z12) {
                long j10 = ((C2558y) interfaceC6988n2.y(C5792x.f69329a)).f23313a;
                if (((C5775o) interfaceC6988n2.y(C5777p.f69253a)).d()) {
                    F3.m.D(j10);
                } else {
                    F3.m.D(j10);
                }
                f10 = 0.38f;
            }
            interfaceC6988n2.J();
            O0.i iVarH = C2062f1.h(C2062f1.v(R6.b.d(iVarE, f10), null, 3), E1.M.f(interfaceC6988n2, R.dimen.preference_view_height), 0.0f, 2);
            interfaceC6988n2.P(-838728821);
            if (z13) {
                interfaceC6988n2.P(326638373);
                Object objA2 = interfaceC6988n2.A();
                if (objA2 == c0912a) {
                    objA2 = H4.b.b(interfaceC6988n2);
                }
                Q.k kVar = (Q.k) objA2;
                interfaceC6988n2.J();
                C5781r0 c5781r0A = C5780q0.a();
                interfaceC6988n2.P(326642231);
                boolean zO = interfaceC6988n2.O(interfaceC7000t0);
                p308oi.l<Boolean, Unit> lVar = this.f19992e;
                boolean zO2 = zO | interfaceC6988n2.O(lVar);
                Object objA3 = interfaceC6988n2.A();
                if (zO2 || objA3 == c0912a) {
                    objA3 = new X(lVar, i10, interfaceC7000t0);
                    interfaceC6988n2.t(objA3);
                }
                interfaceC6988n2.J();
                iVarH = K.U.b(iVarH, kVar, c5781r0A, false, null, (p308oi.a) objA3, 28);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.J();
            O0.i iVarG = S.O0.g(iVarH, E1.M.f(interfaceC6988n2, R.dimen.settings_list_item_horizontal_padding), E1.M.f(interfaceC6988n2, R.dimen.settings_list_item_vertical_padding));
            interfaceC6988n2.P(-838697002);
            if (z10) {
                interfaceC6988n2.P(326671322);
                boolean zO3 = interfaceC6988n2.O(strB) | interfaceC6988n2.c(z12);
                Object objA4 = interfaceC6988n2.A();
                if (zO3 || objA4 == c0912a) {
                    objA4 = new p308oi.l() { // from class: Sb.Y
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            p447w1.L semantics = (p447w1.L) obj;
                            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                            p447w1.H.n(semantics, 1);
                            p447w1.H.p(strB, semantics);
                            if (!z12) {
                                p447w1.H.a(semantics);
                            }
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA4);
                }
                interfaceC6988n2.J();
                iVarG = p447w1.v.b(iVarG, true, (p308oi.l) objA4);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.J();
            O0.i iVarB = ExtensionsKt.b(iVarG, "basic_preference", interfaceC6988n2);
            C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14349k, interfaceC6988n2, 48);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarB, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(c2047a1A, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0Q, eVar, interfaceC6988n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(interfaceC6988n2, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(interfaceC6988n2, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC, dVar, interfaceC6988n2);
            interfaceC6988n2.P(326685578);
            O0.i.a aVar2 = O0.i.a.f14365a;
            H0.h hVar = this.f19993f;
            if (hVar != null) {
                hVar.invoke(interfaceC6988n2, 0);
                E1.M.c(C2062f1.s(aVar2, E1.M.f(interfaceC6988n2, R.dimen.default_padding)), interfaceC6988n2);
            }
            interfaceC6988n2.J();
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q2 = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(c2100x0, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            p506z0.H1.c(c2103zA, cVar, interfaceC6988n2);
            p506z0.H1.c(j0Q2, eVar, interfaceC6988n2);
            F9.k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            p506z0.H1.c(iVarC2, dVar, interfaceC6988n2);
            p506z0.E1 e10 = Rb.n.f17010e;
            p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(e10)).l.d(interfaceC6988n2);
            p506z0.E1 e11 = Rb.n.f17009d;
            p446w0.S5.b(this.f19995h, null, ((p036bc.a) interfaceC6988n2.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 131066);
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            interfaceC6988n3.P(-868820999);
            String str = this.f19996j;
            if (str != null) {
                E1.M.c(C2062f1.f(aVar2, E1.M.f(interfaceC6988n3, R.dimen.smaller_margin_4)), interfaceC6988n3);
                p446w0.S5.b(str, null, ((p036bc.a) interfaceC6988n3.y(e11)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n3.y(e10)).w.d(interfaceC6988n3), interfaceC6988n3, 0, 0, 131066);
                interfaceC6988n3 = interfaceC6988n3;
                Unit unit = Unit.f62964a;
            }
            interfaceC6988n3.J();
            interfaceC6988n3.u();
            interfaceC6988n3.P(326714678);
            H0.h hVar2 = this.f19994g;
            if (hVar2 != null) {
                E1.M.c(C2062f1.s(aVar2, E1.M.f(interfaceC6988n3, R.dimen.default_padding)), interfaceC6988n3);
                hVar2.invoke(interfaceC6988n3, 0);
            }
            interfaceC6988n3.J();
            interfaceC6988n3.P(326721106);
            if (z10) {
                E1.M.c(C2062f1.s(aVar2, C2160b0.f20045a), interfaceC6988n3);
                I0.a(C2062f1.c(aVar2, 1.0f), ((Boolean) interfaceC7000t0.getValue()).booleanValue(), 0, 0, interfaceC6988n3, 6);
            }
            InterfaceC6988n interfaceC6988n4 = interfaceC6988n3;
            interfaceC6988n4.J();
            interfaceC6988n4.u();
        }
        return Unit.f62964a;
    }
}
