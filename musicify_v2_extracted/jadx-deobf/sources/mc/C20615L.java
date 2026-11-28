package mc;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.google.android.exoplayer2.C16311C;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p212K.C3058w;
import p228Kf.C3300f;
import p293O.C4181T0;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p389Sb.C6132r2;
import p397T.C6218a;
import p438V0.C6981a0;
import p438V0.InterfaceC6991f0;
import p517Z.C8029c;
import p520Z2.C8103b;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p712ja.C19374E0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p920w0.C23880C1;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p921w1.C24271l;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: mc.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20615L {
    /* JADX INFO: renamed from: a */
    public static final void m27168a(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2092680422);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            float fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.horizontal_divider_thickness);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(aVar, fM1665f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8195f, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C25519E1 c25519e1 = C5068n.f17225d;
            C23880C1.m30274a(null, fM1665f, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36207q, c25613qMo31819i, 0, 1);
            C23880C1.m30274a(C5550O0.m8152j(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_horizontal_padding), 0.0f, 0.0f, 0.0f, 14), fM1665f, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36167G, c25613qMo31819i, 0, 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C8103b(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m27169b(List items, C19374E0 preferencesManager, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(items, "items");
        C19981l.m26525g(preferencesManager, "preferencesManager");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-286197430);
        int i11 = (c25613qMo31819i.mo31797C(items) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(preferencesManager) ? 32 : 16) | 3456;
        if ((i11 & 1171) != 1170 || !c25613qMo31819i.mo31820j()) {
            interfaceC4280i = InterfaceC4280i.a.f14547a;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(79159157);
            Iterator it = items.iterator();
            int i12 = 0;
            while (true) {
                if (!it.hasNext()) {
                    c25613qMo31819i.m31917Y(false);
                    c25613qMo31819i.m31917Y(true);
                    break;
                }
                Object next = it.next();
                int i13 = i12 + 1;
                if (i12 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                AbstractC15100b.b bVar = (AbstractC15100b.b) next;
                boolean z10 = i12 == C10076o.m14389s(items);
                C6132r2.m8439a(bVar, null, preferencesManager, C3058w.m4886b(C3300f.m5179f(interfaceC4280i, m27171d(i12 == 0, z10, c25613qMo31819i)), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q, C6981a0.f23513a), c25613qMo31819i, 48 | ((i11 << 3) & 896), 0);
                c25613qMo31819i.mo31810P(79174926);
                if (!z10 && bVar.mo19120b()) {
                    m27168a(c25613qMo31819i, 0);
                }
                c25613qMo31819i.m31917Y(false);
                i12 = i13;
            }
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C4181T0(items, preferencesManager, interfaceC4280i, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m27170c(final int i10, final InterfaceC4280i interfaceC4280i, final String title, final InterfaceC21222a onClick, InterfaceC25604n interfaceC25604n, final boolean z10) {
        C25613q c25613q;
        C19981l.m26525g(title, "title");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1614700063);
        int i11 = i10 | (c25613qMo31819i.mo31809O(title) ? 4 : 2) | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31797C(onClick) ? 256 : 128) | (c25613qMo31819i.mo31809O(interfaceC4280i) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C8029c.m10559b(C5589f1.m8197h(C5589f1.m8194e(interfaceC4280i, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.preference_view_height), 0.0f, 2), z10, false, new C24271l(3), onClick, 10), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_horizontal_padding), 0.0f, 2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, true);
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i);
            C25519E1 c25519e1 = C5068n.f17225d;
            C23995S5.m30325b(title, c5642x0, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, i11 & 14, 0, 131064);
            c25613q = c25613qMo31819i;
            c25613q.mo31810P(-1196514139);
            if (z10) {
                C23984R1.m30321b(C23398c.m29691a(R.drawable.ic_checkmark, c25613q, 6), null, null, ((C9916a) c25613q.mo31835y(c25519e1)).f36170J, c25613q, 56, 4);
            }
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, interfaceC4280i, title, onClick, z10) { // from class: mc.K

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f66911a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f66912b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f66913c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC4280i f66914d;

                {
                    this.f66911a = title;
                    this.f66912b = z10;
                    this.f66913c = onClick;
                    this.f66914d = interfaceC4280i;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a = this.f66913c;
                    C20615L.m27170c(iM16738m, this.f66914d, this.f66911a, interfaceC21222a, (InterfaceC25604n) obj, this.f66912b);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC6991f0 m27171d(boolean z10, boolean z11, InterfaceC25604n interfaceC25604n) {
        InterfaceC6991f0 interfaceC6991f0M10885b;
        interfaceC25604n.mo31810P(937247412);
        float fM1665f = C0953M.m1665f(interfaceC25604n, R.dimen.corner_radius_xl);
        if (z10 && z11) {
            interfaceC6991f0M10885b = C8365h.m10884a(fM1665f);
        } else if (z10) {
            interfaceC6991f0M10885b = C8365h.m10885b(fM1665f, fM1665f, 0.0f, 0.0f, 12);
        } else {
            interfaceC6991f0M10885b = z11 ? C8365h.m10885b(0.0f, 0.0f, fM1665f, fM1665f, 3) : C6981a0.f23513a;
        }
        interfaceC25604n.mo31804J();
        return interfaceC6991f0M10885b;
    }
}
