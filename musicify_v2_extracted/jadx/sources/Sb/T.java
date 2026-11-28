package Sb;

import S.C2057e;
import S.C2099x;
import S.C2103z;
import V0.C2558y;
import com.apple.android.music.utils.C4140b0;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p252m1.C5461o;
import p291o1.InterfaceC5563g;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class T implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V.a f19806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f19807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V0.e0 f19808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f19809d;

    public T(V.a aVar, String str, V0.e0 e0Var, String str2) {
        this.f19806a = aVar;
        this.f19807b = str;
        this.f19808c = e0Var;
        this.f19809d = str2;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        S.A Card = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            C5461o c5461o = ExtensionsKt.f51081a;
            O0.i iVarA = p252m1.O.a(aVar, new C4140b0());
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14351n, interfaceC6988n2, 48);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarA, interfaceC6988n2);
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
            p506z0.H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            V.a aVar3 = this.f19806a;
            O0.i iVarJ = S.O0.j(aVar, 0.0f, aVar3.f19867e, 0.0f, 0.0f, 13);
            String str = this.f19807b;
            kotlin.jvm.internal.l.d(str);
            p507z1.X xD = aVar3.f19864b.d(interfaceC6988n2);
            V0.e0 e0Var = this.f19808c;
            p507z1.X xA = p507z1.X.a(xD, 0L, 0L, null, null, 0L, e0Var, 0, 0L, null, null, 0, 16769023);
            p506z0.E1 e10 = Rb.n.f17009d;
            p446w0.S5.b(str, iVarJ, ((p036bc.a) interfaceC6988n2.y(e10)).f35651h, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 1, 0, null, xA, interfaceC6988n2, 0, 24576, 113656);
            O0.i iVarJ2 = S.O0.j(aVar, 0.0f, 0.0f, 0.0f, aVar3.f19868f, 7);
            String str2 = this.f19809d;
            kotlin.jvm.internal.l.d(str2);
            p446w0.S5.b(str2, iVarJ2, C2558y.b(((p036bc.a) interfaceC6988n2.y(e10)).f35667z, 0.8f), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, p507z1.X.a(aVar3.f19865c.d(interfaceC6988n2), 0L, 0L, null, null, 0L, e0Var, 0, 0L, null, null, 0, 16769023), interfaceC6988n2, 0, 0, 130040);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
