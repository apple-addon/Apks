package p389Sb;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p377S.InterfaceC5577b1;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5836C implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<InterfaceC21237p<InterfaceC25604n, Integer, Unit>> f19620a;

    /* JADX WARN: Multi-variable type inference failed */
    public C5836C(List<? extends InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit>> list) {
        this.f19620a = list;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5577b1 TopAppBar = interfaceC5577b1;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(TopAppBar, "$this$TopAppBar");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            Iterator<T> it = this.f19620a.iterator();
            while (it.hasNext()) {
                ((InterfaceC21237p) it.next()).invoke(interfaceC25604n2, 0);
            }
        }
        return Unit.f64582a;
    }
}
