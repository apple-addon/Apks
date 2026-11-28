package p389Sb;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p089E1.C0953M;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5642x0;
import p397T.C6218a;
import p466W8.EnumC7427d;
import p529Zb.InterfaceC8260g;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.P3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5931P3 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f19942a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19943b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f19944c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f19945d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ List<MediaEntity> f19946e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f19947f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19948g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21237p<Integer, List<? extends MediaEntity>, Unit> f19949h;

    /* JADX WARN: Multi-variable type inference failed */
    public C5931P3(InterfaceC4280i interfaceC4280i, int i10, float f10, int i11, List<? extends MediaEntity> list, String str, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> interfaceC21238q, InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> interfaceC21237p) {
        this.f19942a = interfaceC4280i;
        this.f19943b = i10;
        this.f19944c = f10;
        this.f19945d = i11;
        this.f19946e = list;
        this.f19947f = str;
        this.f19948g = interfaceC21238q;
        this.f19949h = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        int i10;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            int i11 = this.f19943b;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(this.f19942a, 0.0f, i11 > 0 ? this.f19944c : 0, 0.0f, 0.0f, 13);
            C5584e.k kVar = C5584e.f18972a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.m8186g(((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36371c), InterfaceC4274c.a.f14529j, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, interfaceC25604n2);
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
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            interfaceC25604n2.mo31810P(1779745804);
            int i12 = 0;
            while (true) {
                int i13 = this.f19945d;
                if (i12 >= i13) {
                    break;
                }
                int i14 = (i13 * i11) + i12;
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C5642x0 c5642x0 = new C5642x0(1.0f, true);
                List<MediaEntity> list = this.f19946e;
                if (i14 < list.size()) {
                    interfaceC25604n2.mo31810P(-662239038);
                    i10 = i12;
                    ((InterfaceC8260g) interfaceC25604n2.mo31835y(C5068n.f17229h)).mo6746a(c5642x0, i14, list, EnumC7427d.Stacked, i11 > 0, this.f19947f, this.f19948g, this.f19949h, false, interfaceC25604n2, 100666368);
                    interfaceC25604n2.mo31804J();
                } else {
                    i10 = i12;
                    interfaceC25604n2.mo31810P(-661585899);
                    C0953M.m1662c(c5642x0, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                }
                i12 = i10 + 1;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
