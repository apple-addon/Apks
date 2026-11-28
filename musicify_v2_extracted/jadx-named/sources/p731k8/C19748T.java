package p731k8;

import java.util.List;
import kotlin.Unit;
import p032Ba.C0280C;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19748T implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C0280C.d> f63783a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f63784b;

    public C19748T(List<C0280C.d> list, InterfaceC21222a<Unit> interfaceC21222a) {
        this.f63783a = list;
        this.f63784b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C0280C.f970a.m527a(this.f63783a, this.f63784b, null, null, interfaceC25604n2, 24576, 12);
        }
        return Unit.f64582a;
    }
}
