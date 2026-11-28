package p581cb;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1852h;
import p214K1.C3076h;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p418U.InterfaceC6518d;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: cb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10224c {

    /* JADX INFO: renamed from: a */
    public static final C1852h f37518a = new C1852h(1548645183, a.f37519a, false);

    /* JADX INFO: renamed from: cb.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f37519a = new a();

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.social_find_and_follow_friends_no_recommendations);
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n2);
                C23995S5.m30325b(strM6520s, C5550O0.m8148f(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding)), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 130040);
            }
            return Unit.f64582a;
        }
    }
}
