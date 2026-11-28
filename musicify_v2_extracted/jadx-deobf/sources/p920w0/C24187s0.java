package p920w0;

import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24187s0 {

    /* JADX INFO: renamed from: a */
    public static final C1852h f81523a = new C1852h(-91331245, a.f81524a, false);

    /* JADX INFO: renamed from: w0.s0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f81524a = new a();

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
