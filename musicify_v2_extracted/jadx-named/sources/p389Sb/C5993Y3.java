package p389Sb;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5522D0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21238q;
import p888u1.C23401f;
import p920w0.C23984R1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.Y3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5993Y3 implements InterfaceC21238q<String, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f20224a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f20225b;

    public C5993Y3(long j10, float f10) {
        this.f20224a = f10;
        this.f20225b = j10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(String str, InterfaceC25604n interfaceC25604n, Integer num) {
        String it = str;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(it, "it");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8192c = C5589f1.m8192c(aVar, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8192c, interfaceC25604n2);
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
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_chevron_bold_asset_composable, interfaceC25604n2, 54), null, C5522D0.m8129c(C5620q.f19077a.mo8226a(C5589f1.m8203n(aVar, C23401f.m29694b(R.drawable.ic_chevron_bold_asset_composable, interfaceC25604n2, 54).f35363c * this.f20224a), InterfaceC4274c.a.f14526g), 0.0f, C6008a4.f20297c, 1), this.f20225b, interfaceC25604n2, 48, 0);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
