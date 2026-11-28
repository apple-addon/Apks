package p493y7;

import D7.n;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import S.C2047a1;
import S.C2057e;
import S.C2100x0;
import S.D1;
import S.O0;
import S.Y0;
import Sb.B5;
import Sb.C2332z5;
import Sb.W5;
import Sb.X5;
import Sb.Z1;
import T.a;
import com.apple.android.music.utils.C4144d0;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.s;
import p252m1.O;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f84889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2332z5 f84890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f84891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5 f84892d;

    public B(n nVar, C2332z5 c2332z5, boolean z10, B5 b10) {
        this.f84889a = nVar;
        this.f84890b = c2332z5;
        this.f84891c = z10;
        this.f84892d = b10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i.a aVar = i.a.f14365a;
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14348j, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(aVar, interfaceC6988n2);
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
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            interfaceC6988n2.P(-1720701045);
            n nVar = this.f84889a;
            boolean z10 = nVar.f2717g;
            C2332z5 c2332z5 = this.f84890b;
            boolean z11 = this.f84891c;
            if (z10) {
                i iVarJ = O0.j(new D1(ExtensionsKt.f51081a), 0.0f, 0.0f, G.f84921p, 0.0f, 11);
                l.g(iVarJ, "<this>");
                Z1.a(O.a(iVarJ, new C4144d0()), c2332z5.f20612b.a(z11), 0.0f, interfaceC6988n2, 0);
            }
            interfaceC6988n2.J();
            if (1.0f <= 0.0d) {
                a.a("invalid weight; must be greater than zero");
            }
            i iVarD1 = new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true).d1(new D1(ExtensionsKt.f51081a));
            i iVarB = ExtensionsKt.b(aVar, "com.apple.android.music:id/title", interfaceC6988n2);
            long jA = c2332z5.f20611a.a(z11);
            B5 b10 = this.f84892d;
            X5 x10 = new X5(nVar.f2713c, jA, b10.c(), b10.e());
            s sVar = c2332z5.f20612b;
            String str = nVar.f2714d;
            W5.e(iVarD1, iVarB, b10, x10, str != null ? new X5(str, sVar.a(z11), b10.b(), b10.d()) : null, null, c2332z5.f20614d.a(z11), nVar.f2718h, interfaceC6988n2, 0, 0);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
