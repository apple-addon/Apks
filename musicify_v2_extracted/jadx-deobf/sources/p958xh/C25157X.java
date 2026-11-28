package p958xh;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23864A;
import p920w0.C24001T4;
import p920w0.C24022W4;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: xh.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25157X {

    /* JADX INFO: renamed from: a */
    public static final C1852h f85848a;

    /* JADX INFO: renamed from: xh.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f85849a = new a(2);

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 11) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23864A.f79700a.m30260a(null, 0.0f, 0.0f, null, 0L, interfaceC25604n2, 196608);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: xh.X$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21238q<C24022W4, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f85850a = new b(3);

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(C24022W4 c24022w4, InterfaceC25604n interfaceC25604n, Integer num) {
            C24022W4 it = c24022w4;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(it, "it");
            if ((iIntValue & 14) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(it) ? 4 : 2;
            }
            if ((iIntValue & 91) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C24001T4.m30337b(it, null, null, interfaceC25604n2, iIntValue & 14, 6);
            }
            return Unit.f64582a;
        }
    }

    static {
        new C1852h(1260304570, a.f85849a, false);
        f85848a = new C1852h(850949364, b.f85850a, false);
    }
}
