package p617e7;

import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTypography;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p088E0.C0938x;
import p151H0.C1852h;
import p151H0.C1853i;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: e7.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18251g {

    /* JADX INFO: renamed from: a */
    public static final C1852h f58668a = new C1852h(-1378563111, a.f58669a, false);

    /* JADX INFO: renamed from: e7.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit>, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f58669a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> content = interfaceC21237p;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(content, "content");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31797C(content) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                boolean zM492m = C0236h.m492m(interfaceC25604n2);
                C0938x.m1640n(interfaceC25604n2).getClass();
                interfaceC25604n2.mo31810P(-434102463);
                AMSUIKitTypography aMSUIKitTypography = new AMSUIKitTypography(C0938x.m1640n(interfaceC25604n2).f36247a.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36249c.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36251e.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36254h.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36256j.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36258l.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36263q.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36266t.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36269w.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36271y.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36238B.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36248b.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36250d.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36252f.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36255i.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36257k.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36260n.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36265s.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36267u.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36270x.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36272z.m24823d(interfaceC25604n2), C0938x.m1640n(interfaceC25604n2).f36239C.m24823d(interfaceC25604n2));
                interfaceC25604n2.mo31804J();
                AMSUIKitThemeKt.AMSUIKitTheme(false, zM492m, null, null, null, aMSUIKitTypography, null, C1853i.m3073c(230242461, true, new C18250f(content), interfaceC25604n2), interfaceC25604n2, 12582912, 93);
            }
            return Unit.f64582a;
        }
    }
}
