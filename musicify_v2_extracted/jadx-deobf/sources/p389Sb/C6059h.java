package p389Sb;

import android.graphics.Canvas;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1365k;
import p151H0.C1852h;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p378S0.C5662l;
import p438V0.C6984c;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p539a0.C8365h;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6059h implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f20440a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f20441b;

    public C6059h(long j10, C1852h c1852h) {
        this.f20440a = j10;
        this.f20441b = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5589f1.m8193d(aVar, 1.0f), C8365h.f29043a);
            interfaceC25604n2.mo31810P(-559221072);
            final long j10 = this.f20440a;
            boolean zMo31816f = interfaceC25604n2.mo31816f(j10);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31816f || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: Sb.g
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                        C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                        Canvas canvasM9427b = C6984c.m9427b(drawWithContent.mo10004E1().m10019a());
                        int iSaveLayer = canvasM9427b.saveLayer(null, null);
                        drawWithContent.mo10035Z1();
                        InterfaceC7568e.m10045k1(drawWithContent, j10, 0.0f, 0L, null, null, 4, 62);
                        canvasM9427b.restoreToCount(iSaveLayer);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8258c = C5662l.m8258c(interfaceC4280iM5179f, (InterfaceC21233l) objMo31795A);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8258c, interfaceC25604n2);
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
            C4276e c4276e = InterfaceC4274c.a.f14524e;
            InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(aVar, c4276e);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iMo8226a, interfaceC25604n2);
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
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            this.f20441b.invoke(interfaceC25604n2, 0);
            interfaceC25604n2.mo31831u();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
