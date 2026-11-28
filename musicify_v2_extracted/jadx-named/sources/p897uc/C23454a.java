package p897uc;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20611H;
import mc.InterfaceC20626a;
import p151H0.C1852h;
import p797oc.C21181b;
import p803oi.InterfaceC21238q;
import p817pc.C21584O;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: uc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23454a {

    /* JADX INFO: renamed from: a */
    public static final C1852h f78329a = new C1852h(-260927968, a.f78332a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f78330b = new C1852h(1028033703, b.f78333a, false);

    /* JADX INFO: renamed from: c */
    public static final C1852h f78331c = new C1852h(64263079, c.f78334a, false);

    /* JADX INFO: renamed from: uc.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC20626a, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f78332a = new a();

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
                C21584O.m28285a(item, C21181b.f69031y, false, interfaceC25604n2, (iIntValue & 14) | 48, 4);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: uc.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<C20611H, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f78333a = new b();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(C20611H c20611h, InterfaceC25604n interfaceC25604n, Integer num) {
            C20611H item = c20611h;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "item");
            C21584O.m28285a(item, 0.0f, false, interfaceC25604n, iIntValue & 14, 6);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: uc.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<C20611H, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final c f78334a = new c();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(C20611H c20611h, InterfaceC25604n interfaceC25604n, Integer num) {
            C20611H item = c20611h;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "item");
            C21584O.m28285a(item, 0.0f, false, interfaceC25604n, iIntValue & 14, 6);
            return Unit.f64582a;
        }
    }
}
