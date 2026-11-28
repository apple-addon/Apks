package p389Sb;

import bi.C10076o;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5642x0;
import p397T.C6218a;
import p418U.InterfaceC6518d;
import p466W8.EnumC7427d;
import p529Zb.InterfaceC8260g;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.F3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5861F3 implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19726a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<MediaEntity> f19727b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4280i f19728c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4280i f19729d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f19730e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19731f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21237p<Integer, List<? extends MediaEntity>, Unit> f19732g;

    /* JADX WARN: Multi-variable type inference failed */
    public C5861F3(int i10, List<? extends MediaEntity> list, InterfaceC4280i interfaceC4280i, InterfaceC4280i interfaceC4280i2, String str, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> interfaceC21238q, InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> interfaceC21237p) {
        this.f19726a = i10;
        this.f19727b = list;
        this.f19728c = interfaceC4280i;
        this.f19729d = interfaceC4280i2;
        this.f19730e = str;
        this.f19731f = interfaceC21238q;
        this.f19732g = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        boolean z10;
        int i10;
        int i11;
        boolean z11 = true;
        InterfaceC6518d items = interfaceC6518d;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        C19981l.m26525g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & C13449BR.footerAction) == 144 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(582272025);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (iIntValue > 0) {
                C0953M.m1662c(C5589f1.m8195f(aVar, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n2);
            }
            interfaceC25604n2.mo31804J();
            int i12 = this.f19726a;
            int i13 = iIntValue * i12;
            int iMin = Math.min((i13 + i12) - 1, C10076o.m14389s(this.f19727b));
            C5584e.k kVar = C5584e.f18972a;
            int i14 = 0;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.m8186g(((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36371c), InterfaceC4274c.a.f14529j, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(this.f19728c, interfaceC25604n2);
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
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            interfaceC25604n2.mo31810P(-1893009796);
            float f10 = 1.0f;
            if (i13 <= iMin) {
                int i15 = i13;
                while (true) {
                    InterfaceC8260g interfaceC8260g = (InterfaceC8260g) interfaceC25604n2.mo31835y(C5068n.f17229h);
                    InterfaceC4280i interfaceC4280i = this.f19729d;
                    if (f10 <= 0.0d) {
                        C6218a.m8500a("invalid weight; must be greater than zero");
                    }
                    i11 = i14;
                    z10 = z11;
                    i10 = iMin;
                    interfaceC8260g.mo6746a(interfaceC4280i.mo6436d1(new C5642x0(f10 > Float.MAX_VALUE ? Float.MAX_VALUE : f10, z11)), i15, this.f19727b, EnumC7427d.Stacked, false, this.f19730e, this.f19731f, this.f19732g, false, interfaceC25604n2, 100690944);
                    if (i15 == i10) {
                        break;
                    }
                    i15++;
                    iMin = i10;
                    i14 = i11;
                    z11 = z10 ? 1 : 0;
                    f10 = 1.0f;
                }
            } else {
                z10 = true;
                i10 = iMin;
                i11 = 0;
            }
            interfaceC25604n2.mo31804J();
            int i16 = i12 - ((i10 - i13) + 1);
            interfaceC25604n2.mo31810P(-1892987010);
            int i17 = i11;
            while (i17 < i16) {
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                boolean z12 = z10;
                C0953M.m1662c(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z12), interfaceC25604n2);
                i17 += z12 ? 1 : 0;
                z10 = z12 ? 1 : 0;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
