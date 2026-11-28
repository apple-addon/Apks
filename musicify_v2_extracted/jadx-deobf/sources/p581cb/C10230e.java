package p581cb;

import com.apple.android.music.R;
import kotlin.Unit;
import p151H0.C1852h;
import p295O1.C4303q;
import p368Rb.C5068n;
import p568bc.C9916a;
import p803oi.InterfaceC21237p;
import p841r0.C22898a;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10230e {

    /* JADX INFO: renamed from: a */
    public static final C1852h f37546a = new C1852h(-63531751, a.f37547a, false);

    /* JADX INFO: renamed from: cb.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f37547a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23984R1.m30322c(C22898a.m29226a(), C4303q.m6520s(interfaceC25604n2, R.string.back), null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36202l, interfaceC25604n2, 0, 4);
            }
            return Unit.f64582a;
        }
    }
}
