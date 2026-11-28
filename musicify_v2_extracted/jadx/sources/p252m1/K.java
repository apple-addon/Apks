package p252m1;

import O0.h;
import O0.i;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p291o1.InterfaceC5563g;
import p308oi.q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.j1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K extends n implements q<j1<InterfaceC5563g>, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f64842a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(i iVar) {
        super(3);
        this.f64842a = iVar;
    }

    @Override // p308oi.q
    public final Unit invoke(j1<InterfaceC5563g> j1Var, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = j1Var.f86041a;
        InterfaceC6988n interfaceC6988n3 = interfaceC6988n;
        num.intValue();
        int iHashCode = Long.hashCode(interfaceC6988n3.m());
        i iVarC = h.c(this.f64842a, interfaceC6988n3);
        interfaceC6988n2.z(509942095);
        InterfaceC5563g.f66765I.getClass();
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
        H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        interfaceC6988n2.N();
        return Unit.f62964a;
    }
}
