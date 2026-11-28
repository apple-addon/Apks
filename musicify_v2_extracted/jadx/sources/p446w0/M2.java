package p446w0;

import F9.f;
import H0.h;
import I.C1231c;
import I.C1255o;
import Nj.G;
import Nj.K;
import O0.c;
import O0.i;
import S.B;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.t1;
import S.y1;
import Sb.C2263p5;
import V0.L;
import com.apple.android.music.R;
import kotlin.Unit;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M2 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, t1> f78374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f78375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C6461n4 f78376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f78377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f78378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f78379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ G f78380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f78381h;

    public M2(p pVar, C1231c c1231c, C6461n4 c6461n4, p pVar2, h hVar, a aVar, G g10, boolean z10) {
        this.f78374a = pVar;
        this.f78375b = c1231c;
        this.f78376c = c6461n4;
        this.f78377d = pVar2;
        this.f78378e = hVar;
        this.f78379f = aVar;
        this.f78380g = g10;
        this.f78381h = z10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            i iVarC = y1.c(C2062f1.e(i.a.f14365a, 1.0f), this.f78374a.invoke(interfaceC6988n2, 0));
            C1231c<Float, C1255o> c1231c = this.f78375b;
            boolean zC = interfaceC6988n2.C(c1231c);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new C2263p5(c1231c, 8);
                interfaceC6988n2.t(objA);
            }
            i iVarA = L.a(iVarC, (l) objA);
            C6461n4 c6461n4 = this.f78376c;
            i iVarA2 = L.a(iVarA, new p035bb.a(c6461n4, 6));
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            i iVarC2 = O0.h.c(iVarA2, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                f.d(iK, interfaceC6988n2, iK, bVar);
            }
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            B b10 = B.f18549a;
            p<InterfaceC6988n, Integer, Unit> pVar = this.f78377d;
            if (pVar != null) {
                interfaceC6988n2.P(1352934765);
                C6440k4.a(H0.i.c(2000500644, true, new L2(c6461n4, this.f78379f, this.f78380g, this.f78381h, B3.h.l(interfaceC6988n2, R.string.m3c_bottom_sheet_dismiss_description), B3.h.l(interfaceC6988n2, R.string.m3c_bottom_sheet_expand_description), B3.h.l(interfaceC6988n2, R.string.m3c_bottom_sheet_collapse_description), pVar), interfaceC6988n2), interfaceC6988n2, 54);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(1356009965);
                interfaceC6988n2.J();
            }
            this.f78378e.invoke(b10, interfaceC6988n2, 6);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
