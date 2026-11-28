package p011a9;

import Ba.C;
import H0.h;
import Nj.K;
import O0.c;
import O0.i;
import S.B;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import U.InterfaceC2404d;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f28897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f28898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f28899c;

    public l(String str, h hVar, i iVar) {
        this.f28897a = str;
        this.f28898b = hVar;
        this.f28899c = iVar;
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
            C.f988a.d(this.f28897a, 0, interfaceC6988n2, BR.showDescription, 2);
            i.a aVar = i.a.f14365a;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = O0.h.c(aVar, interfaceC6988n2);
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
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            this.f28898b.invoke(B.f18549a, interfaceC6988n2, 6);
            interfaceC6988n2.u();
            interfaceC6988n2.P(60002829);
            i iVar = this.f28899c;
            if (iVar != null) {
                o.a(iVar.f28884a, iVar.f28885b, 0, iVar.f28886c, interfaceC6988n2, 0, 4);
                interfaceC6988n2 = interfaceC6988n2;
                Unit unit = Unit.f62964a;
            }
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
