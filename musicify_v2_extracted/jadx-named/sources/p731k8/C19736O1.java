package p731k8;

import java.util.List;
import kotlin.Unit;
import p032Ba.C0280C;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.O1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19736O1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C0280C.d> f63726a;

    public C19736O1(List<C0280C.d> list) {
        this.f63726a = list;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C0280C.f970a.m527a(this.f63726a, null, null, null, interfaceC25604n2, 24576, 14);
        }
        return Unit.f64582a;
    }
}
