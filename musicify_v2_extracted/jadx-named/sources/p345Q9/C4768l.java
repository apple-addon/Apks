package p345Q9;

import com.apple.android.music.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p212K.C3018i1;
import p212K.C3039p1;
import p214K1.C3076h;
import p279N5.C3862Q;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5635v;
import p378S0.C5662l;
import p438V0.C6966L;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Q9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4768l implements InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<C4770n> f15963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Integer f15964b;

    public C4768l(List<C4770n> list, Integer num) {
        this.f15963a = list;
        this.f15964b = num;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC4280i interfaceC4280iM8258c;
        InterfaceC25604n interfaceC25604n2;
        int i10 = 1;
        InterfaceC5635v BoxWithConstraints = interfaceC5635v;
        InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n3.mo31809O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n3.mo31820j()) {
            interfaceC25604n3.mo31803I();
        } else {
            float fMo8237e = BoxWithConstraints.mo8237e();
            C3039p1 c3039p1M4849b = C3018i1.m4849b(interfaceC25604n3);
            interfaceC25604n3.mo31810P(-1425714339);
            Object objMo31795A = interfaceC25604n3.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1091f(new C3862Q(c3039p1M4849b, i10));
                interfaceC25604n3.mo31830t(objMo31795A);
            }
            InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
            interfaceC25604n3.mo31804J();
            interfaceC25604n3.mo31810P(-1425690764);
            boolean zBooleanValue = ((Boolean) interfaceC25516D1.getValue()).booleanValue();
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (zBooleanValue) {
                InterfaceC4280i interfaceC4280iM9338c = C6966L.m9338c(aVar, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 458751);
                interfaceC25604n3.mo31810P(-1425680625);
                Object objMo31795A2 = interfaceC25604n3.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new C4767k(0);
                    interfaceC25604n3.mo31830t(objMo31795A2);
                }
                interfaceC25604n3.mo31804J();
                interfaceC4280iM8258c = C5662l.m8258c(interfaceC4280iM9338c, (InterfaceC21233l) objMo31795A2);
            } else {
                interfaceC4280iM8258c = aVar;
            }
            interfaceC25604n3.mo31804J();
            InterfaceC4280i interfaceC4280iMo6436d1 = C5589f1.m8197h(C3018i1.m4850c(interfaceC4280iM8258c, c3039p1M4849b, true, true), fMo8237e, 0.0f, 2).mo6436d1(((Boolean) interfaceC25516D1.getValue()).booleanValue() ? C5550O0.m8152j(aVar, 0.0f, 0.0f, 0.0f, C4759c.f15938h, 7) : aVar);
            List<C4770n> list = this.f15963a;
            C5647z c5647zM8244a = C5641x.m8244a(list.isEmpty() ? C5584e.f18976e : C5584e.f18974c, InterfaceC4274c.a.f14533n, interfaceC25604n3, 48);
            int iHashCode = Long.hashCode(interfaceC25604n3.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iMo6436d1, interfaceC25604n3);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n3.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n3.mo31801G();
            if (interfaceC25604n3.mo31817g()) {
                interfaceC25604n3.mo31802H(aVar2);
            } else {
                interfaceC25604n3.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n3);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
            C25528H1.m31690a(interfaceC25604n3, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n3, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
            if (list.isEmpty()) {
                interfaceC25604n3.mo31810P(-1312981872);
                C4757a.m7041a(C5589f1.m8203n(aVar, C4759c.f15931a), interfaceC25604n3, 6);
                C4769m.m7042a(R.string.whats_new_title_fresh_install, 3, interfaceC25604n3, 6);
                int iIntValue2 = this.f15964b.intValue();
                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
                float f10 = C4759c.f15933c;
                C25519E1 c25519e1 = C5068n.f17224c;
                interfaceC25604n2 = interfaceC25604n3;
                C23995S5.m30325b(C4303q.m6520s(interfaceC25604n3, iIntValue2), C5550O0.m8152j(interfaceC4280iM8194e, ((C9927l) interfaceC25604n3.mo31835y(c25519e1)).f36370b, f10, ((C9927l) interfaceC25604n3.mo31835y(c25519e1)).f36370b, 0.0f, 8), ((C9916a) interfaceC25604n3.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n3.mo31835y(C5068n.f17226e)).f36251e.m24823d(interfaceC25604n3), interfaceC25604n2, 0, 0, 130040);
                Unit unit = Unit.f64582a;
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n3.mo31810P(-1313448174);
                float f11 = C4759c.f15934d;
                C25519E1 c25519e2 = C5068n.f17224c;
                C4773q.m7046b(0, C5550O0.m8152j(aVar, ((C9927l) interfaceC25604n3.mo31835y(c25519e2)).f36370b, f11, ((C9927l) interfaceC25604n3.mo31835y(c25519e2)).f36370b, 0.0f, 8), list, interfaceC25604n3);
                interfaceC25604n3.mo31804J();
                interfaceC25604n2 = interfaceC25604n3;
            }
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
