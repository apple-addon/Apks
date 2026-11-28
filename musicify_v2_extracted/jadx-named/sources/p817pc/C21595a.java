package p817pc;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.InterfaceC20626a;
import p151H0.C1852h;
import p797oc.C21181b;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21595a {

    /* JADX INFO: renamed from: a */
    public static final C1852h f70149a = new C1852h(-409003943, a.f70151a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f70150b = new C1852h(120365175, b.f70152a, false);

    /* JADX INFO: renamed from: pc.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f70151a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            num.intValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num2.intValue() & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C21613o.m28292a(0.0f, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: pc.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC20626a, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f70152a = new b();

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
                float f10 = C21181b.f69006a;
                C21620v.m28293a(item, interfaceC25604n2, (iIntValue & 14) | 48);
            }
            return Unit.f64582a;
        }
    }
}
