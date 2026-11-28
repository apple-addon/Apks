package com.apple.android.music.library3;

import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import U.InterfaceC2404d;
import com.apple.android.music.R;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g1 implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f44627a;

    public g1(String str) {
        this.f44627a = str;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarG = S.O0.g(aVar, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35817b, E1.M.f(interfaceC6988n2, R.dimen.default_padding));
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarG, interfaceC6988n2);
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
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            String strS = O1.q.s(interfaceC6988n2, R.string.library_upsell_title);
            E1 e10 = Rb.n.f17010e;
            p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(e10)).f35692E.d(interfaceC6988n2);
            E1 e11 = Rb.n.f17009d;
            S5.b(strS, null, ((p036bc.a) interfaceC6988n2.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 131066);
            E1.M.c(C2062f1.f(aVar, 6), interfaceC6988n2);
            S5.b(this.f44627a, null, ((p036bc.a) interfaceC6988n2.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(e10)).f35716t.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
