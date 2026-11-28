package p252m1;

import Nj.K;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<p<InterfaceC6988n, Integer, Unit>> f64837a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public J(List<? extends p<? super InterfaceC6988n, ? super Integer, Unit>> list) {
        super(2);
        this.f64837a = list;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            List<p<InterfaceC6988n, Integer, Unit>> list = this.f64837a;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                p<InterfaceC6988n, Integer, Unit> pVar = list.get(i10);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                InterfaceC5563g.f66765I.getClass();
                InterfaceC5563g.a.f fVar = InterfaceC5563g.a.f66768c;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(fVar);
                } else {
                    interfaceC6988n2.r();
                }
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                pVar.invoke(interfaceC6988n2, 0);
                interfaceC6988n2.u();
            }
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
