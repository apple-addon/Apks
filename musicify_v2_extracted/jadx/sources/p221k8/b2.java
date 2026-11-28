package p221k8;

import Ba.J;
import F9.k;
import K.U;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.A;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import Sb.G1;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.f;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.q;
import p446w0.R1;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b2 implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f62318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2558y f62319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f62320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f62321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f62322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f62323f;

    public b2(String str, C2558y c2558y, int i10, a<Unit> aVar, String str2, String str3) {
        this.f62318a = str;
        this.f62319b = c2558y;
        this.f62320c = i10;
        this.f62321d = aVar;
        this.f62322e = str2;
        this.f62323f = str3;
    }

    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        A Card = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarF = O0.f(aVar, d2.f62343b);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, interfaceC6988n2, 48);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarF, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar, interfaceC6988n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n2, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n2, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, interfaceC6988n2);
            G1.a(C2062f1.n(aVar, d2.f62342a), this.f62318a, null, 1.0f, ((f) interfaceC6988n2.y(n.f17011f)).f35683h, false, p199j7.a.SPECIFIC_RECTANGLE.a(), this.f62319b, null, null, this.f62320c, null, interfaceC6988n2, 3078, 0, 2852);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            i iVarJ = O0.j(new C2100x0(1.0f, true), d2.f62344c, 0.0f, 0.0f, 0.0f, 14);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 48);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q2 = interfaceC6988n2.q();
            i iVarC2 = h.c(iVarJ, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar, interfaceC6988n2);
            k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n2);
            interfaceC6988n2.P(-1433807043);
            String str = this.f62322e;
            if (str != null) {
                S5.b(str, null, ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35716t.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
                interfaceC6988n2 = interfaceC6988n2;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1433797548);
            String str2 = this.f62323f;
            if (str2 != null) {
                InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
                S5.b(str2, null, ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35615B, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).w.d(interfaceC6988n2), interfaceC6988n3, 0, 0, 131066);
                interfaceC6988n2 = interfaceC6988n3;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
            i iVarN = C2062f1.n(aVar, d2.f62345d);
            interfaceC6988n2.P(401989609);
            a<Unit> aVar3 = this.f62321d;
            boolean zO = interfaceC6988n2.O(aVar3);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new J(aVar3, 9);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            R1.c(p411u1.f.b(R.drawable.button_icon_play, interfaceC6988n2, 54), O1.q.s(interfaceC6988n2, R.string.play_button), ExtensionsKt.b(U.c(iVarN, false, null, null, (a) objA, 15), "concert_set_list_play_button", interfaceC6988n2), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35667z, interfaceC6988n2, 0, 0);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
