package p731k8;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.InterfaceC1775U;
import p151H0.C1852h;
import p214K1.C3076h;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: k8.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19817m {

    /* JADX INFO: renamed from: a */
    public static final C1852h f64047a = new C1852h(-1813118223, a.f64049a, false);

    /* JADX INFO: renamed from: b */
    public static final C1852h f64048b = new C1852h(1593386230, b.f64050a, false);

    /* JADX INFO: renamed from: k8.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f64049a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC1775U AnimatedVisibility = interfaceC1775U;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            num.intValue();
            C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
            String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.location);
            C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n.m24823d(interfaceC25604n2);
            C23995S5.m30325b(strM6520s, C5550O0.m8152j(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), 0.0f, 0.0f, 0.0f, C19761X0.f63881a, 7), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 48, 0, 130040);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final b f64050a = new b();

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23995S5.m30325b(C4303q.m6520s(interfaceC25604n2, R.string.search_cities), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 0, 0, 262142);
            }
            return Unit.f64582a;
        }
    }
}
