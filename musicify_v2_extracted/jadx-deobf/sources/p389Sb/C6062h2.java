package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.AbstractC15100b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p212K.C3058w;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p296O2.AbstractC4310e;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p418U.InterfaceC6518d;
import p438V0.C6981a0;
import p438V0.InterfaceC6991f0;
import p539a0.C8365h;
import p568bc.C9916a;
import p712ja.C19374E0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21239r;
import p920w0.C23880C1;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.h2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6062h2 implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC15100b.a f20446a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC4310e f20447b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19374E0 f20448c;

    public C6062h2(AbstractC15100b.a aVar, AbstractC4310e abstractC4310e, C19374E0 c19374e0) {
        this.f20446a = aVar;
        this.f20447b = abstractC4310e;
        this.f20448c = c19374e0;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        InterfaceC6991f0 interfaceC6991f0M10885b;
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
            boolean z10 = iIntValue == 0;
            AbstractC15100b.a aVar = this.f20446a;
            boolean z11 = iIntValue == aVar.f51308c.size() - 1;
            float fM1665f = C0953M.m1665f(interfaceC25604n2, R.dimen.settings_list_item_horizontal_padding);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            interfaceC25604n2.mo31810P(1416992204);
            boolean z12 = z10 && z11;
            float fM1665f2 = C0953M.m1665f(interfaceC25604n2, R.dimen.corner_radius_xl);
            C6981a0.a aVar3 = C6981a0.f23513a;
            if (z12) {
                interfaceC6991f0M10885b = C8365h.m10884a(fM1665f2);
            } else if (z10) {
                interfaceC6991f0M10885b = C8365h.m10885b(fM1665f2, fM1665f2, 0.0f, 0.0f, 12);
            } else {
                interfaceC6991f0M10885b = z11 ? C8365h.m10885b(0.0f, 0.0f, fM1665f2, fM1665f2, 3) : aVar3;
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(aVar2, interfaceC6991f0M10885b);
            C25519E1 c25519e1 = C5068n.f17225d;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(interfaceC4280iM5179f, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36207q, aVar3);
            List<AbstractC15100b.b> list = aVar.f51308c;
            C6132r2.m8439a(list.get(iIntValue), this.f20447b, this.f20448c, interfaceC4280iM4886b, interfaceC25604n2, 0, 0);
            if (!z11 && aVar.f51310e && list.get(iIntValue).mo19120b()) {
                float fM1665f3 = C0953M.m1665f(interfaceC25604n2, R.dimen.horizontal_divider_thickness);
                InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(aVar2, fM1665f3);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8195f, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar4);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                C23880C1.m30274a(null, fM1665f3, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36207q, interfaceC25604n2, 0, 1);
                C23880C1.m30274a(C5550O0.m8152j(aVar2, fM1665f, 0.0f, aVar.f51311f, 0.0f, 10), fM1665f3, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36167G, interfaceC25604n2, 0, 0);
                interfaceC25604n2.mo31831u();
            }
        }
        return Unit.f64582a;
    }
}
