package p389Sb;

import com.apple.android.music.utils.C15544b0;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3076h;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p438V0.C6989e0;
import p438V0.C7017y;
import p568bc.C9916a;
import p757m1.C20486O;
import p757m1.C20535o;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5954T implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5968V.a f20061a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f20062b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6989e0 f20063c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f20064d;

    public C5954T(C5968V.a aVar, String str, C6989e0 c6989e0, String str2) {
        this.f20061a = aVar;
        this.f20062b = str;
        this.f20063c = c6989e0;
        this.f20064d = str2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A Card = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C20535o c20535o = ExtensionsKt.f52459a;
            InterfaceC4280i interfaceC4280iM27037a = C20486O.m27037a(aVar, new C15544b0());
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, interfaceC25604n2, 48);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM27037a, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            C5968V.a aVar3 = this.f20061a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, 0.0f, aVar3.f20122e, 0.0f, 0.0f, 13);
            String str = this.f20062b;
            C19981l.m26522d(str);
            C25665X c25665xM24823d = aVar3.f20119b.m24823d(interfaceC25604n2);
            C6989e0 c6989e0 = this.f20063c;
            C25665X c25665xM31994a = C25665X.m31994a(c25665xM24823d, 0L, 0L, null, null, 0L, c6989e0, 0, 0L, null, null, 0, 16769023);
            C25519E1 c25519e1 = C5068n.f17225d;
            C23995S5.m30325b(str, interfaceC4280iM8152j, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36198h, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 1, 0, null, c25665xM31994a, interfaceC25604n2, 0, 24576, 113656);
            InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(aVar, 0.0f, 0.0f, 0.0f, aVar3.f20123f, 7);
            String str2 = this.f20064d;
            C19981l.m26522d(str2);
            C23995S5.m30325b(str2, interfaceC4280iM8152j2, C7017y.m9469b(((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36216z, 0.8f), 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, C25665X.m31994a(aVar3.f20120c.m24823d(interfaceC25604n2), 0L, 0L, null, null, 0L, c6989e0, 0, 0L, null, null, 0, 16769023), interfaceC25604n2, 0, 0, 130040);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
