package com.apple.android.music.library3;

import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import U.InterfaceC2404d;
import com.apple.android.music.R;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h1 implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f44636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f44637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f44638c;

    public h1(InterfaceC7000t0 interfaceC7000t0, p308oi.a aVar, InterfaceC7000t0 interfaceC7000t1) {
        this.f44636a = interfaceC7000t0;
        this.f44637b = aVar;
        this.f44638c = interfaceC7000t1;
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
            O0.i iVarH = S.O0.h(aVar, E1.M.f(interfaceC6988n2, R.dimen.endMargin), 0.0f, 2);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarH, interfaceC6988n2);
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
            E1.M.c(C2062f1.f(aVar, E1.M.f(interfaceC6988n2, R.dimen.smaller_margin_8)), interfaceC6988n2);
            boolean zBooleanValue = this.f44638c.getValue().booleanValue();
            O0.i iVarE = C2062f1.e(C2062f1.f(aVar, E1.M.f(interfaceC6988n2, R.dimen.button_a_height)), 1.0f);
            p003a0.g gVar = ((p036bc.f) interfaceC6988n2.y(Rb.n.f17011f)).f35683h;
            p446w0.B b10 = new p446w0.B(p411u1.a.a(interfaceC6988n2, R.color.color_primary), p411u1.a.a(interfaceC6988n2, R.color.white), p411u1.a.a(interfaceC6988n2, R.color.quaternary_fill_color), p411u1.a.a(interfaceC6988n2, R.color.secondary_label_color));
            interfaceC6988n2.P(2056129802);
            InterfaceC7000t0 interfaceC7000t0 = this.f44636a;
            boolean zO = interfaceC6988n2.O(interfaceC7000t0);
            p308oi.a<Unit> aVar3 = this.f44637b;
            boolean zO2 = zO | interfaceC6988n2.O(aVar3);
            Object objA = interfaceC6988n2.A();
            if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                objA = new G5.k(aVar3, 4, interfaceC7000t0);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            p446w0.L.a((p308oi.a) objA, iVarE, zBooleanValue, gVar, b10, null, null, null, null, C3678c.f44571b, interfaceC6988n2, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 480);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
