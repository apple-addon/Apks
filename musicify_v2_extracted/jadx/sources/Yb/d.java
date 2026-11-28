package Yb;

import Rb.n;
import kotlin.Unit;
import p308oi.p;
import p506z0.E1;
import p506z0.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f26923a;

    public d(e eVar) {
        this.f26923a = eVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            E1 e10 = n.f17014i;
            e eVar = this.f26923a;
            F.a(e10.b(eVar), H0.i.c(1018071229, true, new c(eVar), interfaceC6988n2), interfaceC6988n2, 56);
        }
        return Unit.f62964a;
    }
}
