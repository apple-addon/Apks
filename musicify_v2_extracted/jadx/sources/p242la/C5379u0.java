package p242la;

import E1.M;
import K.A0;
import Nj.K;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.Y0;
import V0.r;
import com.apple.android.music.R;
import kotlin.Unit;
import p036bc.g;
import p252m1.InterfaceC5453k;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: la.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5379u0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f64185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f64186b;

    public C5379u0(long j10, String str) {
        this.f64185a = j10;
        this.f64186b = str;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            e.b bVar = c.a.f14349k;
            i.a aVar = i.a.f14365a;
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, bVar, interfaceC6988n2, 48);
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
            Z0.c cVarA = p411u1.c.a(R.drawable.concerts_badge_ticket, interfaceC6988n2, 6);
            InterfaceC5453k.a.e eVar = InterfaceC5453k.a.f64980b;
            long j10 = this.f64185a;
            A0.a(cVarA, null, null, null, eVar, 0.0f, new r(j10, 5), interfaceC6988n2, 24632, 44);
            M.c(C2062f1.s(aVar, F1.f63545d), interfaceC6988n2);
            S5.b(this.f64186b, null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35697J.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
