package p757m1;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.C4060K;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: m1.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20476J extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<InterfaceC21237p<InterfaceC25604n, Integer, Unit>> f66487a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C20476J(List<? extends InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>> list) {
        super(2);
        this.f66487a = list;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            List<InterfaceC21237p<InterfaceC25604n, Integer, Unit>> list = this.f66487a;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p = list.get(i10);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC21000g.f68439I.getClass();
                InterfaceC21000g.a.f fVar = InterfaceC21000g.a.f68442c;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(fVar);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                interfaceC21237p.invoke(interfaceC25604n2, 0);
                interfaceC25604n2.mo31831u();
            }
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
