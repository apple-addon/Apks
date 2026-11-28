package p920w0;

import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24201u0 {

    /* JADX INFO: renamed from: a */
    public static final C1852h f81607a = new C1852h(-1548712596, a.f81608a, false);

    /* JADX INFO: renamed from: w0.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC23960N4, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f81608a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC23960N4 interfaceC23960N4, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC23960N4 interfaceC23960N5 = interfaceC23960N4;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(interfaceC23960N5) ? 4 : 2;
            }
            if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
                C24115i5.m30378c(interfaceC23960N5, null, null, 0L, 0L, 0L, 0L, 0L, interfaceC25604n2, iIntValue & 14);
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }
}
