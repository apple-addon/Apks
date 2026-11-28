package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p389Sb.C5958T3;
import p418U.InterfaceC6518d;
import p568bc.C9927l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19827p {

    /* JADX INFO: renamed from: a */
    public static final C1852h f64085a = new C1852h(-461529074, a.f64087a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f64086b = new C1852h(-1630912236, b.f64088a, false);

    /* JADX INFO: renamed from: k8.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f64087a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C5958T3.m8364a(C5550O0.m8150h(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2), C4303q.m6520s(interfaceC25604n2, R.string.concerts), false, false, null, interfaceC25604n2, C13449BR.showDescription, 24);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f64088a = new b();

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
}
