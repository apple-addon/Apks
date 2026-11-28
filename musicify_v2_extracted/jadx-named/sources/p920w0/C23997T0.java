package p920w0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p118F9.C1360f;
import p150H.C1780W0;
import p214K1.C3076h;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p377S.C5605l;
import p388Sa.C5782T;
import p438V0.C7017y;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p963y0.C25258n;
import p963y0.EnumC25222A;
import p984z0.C25528H1;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23997T0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f80363a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23900F0 f80364b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f80365c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f80366d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f80367e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f80368f;

    public C23997T0(String str, C23900F0 c23900f0, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f80363a = str;
        this.f80364b = c23900f0;
        this.f80365c = z10;
        this.f80366d = z11;
        this.f80367e = z12;
        this.f80368f = z13;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        long j10;
        InterfaceC25516D1 interfaceC25516D1M3012a;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8201l = C5589f1.m8201l(aVar, C25258n.f86525e, C25258n.f86523c);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iM31805K = interfaceC25604n2.m31805K();
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8201l, interfaceC25604n2);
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
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5782T(7);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC4280i interfaceC4280iM30492a = C24281v.m30492a(aVar, (InterfaceC21233l) objMo31795A);
            C23900F0 c23900f0 = this.f80364b;
            boolean z10 = this.f80366d;
            boolean z11 = this.f80367e;
            boolean z12 = this.f80368f;
            if (z10 && z12) {
                j10 = c23900f0.f79920p;
            } else if (z10 && !z12) {
                j10 = c23900f0.f79921q;
            } else if (z11 && z12) {
                j10 = c23900f0.f79927w;
            } else {
                long j11 = c23900f0.f79919o;
                if (z11 && !z12) {
                    j10 = j11;
                } else if (this.f80365c && z12) {
                    j10 = c23900f0.f79924t;
                } else if (z12) {
                    j10 = c23900f0.f79918n;
                } else {
                    j10 = j11;
                }
            }
            if (z11) {
                interfaceC25604n2.mo31810P(-969483020);
                interfaceC25516D1M3012a = C0558f.m1095j(new C7017y(j10), interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-969417610);
                interfaceC25516D1M3012a = C1780W0.m3012a(j10, C24006U2.m30346b(EnumC25222A.DefaultEffects, interfaceC25604n2), interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            }
            C23995S5.m30325b(this.f80363a, interfaceC4280iM30492a, ((C7017y) interfaceC25516D1M3012a.getValue()).f23614a, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 0, 0, 261112);
            interfaceC25604n2.mo31831u();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
