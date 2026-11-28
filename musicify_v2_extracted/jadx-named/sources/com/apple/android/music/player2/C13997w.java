package com.apple.android.music.player2;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C2980U;
import p235L1.C3439i;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p418U.InterfaceC6518d;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.player2.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13997w implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EnumC13977m[] f48766a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p<InterfaceC13976l0, Integer, Unit> f48767b;

    /* JADX WARN: Multi-variable type inference failed */
    public C13997w(EnumC13977m[] enumC13977mArr, InterfaceC21237p<? super InterfaceC13976l0, ? super Integer, Unit> interfaceC21237p) {
        this.f48766a = enumC13977mArr;
        this.f48767b = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        InterfaceC6518d items = interfaceC6518d;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        C19981l.m26525g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & C13449BR.footerAction) == 144 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            EnumC13977m enumC13977m = this.f48766a[iIntValue];
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
            interfaceC25604n2.mo31810P(1673868896);
            InterfaceC21237p<InterfaceC13976l0, Integer, Unit> interfaceC21237p = this.f48767b;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21237p) | interfaceC25604n2.mo31809O(enumC13977m);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C3439i(interfaceC21237p, 3, enumC13977m);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8194e, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18978g, InterfaceC4274c.a.f14530k, interfaceC25604n2, 54);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            String strM6520s = C4303q.m6520s(interfaceC25604n2, enumC13977m.getTitle());
            C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n2);
            C25519E1 c25519e1 = C5068n.f17225d;
            C23995S5.m30325b(strM6520s, null, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 131066);
            C23984R1.m30322c(C23401f.m29694b(enumC13977m.m17552e(), interfaceC25604n2, 6), C4303q.m6520s(interfaceC25604n2, enumC13977m.getTitle()), null, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36216z, interfaceC25604n2, 0, 4);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
