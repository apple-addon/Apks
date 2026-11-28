package p303O9;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21238q;
import p920w0.C24132k6;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: O9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4409a {

    /* JADX INFO: renamed from: a */
    public static final C1852h f14987a = new C1852h(-1929965625, a.f14988a, false);

    /* JADX INFO: renamed from: O9.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f14988a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0953M.m1662c(C5589f1.m8198i(InterfaceC4280i.a.f14547a, C24132k6.f81136a), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }
}
