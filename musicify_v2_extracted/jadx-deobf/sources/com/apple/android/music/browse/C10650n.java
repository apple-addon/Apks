package com.apple.android.music.browse;

import com.apple.android.music.R;
import com.apple.android.music.model.Link;
import com.apple.android.music.p586ui.modal.C15375H;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C2980U;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5634u1;
import p377S.C5642x0;
import p397T.C6218a;
import p418U.InterfaceC6518d;
import p438V0.C7017y;
import p559b1.C9743d;
import p567b9.C9862N;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21239r;
import p808p1.C21471o0;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.browse.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10650n implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<Link> f39553a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5634u1 f39554b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Link f39555c;

    public C10650n(List list, C5634u1 c5634u1, Link link) {
        this.f39553a = list;
        this.f39554b = c5634u1;
        this.f39555c = link;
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
            Link link = this.f39553a.get(iIntValue);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8194e(aVar, 1.0f), C15375H.f52054b);
            interfaceC25604n2.mo31810P(-724986865);
            C5634u1 c5634u1 = this.f39554b;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c5634u1) | interfaceC25604n2.mo31797C(link);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C9862N(c5634u1, 1, link);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8195f, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, interfaceC25604n2, 54);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, interfaceC25604n2);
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
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            float fMo6325y1 = ((InterfaceC4289c) interfaceC25604n2.mo31835y(C21471o0.f69651h)).mo6325y1();
            String title = link.getTitle();
            boolean zM26521c = C19981l.m26521c(this.f39555c.getId(), link.getId());
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8195f(aVar, C15375H.f52059g * fMo6325y1), 0.0f, 0.0f, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36375g, 0.0f, 11);
            C9743d c9743dM29694b = C23401f.m29694b(R.drawable.ic_actionsheet_check, interfaceC25604n2, 54);
            interfaceC25604n2.mo31810P(566518863);
            long j10 = zM26521c ? ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z : C7017y.f23611h;
            interfaceC25604n2.mo31804J();
            C23984R1.m30322c(c9743dM29694b, title, interfaceC4280iM8152j, j10, interfaceC25604n2, 0, 0);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, false);
            C19981l.m26522d(title);
            C23995S5.m30325b(title, c5642x0, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131064);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
