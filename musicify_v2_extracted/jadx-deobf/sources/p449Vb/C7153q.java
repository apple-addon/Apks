package p449Vb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p368Rb.C5055a;
import p803oi.InterfaceC21238q;
import p920w0.C24218w3;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Vb.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7153q {

    /* JADX INFO: renamed from: a */
    public static final C1852h f24358a = new C1852h(-1078721264, a.f24359a, false);

    /* JADX INFO: renamed from: Vb.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f24359a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC4280i it = interfaceC4280i;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(it, "it");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(it) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C24218w3.m30442a(it, C5055a.m7355f(interfaceC25604n2), C7151p.f24350h, C5055a.m7357h(0L, interfaceC25604n2, 1), 1, 0, interfaceC25604n2, (iIntValue & 14) | 196992, 0);
            }
            return Unit.f64582a;
        }
    }
}
