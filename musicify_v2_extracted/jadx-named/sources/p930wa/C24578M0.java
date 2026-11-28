package p930wa;

import android.graphics.Bitmap;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p118F9.C1365k;
import p212K.C2980U;
import p214K1.C3076h;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p363R6.C5033b;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p424U5.C6655p;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p731k8.C19847v1;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p921w1.C24281v;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: wa.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24578M0 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f83792a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<Bitmap> f83793b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Unit> f83794c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArrayList f83795d;

    public C24578M0(int i10, List list, InterfaceC21222a interfaceC21222a, ArrayList arrayList) {
        this.f83792a = i10;
        this.f83793b = list;
        this.f83794c = interfaceC21222a;
        this.f83795d = arrayList;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC4280i.a aVar;
        InterfaceC5512A Card = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            boolean z10 = false;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar3);
            } else {
                interfaceC25604n2.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n2);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(interfaceC25604n2, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
            C5620q c5620q = C5620q.f19077a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar2, 1.0f);
            List<Bitmap> list = this.f83793b;
            int i10 = this.f83792a;
            C24572J0.m30657a(interfaceC4280iM8193d, i10, list, interfaceC25604n2, 6);
            InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(aVar2, c4276e);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iMo8226a, interfaceC25604n2);
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar3);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            int i11 = 5;
            List listM14420G0 = C10083v.m14420G0(this.f83795d, 5);
            interfaceC25604n2.mo31810P(2002748858);
            int i12 = 0;
            for (Object obj : listM14420G0) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                String str = (String) obj;
                interfaceC25604n2.mo31810P(2002749651);
                if (i12 == 0) {
                    C0953M.m1662c(C5589f1.m8195f(aVar2, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b), interfaceC25604n2);
                }
                interfaceC25604n2.mo31804J();
                C25519E1 c25519e1 = C5068n.f17224c;
                InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
                C5620q c5620q2 = c5620q;
                int i14 = i10;
                int i15 = i12;
                int i16 = i11;
                InterfaceC4280i.a aVar4 = aVar2;
                C23995S5.m30325b(str, C5589f1.m8194e(C5033b.m7328d(C5550O0.m8150h(aVar2, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36370b, 0.0f, 2), C24582O0.f83806c.get(i12).floatValue()), 1.0f), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(i11), 0L, 0, false, 2, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36248b.m24823d(interfaceC25604n2), interfaceC25604n3, 0, 24576, 113656);
                interfaceC25604n2 = interfaceC25604n3;
                interfaceC25604n2.mo31810P(2002775717);
                if (i15 == C10076o.m14389s(listM14420G0)) {
                    aVar = aVar4;
                    C0953M.m1662c(C5589f1.m8195f(aVar, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36370b), interfaceC25604n2);
                } else {
                    aVar = aVar4;
                }
                interfaceC25604n2.mo31804J();
                aVar2 = aVar;
                i12 = i13;
                i10 = i14;
                c5620q = c5620q2;
                i11 = i16;
                z10 = false;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
            String strM6519r = C4303q.m6519r(R.string.replay_share_top_genres_context_description, new Object[]{String.valueOf(i10)}, interfaceC25604n2);
            InterfaceC4280i interfaceC4280iMo8226a2 = c5620q.mo8226a(C5589f1.m8203n(C5550O0.m8152j(aVar2, 0.0f, 0.0f, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, C24582O0.f83805b, 3), C24582O0.f83804a), InterfaceC4274c.a.f14528i);
            interfaceC25604n2.mo31810P(-2142918483);
            InterfaceC21222a<Unit> interfaceC21222a = this.f83794c;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21222a);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C19847v1(1, interfaceC21222a);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iMo8226a2, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            interfaceC25604n2.mo31810P(-2142915159);
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(strM6519r);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6655p(strM6519r, 3);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_actionsheet_share, interfaceC25604n2, 54), null, C24281v.m30493b(interfaceC4280iM4801c, false, (InterfaceC21233l) objMo31795A2), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, interfaceC25604n2, 48, 0);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
