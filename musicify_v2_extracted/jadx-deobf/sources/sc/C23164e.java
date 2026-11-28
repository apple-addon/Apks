package sc;

import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5635v;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p797oc.C21181b;
import p803oi.InterfaceC21238q;
import p902ui.C23539j;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: sc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23164e implements InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f77339a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<C23170k> f77340b;

    public C23164e(float f10, List list) {
        float f11 = C21181b.f69006a;
        this.f77339a = f10;
        this.f77340b = list;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5635v BoxWithConstraints = interfaceC5635v;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            float fMo8236d = BoxWithConstraints.mo8236d();
            float f10 = this.f77339a;
            int iM29860h = C23539j.m29860h((int) (fMo8236d / f10), 1, 3);
            ArrayList<List> arrayListM14434S = C10083v.m14434S(this.f77340b, iM29860h);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            float f11 = C21181b.f69006a;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, interfaceC25604n2);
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
            interfaceC25604n2.mo31810P(-1155528903);
            for (List list : arrayListM14434S) {
                InterfaceC4280i interfaceC4280iM8194e2 = C5589f1.m8194e(aVar, 1.0f);
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18976e, InterfaceC4274c.a.f14529j, interfaceC25604n2, 6);
                int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8194e2, interfaceC25604n2);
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
                C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q2, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                interfaceC25604n2.mo31810P(1111753569);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C23184y.m29479c((C23170k) it.next(), interfaceC25604n2, C13449BR.textColorOverride);
                }
                interfaceC25604n2.mo31804J();
                int size = iM29860h - list.size();
                interfaceC25604n2.mo31810P(1111767566);
                for (int i10 = 0; i10 < size; i10++) {
                    C0953M.m1662c(C5589f1.m8208s(aVar, f10), interfaceC25604n2);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31831u();
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
