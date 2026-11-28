package Sb;

import O.C1744d;
import S.C2076l;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p446w0.C6476p5;
import p446w0.C6483q5;
import p446w0.C6503t5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M4 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f19639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Boolean, Unit> f19640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f19641c;

    public M4(p308oi.l lVar, boolean z10, boolean z11) {
        this.f19639a = z10;
        this.f19640b = lVar;
        this.f19641c = z11;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarJ = S.O0.j(aVar, E1.M.f(interfaceC6988n2, R.dimen.padding_8), 0.0f, 0.0f, 0.0f, 14);
            interfaceC6988n2.P(53369662);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new C1744d(3);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarB = p447w1.v.b(iVarJ, false, (p308oi.l) objA);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarB, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            O0.i iVarB2 = ExtensionsKt.b(aVar, "preference_switch", interfaceC6988n2);
            interfaceC6988n2.P(961475643);
            Object objA2 = interfaceC6988n2.A();
            if (objA2 == c0912a) {
                objA2 = new K.D(2);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            O0.i iVarB3 = p447w1.v.b(iVarB2, false, (p308oi.l) objA2);
            long j10 = C2558y.f23307e;
            p506z0.E1 e10 = Rb.n.f17009d;
            C6476p5 c6476p5A = C6483q5.a(j10, ((p036bc.a) interfaceC6988n2.y(e10)).f35623J, j10, ((p036bc.a) interfaceC6988n2.y(e10)).w, C2558y.f23310h, interfaceC6988n2, 65420);
            interfaceC6988n2.P(961480109);
            p308oi.l<Boolean, Unit> lVar = this.f19640b;
            boolean zO = interfaceC6988n2.O(lVar);
            Object objA3 = interfaceC6988n2.A();
            if (zO || objA3 == c0912a) {
                objA3 = new K.F(lVar, 1);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            C6503t5.a(this.f19639a, (p308oi.l) objA3, iVarB3, this.f19641c, c6476p5A, interfaceC6988n2, 0, 72);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
