package p757m1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: m1.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20525j {

    /* JADX INFO: renamed from: a */
    public static final C1852h f66627a = new C1852h(641200809, a.f66628a, false);

    /* JADX INFO: renamed from: m1.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f66628a = new a(2);

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            if (!interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }
}
