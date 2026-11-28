package p561b3;

import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9776s implements InterfaceC9778u {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f35571a;

    public C9776s(ArrayList arrayList) {
        this.f35571a = arrayList;
    }

    @Override // p561b3.InterfaceC9778u
    /* JADX INFO: renamed from: a */
    public final void mo14080a(int i10, InterfaceC21233l interfaceC21233l, final C1852h c1852h) {
        for (final int i11 = 0; i11 < i10; i11++) {
            mo14081b(((Number) interfaceC21233l.invoke(Integer.valueOf(i11))).longValue(), new C1852h(499182208, new InterfaceC21238q() { // from class: b3.r
                @Override // p803oi.InterfaceC21238q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    InterfaceC9765h interfaceC9765h = (InterfaceC9765h) obj;
                    InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= (iIntValue & 8) == 0 ? interfaceC25604n.mo31809O(interfaceC9765h) : interfaceC25604n.mo31797C(interfaceC9765h) ? 4 : 2;
                    }
                    if ((iIntValue & 19) == 18 && interfaceC25604n.mo31820j()) {
                        interfaceC25604n.mo31803I();
                    } else {
                        c1852h.invoke(interfaceC9765h, Integer.valueOf(i11), interfaceC25604n, Integer.valueOf(iIntValue & 14));
                    }
                    return Unit.f64582a;
                }
            }, true));
        }
    }

    @Override // p561b3.InterfaceC9778u
    /* JADX INFO: renamed from: b */
    public final void mo14081b(long j10, C1852h c1852h) {
        if (j10 != Long.MIN_VALUE && j10 <= -4611686018427387904L) {
            throw new IllegalArgumentException("You may not specify item ids less than -4611686018427387904 in a Glance\nwidget. These are reserved.");
        }
        this.f35571a.add(new Pair(Long.valueOf(j10), c1852h));
    }
}
