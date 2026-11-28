package nc;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.InterfaceC20626a;
import p151H0.C1852h;
import p797oc.C21181b;
import p803oi.InterfaceC21238q;
import p817pc.C21584O;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: nc.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20796o {

    /* JADX INFO: renamed from: a */
    public static final C1852h f67510a = new C1852h(471786904, a.f67511a, false);

    /* JADX INFO: renamed from: nc.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC20626a, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f67511a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC20626a interfaceC20626a, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC20626a item = interfaceC20626a;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "item");
            if ((iIntValue & 6) == 0) {
                iIntValue |= (iIntValue & 8) == 0 ? interfaceC25604n2.mo31809O(item) : interfaceC25604n2.mo31797C(item) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C21584O.m28285a(item, C21181b.f69030x, false, interfaceC25604n2, (iIntValue & 14) | 48, 4);
            }
            return Unit.f64582a;
        }
    }
}
