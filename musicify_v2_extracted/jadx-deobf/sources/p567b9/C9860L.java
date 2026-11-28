package p567b9;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p088E0.C0938x;
import p089E1.C0953M;
import p195J3.C2533x;
import p212K.C2980U;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C5858F0;
import p438V0.C6981a0;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p580c9.C10164e;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b9.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9860L {

    /* JADX INFO: renamed from: a */
    public static final float f35981a = 44;

    /* JADX INFO: renamed from: a */
    public static final void m14170a(final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(829304188);
        if ((((c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 13);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18973b, InterfaceC4274c.a.f14529j, c25613qMo31819i, 6);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.done), C5550O0.m8149g(C2980U.m4801c(aVar, false, null, null, interfaceC21222a, 15), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.padding_8)), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131064);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, interfaceC21222a) { // from class: b9.J

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC21222a f35977a;

                {
                    this.f35977a = interfaceC21222a;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C9860L.m14170a(this.f35977a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14171b(final C10164e c10164e, final boolean z10, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C5584e.l lVar;
        InterfaceC4280i interfaceC4280i;
        C4276e.a aVar;
        InterfaceC21000g.a.e eVar;
        int i11;
        InterfaceC21000g.a.e eVar2;
        C4276e.a aVar2;
        InterfaceC21000g.a.c cVar;
        InterfaceC21000g.a.d dVar;
        Object obj;
        int i12;
        int i13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-152798258);
        if ((((c25613qMo31819i.mo31809O(c10164e) ? 4 : 2) | i10 | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i interfaceC4280iM4801c = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280iM4801c, 1.0f);
            C5584e.l lVar2 = C5584e.f18974c;
            C4276e.a aVar3 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar2, aVar3, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar2, c25613qMo31819i);
            InterfaceC21000g.a.e eVar3 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar3, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar2, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(interfaceC4280iM4801c, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.padding_8));
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.settings_family_sharedpayment_title);
            Locale locale = Locale.getDefault();
            C19981l.m26524f(locale, "getDefault(...)");
            String upperCase = strM6520s.toUpperCase(locale);
            C19981l.m26524f(upperCase, "toUpperCase(...)");
            C23995S5.m30325b(upperCase, interfaceC4280iM8149g, C0938x.m1639m(c25613qMo31819i).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C0938x.m1640n(c25613qMo31819i).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131064);
            c25613q = c25613qMo31819i;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C3300f.m5179f(C5589f1.m8194e(interfaceC4280iM4801c, 1.0f), ((C9921f) c25613q.mo31835y(C5068n.f17227f)).f36233i), C0938x.m1639m(c25613q).f36207q, C6981a0.f23513a);
            if (z10) {
                interfaceC4280i = interfaceC4280iM4801c;
                aVar = aVar3;
                lVar = lVar2;
                eVar = eVar3;
                i11 = 2;
                interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280i, false, null, null, interfaceC21222a, 15);
            } else {
                lVar = lVar2;
                interfaceC4280i = interfaceC4280iM4801c;
                aVar = aVar3;
                eVar = eVar3;
                i11 = 2;
            }
            InterfaceC4280i interfaceC4280iM8149g2 = C5550O0.m8149g(C5589f1.m8197h(interfaceC4280iM4886b.mo6436d1(interfaceC4280iM4801c), C0953M.m1665f(c25613q, R.dimen.preference_view_height), 0.0f, i11), C0953M.m1665f(c25613q, R.dimen.settings_list_item_horizontal_padding), C0953M.m1665f(c25613q, R.dimen.settings_list_item_vertical_padding));
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613q, 48);
            int iHashCode2 = Long.hashCode(c25613q.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8149g2, c25613q);
            c25613q.mo31801G();
            if (c25613q.f88052S) {
                c25613q.mo31802H(aVar4);
            } else {
                c25613q.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, r34, c25613q);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613q);
            C2533x.m4044f(iHashCode2, c25613q, bVar, c25613q, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, r35, c25613q);
            String str = c10164e.f37207a;
            c25613q.mo31810P(468506191);
            if (str == null) {
                eVar2 = eVar;
                dVar = dVar2;
                obj = r38;
                cVar = cVar2;
                aVar2 = aVar;
                i12 = R.dimen.padding_8;
            } else {
                eVar2 = eVar;
                aVar2 = aVar;
                cVar = r34;
                dVar = r35;
                obj = r38;
                C5858F0.m8328a(C5589f1.m8203n(interfaceC4280i, f35981a), 0.0f, str, null, null, InterfaceC20527k.a.f66631b, null, null, 0, null, null, null, null, c25613q, 196614, 0, 8154);
                c25613q = c25613q;
                i12 = R.dimen.padding_8;
                C0953M.m1662c(C5589f1.m8208s(interfaceC4280i, C0953M.m1665f(c25613q, R.dimen.padding_8)), c25613q);
                Unit unit = Unit.f64582a;
            }
            c25613q.m31917Y(r5);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar2, c25613q, r5);
            int iHashCode3 = Long.hashCode(c25613q.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280i, c25613q);
            c25613q.mo31801G();
            if (c25613q.f88052S) {
                c25613q.mo31802H(obj);
            } else {
                c25613q.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613q);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar2, c25613q);
            C2533x.m4044f(iHashCode3, c25613q, bVar, c25613q, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613q);
            c25613q.mo31810P(765847807);
            String str2 = c10164e.f37208b;
            if (str2 == null) {
                i13 = i12;
            } else {
                C25613q c25613q2 = c25613q;
                i13 = i12;
                C23995S5.m30325b(str2, null, C0938x.m1639m(c25613q).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C0938x.m1640n(c25613q).f36258l.m24823d(c25613q), c25613q2, 0, 0, 131066);
                c25613q = c25613q2;
                Unit unit2 = Unit.f64582a;
            }
            c25613q.m31917Y(r5);
            c25613q.mo31810P(765857738);
            String str3 = c10164e.f37209c;
            if (str3 != null) {
                C25613q c25613q3 = c25613q;
                C23995S5.m30325b(str3, null, C0938x.m1639m(c25613q).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C0938x.m1640n(c25613q).f36269w.m24823d(c25613q), c25613q3, 0, 0, 131066);
                c25613q = c25613q3;
                Unit unit3 = Unit.f64582a;
            }
            c25613q.m31917Y(r5);
            c25613q.m31917Y(true);
            c25613q.m31917Y(true);
            c25613q.mo31810P(1084393516);
            if (z10) {
                C25613q c25613q4 = c25613q;
                C23995S5.m30325b(C4303q.m6520s(c25613q, R.string.settings_family_sharedpayment_description), C5550O0.m8149g(interfaceC4280i, C0953M.m1665f(c25613q, R.dimen.default_padding), C0953M.m1665f(c25613q, i13)), C0938x.m1639m(c25613q).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C0938x.m1640n(c25613q).f36266t.m24823d(c25613q), c25613q4, 0, 0, 131064);
                c25613q = c25613q4;
            }
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, interfaceC21222a, i10) { // from class: b9.K

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f35979b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f35980c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z11 = this.f35979b;
                    InterfaceC21222a interfaceC21222a2 = this.f35980c;
                    C9860L.m14171b(this.f35978a, z11, interfaceC21222a2, (InterfaceC25604n) obj2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
