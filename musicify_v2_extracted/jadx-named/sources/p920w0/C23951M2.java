package p920w0;

import bb.C9907a;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p118F9.C1360f;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2098c;
import p170I.C2134o;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5515B;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5646y1;
import p377S.C5647z;
import p377S.InterfaceC5631t1;
import p389Sb.C6121p5;
import p438V0.C6966L;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.M2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23951M2 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, InterfaceC5631t1> f80151a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<Float, C2134o> f80152b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24154n4 f80153c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f80154d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1852h f80155e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21222a<Unit> f80156f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC4052G f80157g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f80158h;

    public C23951M2(InterfaceC21237p interfaceC21237p, C2098c c2098c, C24154n4 c24154n4, InterfaceC21237p interfaceC21237p2, C1852h c1852h, InterfaceC21222a interfaceC21222a, InterfaceC4052G interfaceC4052G, boolean z10) {
        this.f80151a = interfaceC21237p;
        this.f80152b = c2098c;
        this.f80153c = c24154n4;
        this.f80154d = interfaceC21237p2;
        this.f80155e = c1852h;
        this.f80156f = interfaceC21222a;
        this.f80157g = interfaceC4052G;
        this.f80158h = z10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            InterfaceC4280i interfaceC4280iM8249c = C5646y1.m8249c(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), this.f80151a.invoke(interfaceC25604n2, 0));
            C2098c<Float, C2134o> c2098c = this.f80152b;
            boolean zMo31797C = interfaceC25604n2.mo31797C(c2098c);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C6121p5(c2098c, 8);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8249c, (InterfaceC21233l) objMo31795A);
            C24154n4 c24154n4 = this.f80153c;
            InterfaceC4280i interfaceC4280iM9336a2 = C6966L.m9336a(interfaceC4280iM9336a, new C9907a(c24154n4, 6));
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iM31805K = interfaceC25604n2.m31805K();
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM9336a2, interfaceC25604n2);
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
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            C5515B c5515b = C5515B.f18790a;
            InterfaceC21237p<InterfaceC25604n, Integer, Unit> interfaceC21237p = this.f80154d;
            if (interfaceC21237p != null) {
                interfaceC25604n2.mo31810P(1352934765);
                C24130k4.m30387a(C1853i.m3073c(2000500644, true, new C23944L2(c24154n4, this.f80156f, this.f80157g, this.f80158h, C0236h.m491l(interfaceC25604n2, R.string.m3c_bottom_sheet_dismiss_description), C0236h.m491l(interfaceC25604n2, R.string.m3c_bottom_sheet_expand_description), C0236h.m491l(interfaceC25604n2, R.string.m3c_bottom_sheet_collapse_description), interfaceC21237p), interfaceC25604n2), interfaceC25604n2, 54);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(1356009965);
                interfaceC25604n2.mo31804J();
            }
            this.f80155e.invoke(c5515b, interfaceC25604n2, 6);
            interfaceC25604n2.mo31831u();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
