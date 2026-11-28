package p032Ba;

import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5559T0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5577b1;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0279B implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C0280C.d> f967a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f968b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f969c;

    public C0279B(List list, InterfaceC21222a interfaceC21222a, InterfaceC25623t0 interfaceC25623t0) {
        this.f967a = list;
        this.f968b = interfaceC21222a;
        this.f969c = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5577b1 remember = interfaceC5577b1;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(remember, "$this$remember");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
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
            interfaceC25604n2.mo31810P(1902951421);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(Boolean.FALSE);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            interfaceC25604n2.mo31804J();
            C0280C c0280c = C0280C.f970a;
            C0322j0 c0322j0 = C0322j0.f1125a;
            C25519E1 c25519e1 = C5068n.f17224c;
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36388t);
            InterfaceC25623t0 interfaceC25623t1 = this.f969c;
            InterfaceC4280i interfaceC4280iM544d = C0322j0.m544d(interfaceC4280iM8203n, (C0326l0) interfaceC25623t1.getValue());
            float f10 = ((C9927l) interfaceC25604n2.mo31835y(c25519e1)).f36389u;
            C5559T0 c5559t0 = new C5559T0(f10, f10, f10, f10);
            interfaceC25604n2.mo31810P(1902967107);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C0340z(interfaceC25623t0, 0);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            c0280c.m533g(interfaceC4280iM544d, c5559t0, (InterfaceC21222a) objMo31795A2, interfaceC25604n2, 3456);
            ArrayList arrayList = new ArrayList();
            interfaceC25604n2.mo31810P(1902974551);
            List<C0280C.d> list = this.f967a;
            if (list != null) {
                for (C0280C.d dVar : list) {
                    interfaceC25604n2.mo31810P(621123993);
                    boolean zMo31809O = interfaceC25604n2.mo31809O(dVar);
                    Object objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31809O || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C0278A(dVar, 0);
                        interfaceC25604n2.mo31830t(objMo31795A3);
                    }
                    interfaceC25604n2.mo31804J();
                    C25549S c25549s = C25555V.f87862a;
                    interfaceC25604n2.mo31798D((InterfaceC21222a) objMo31795A3);
                    arrayList.add(dVar);
                }
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(1902984662);
            InterfaceC21222a<Unit> interfaceC21222a = this.f968b;
            if (interfaceC21222a != null) {
                arrayList.add(new C0280C.d(C4303q.m6520s(interfaceC25604n2, R.string.more_options), R.drawable.ic_navbar_platter_more, null, null, interfaceC21222a, 12));
            }
            interfaceC25604n2.mo31804J();
            C0280C.f970a.m534h(interfaceC25623t0, (C0326l0) interfaceC25623t1.getValue(), arrayList, interfaceC25604n2, 3078);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
