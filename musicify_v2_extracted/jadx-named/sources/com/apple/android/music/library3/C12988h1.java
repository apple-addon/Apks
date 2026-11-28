package com.apple.android.music.library3;

import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p135G5.C1555k;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p418U.InterfaceC6518d;
import p539a0.C8364g;
import p568bc.C9921f;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p888u1.C23396a;
import p920w0.C23871B;
import p920w0.C23941L;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12988h1 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f45867a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f45868b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f45869c;

    public C12988h1(InterfaceC25623t0 interfaceC25623t0, InterfaceC21222a interfaceC21222a, InterfaceC25623t0 interfaceC25623t1) {
        this.f45867a = interfaceC25623t0;
        this.f45868b = interfaceC21222a;
        this.f45869c = interfaceC25623t1;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar, C0953M.m1665f(interfaceC25604n2, R.dimen.endMargin), 0.0f, 2);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n2);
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
            C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(interfaceC25604n2, R.dimen.smaller_margin_8)), interfaceC25604n2);
            boolean zBooleanValue = this.f45869c.getValue().booleanValue();
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5589f1.m8195f(aVar, C0953M.m1665f(interfaceC25604n2, R.dimen.button_a_height)), 1.0f);
            C8364g c8364g = ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36232h;
            C23871B c23871b = new C23871B(C23396a.m29690a(interfaceC25604n2, R.color.color_primary), C23396a.m29690a(interfaceC25604n2, R.color.white), C23396a.m29690a(interfaceC25604n2, R.color.quaternary_fill_color), C23396a.m29690a(interfaceC25604n2, R.color.secondary_label_color));
            interfaceC25604n2.mo31810P(2056129802);
            InterfaceC25623t0 interfaceC25623t0 = this.f45867a;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0);
            InterfaceC21222a<Unit> interfaceC21222a = this.f45868b;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC21222a);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1555k(interfaceC21222a, 4, interfaceC25623t0);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C23941L.m30292a((InterfaceC21222a) objMo31795A, interfaceC4280iM8194e, zBooleanValue, c8364g, c23871b, null, null, null, null, C12971c.f45801b, interfaceC25604n2, C16311C.ENCODING_PCM_32BIT, 480);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
