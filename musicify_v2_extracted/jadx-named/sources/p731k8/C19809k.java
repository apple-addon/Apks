package p731k8;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p089E1.C0953M;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p418U.InterfaceC6518d;
import p568bc.C9927l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19809k {

    /* JADX INFO: renamed from: a */
    public static final C1852h f64014a = new C1852h(-793499624, a.f64016a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f64015b = new C1852h(995473935, b.f64017a, false);

    /* JADX INFO: renamed from: k8.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f64016a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f64017a = new b();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0280C.f970a.m527a(null, null, null, null, interfaceC25604n2, 24576, 15);
            }
            return Unit.f64582a;
        }
    }
}
