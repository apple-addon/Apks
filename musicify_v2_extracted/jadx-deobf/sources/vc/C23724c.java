package vc;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.InterfaceC20626a;
import p151H0.C1852h;
import p151H0.C1853i;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;
import p651g3.C18650j;
import p651g3.InterfaceC18666z;
import p797oc.C21181b;
import p803oi.InterfaceC21238q;
import p817pc.C21584O;
import p817pc.C21613o;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: vc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23724c {

    /* JADX INFO: renamed from: a */
    public static final C1852h f79362a = new C1852h(1460369482, a.f79365a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f79363b = new C1852h(-1272031251, b.f79366a, false);

    /* JADX INFO: renamed from: c */
    public static final C1852h f79364c = new C1852h(-705179633, c.f79367a, false);

    /* JADX INFO: renamed from: vc.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC18666z, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f79365a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC18666z interfaceC18666z, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC18666z Row = interfaceC18666z;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            num.intValue();
            C19981l.m26525g(Row, "$this$Row");
            InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
            InterfaceC7616s interfaceC7616sMo24767a = Row.mo24767a(C18637B.m24768a(aVar));
            C18650j.m24782a(Row.mo24767a(C18637B.m24774g(C18637B.m24770c(aVar))), 0, 0, C1853i.m3073c(-1889527660, true, new C23722a(interfaceC7616sMo24767a), interfaceC25604n2), interfaceC25604n2, 3072, 6);
            C18650j.m24782a(Row.mo24767a(C18637B.m24774g(C18637B.m24770c(aVar))), 0, 0, C1853i.m3073c(1140043709, true, new C23723b(interfaceC7616sMo24767a), interfaceC25604n2), interfaceC25604n2, 3072, 6);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: vc.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f79366a = new b();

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

    /* JADX INFO: renamed from: vc.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<InterfaceC20626a, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final c f79367a = new c();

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
}
