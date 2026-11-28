package p389Sb;

import bi.C10076o;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p368Rb.C5068n;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p466W8.EnumC7427d;
import p477X.InterfaceC7523K;
import p529Zb.InterfaceC8260g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.F4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5862F4 implements InterfaceC21239r<InterfaceC7523K, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19733a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<MediaEntity> f19734b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f19735c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19736d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21237p<Integer, List<? extends MediaEntity>, Unit> f19737e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f19738f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ float f19739g;

    /* JADX WARN: Multi-variable type inference failed */
    public C5862F4(int i10, List<? extends MediaEntity> list, String str, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> interfaceC21238q, InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> interfaceC21237p, boolean z10, float f10) {
        this.f19733a = i10;
        this.f19734b = list;
        this.f19735c = str;
        this.f19736d = interfaceC21238q;
        this.f19737e = interfaceC21237p;
        this.f19738f = z10;
        this.f19739g = f10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC7523K interfaceC7523K, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        InterfaceC7523K HorizontalPager = interfaceC7523K;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        C19981l.m26525g(HorizontalPager, "$this$HorizontalPager");
        InterfaceC4280i interfaceC4280i = InterfaceC4280i.a.f14547a;
        int i10 = this.f19733a;
        if (i10 > 1) {
            interfaceC25604n2.mo31810P(1930770026);
            int i11 = iIntValue * i10;
            int iM14389s = (i10 + i11) - 1;
            List<MediaEntity> list = this.f19734b;
            if (iM14389s > C10076o.m14389s(list)) {
                iM14389s = C10076o.m14389s(list);
            }
            if (i11 <= iM14389s) {
                int i12 = 0;
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, interfaceC25604n2);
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
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                interfaceC25604n2.mo31810P(1763917948);
                if (i11 <= iM14389s) {
                    int i13 = i11;
                    while (true) {
                        InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
                        int i14 = i12;
                        ((InterfaceC8260g) interfaceC25604n2.mo31835y(C5068n.f17229h)).mo6746a(interfaceC4280i, i13, this.f19734b, EnumC7427d.Swiping, i13 > i11 ? 1 : i12, this.f19735c, this.f19736d, this.f19737e, this.f19738f, interfaceC25604n3, 3078);
                        interfaceC25604n2 = interfaceC25604n3;
                        interfaceC25604n2.mo31810P(1763941726);
                        if (i13 < iM14389s) {
                            float f10 = this.f19739g;
                            if (C4292f.m6471a(f10, i14) > 0) {
                                C0953M.m1662c(C5589f1.m8195f(interfaceC4280i, f10), interfaceC25604n2);
                            }
                        }
                        interfaceC25604n2.mo31804J();
                        if (i13 == iM14389s) {
                            break;
                        }
                        i13++;
                        i12 = i14;
                    }
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31831u();
            }
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31810P(1932275541);
            ((InterfaceC8260g) interfaceC25604n2.mo31835y(C5068n.f17229h)).mo6746a(interfaceC4280i, iIntValue, this.f19734b, EnumC7427d.Swiping, false, this.f19735c, this.f19736d, this.f19737e, this.f19738f, interfaceC25604n2, (iIntValue2 & 112) | 27654);
            interfaceC25604n2.mo31804J();
        }
        return Unit.f64582a;
    }
}
