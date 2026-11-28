package p927w7;

import com.apple.android.music.R;
import kotlin.Unit;
import p151H0.C1852h;
import p295O1.C4303q;
import p368Rb.C5068n;
import p568bc.C9916a;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23984R1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24348b {

    /* JADX INFO: renamed from: a */
    public static final C1852h f82286a = new C1852h(-1667998513, a.f82288a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f82287b = new C1852h(395569919, b.f82289a, false);

    /* JADX INFO: renamed from: w7.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f82288a = new a();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_swipe_delete, interfaceC25604n2, 54), C4303q.m6520s(interfaceC25604n2, R.string.delete), null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36202l, interfaceC25604n2, 0, 4);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: w7.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f82289a = new b();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_actionitem_more, interfaceC25604n2, 54), C4303q.m6520s(interfaceC25604n2, R.string.more_options), null, C24329I.f82200a, interfaceC25604n2, 3072, 4);
            }
            return Unit.f64582a;
        }
    }
}
