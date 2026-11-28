package com.apple.android.music.settings2.fragment;

import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p088E0.C0938x;
import p089E1.C0953M;
import p116F7.C1324g;
import p151H0.C1852h;
import p195J3.C2533x;
import p212K.C2980U;
import p212K.C3058w;
import p214K1.C3076h;
import p228Kf.C3300f;
import p292Nj.C4139z;
import p293O.C4187W0;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5515B;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p388Sa.C5778O;
import p388Sa.C5796d0;
import p397T.C6218a;
import p438V0.C6981a0;
import p438V0.C7017y;
import p520Z2.C8130k;
import p558b0.C9702n0;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p656g8.C18688a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p888u1.C23396a;
import p920w0.C23880C1;
import p920w0.C23995S5;
import p920w0.C24225x3;
import p920w0.C24239z3;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class AccountSettingsSubscriptionFragmentKt {
    /* JADX INFO: renamed from: a */
    public static final void m18988a(String str, C1324g c1324g, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(921853477);
        int i11 = i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31797C(c1324g) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(str, C5550O0.m8150h(C2980U.m4801c(C3300f.m5179f(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36233i), false, null, null, c1324g, 15), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_vertical_padding), 1), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36260n.m24823d(c25613qMo31819i), c25613q, i11 & 14, 0, 130040);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C8130k(i10, 1, str, c1324g);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m18989b(C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1820129264);
        if ((i10 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C3300f.m5179f(InterfaceC4280i.a.f14547a, ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36233i), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q, C6981a0.f23513a);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, c25613qMo31819i);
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
            c1852h.invoke(C5515B.f18790a, c25613qMo31819i, 54);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C4187W0(c1852h, i10, 1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m18990c(final C5778O c5778o, final boolean z10, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        boolean z11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-318279523);
        if (((i10 | (c25613qMo31819i.mo31809O(c5778o) ? 4 : 2) | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C2980U.m4801c(C5589f1.m8197h(C5589f1.m8194e(aVar, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.preference_view_height), 0.0f, 2), false, null, null, interfaceC21222a, 15), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_horizontal_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_vertical_padding));
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, true);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(c5642x0, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C23995S5.m30325b(c5778o.f19471b, null, C0938x.m1639m(c25613qMo31819i).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C0938x.m1640n(c25613qMo31819i).f36258l.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131066);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.mo31810P(-2146313635);
            String str = c5778o.f19472c;
            if (str != null) {
                C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.smaller_margin_3)), c25613qMo31819i);
                C18688a c18688a = C0938x.m1640n(c25613qMo31819i).f36269w;
                C25665X c25665xM24823d = C0938x.m1640n(c25613qMo31819i).f36269w.m24823d(c25613qMo31819i);
                c25613qMo31819i.mo31810P(-2146300966);
                Integer num = c5778o.f19473d;
                C7017y c7017y = num == null ? null : new C7017y(C23396a.m29690a(c25613qMo31819i, num.intValue()));
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-2146301764);
                long j10 = c7017y == null ? C0938x.m1639m(c25613qMo31819i).f36161A : c7017y.f23614a;
                c25613qMo31819i.m31917Y(false);
                C23995S5.m30325b(str, null, j10, 0L, null, null, null, 0L, null, null, c18688a.f60219b, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 129018);
                c25613qMo31819i = c25613qMo31819i;
                Unit unit = Unit.f64582a;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.mo31810P(-133491960);
            String str2 = c5778o.f19474e;
            if (str2 != null) {
                C25613q c25613q = c25613qMo31819i;
                C23995S5.m30325b(str2, C5550O0.m8152j(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.padding_8), 0.0f, 0.0f, 0.0f, 14), C0938x.m1639m(c25613qMo31819i).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C0938x.m1640n(c25613qMo31819i).f36258l.m24823d(c25613qMo31819i), c25613q, 0, 0, 131064);
                c25613qMo31819i = c25613q;
                Unit unit2 = Unit.f64582a;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-133480934);
            if (z10) {
                C24239z3.m30455a(c5778o.f19475f, C5550O0.m8152j(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.padding_8), 0.0f, 0.0f, 0.0f, 14), false, new C24225x3(C0938x.m1639m(c25613qMo31819i).f36170J, C0938x.m1639m(c25613qMo31819i).f36213w, C0938x.m1639m(c25613qMo31819i).f36213w, C0938x.m1639m(c25613qMo31819i).f36213w), c25613qMo31819i, 48, 40);
                z11 = false;
            } else {
                z11 = false;
            }
            c25613qMo31819i.m31917Y(z11);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, interfaceC21222a, i10) { // from class: com.apple.android.music.settings2.fragment.d

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f50911b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f50912c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z12 = this.f50911b;
                    InterfaceC21222a interfaceC21222a2 = this.f50912c;
                    AccountSettingsSubscriptionFragmentKt.m18990c(this.f50910a, z12, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m18991d(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1773080018);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C23880C1.m30274a(C5550O0.m8152j(InterfaceC4280i.a.f14547a, C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_horizontal_padding), 0.0f, 0.0f, 0.0f, 14), C0953M.m1665f(c25613qMo31819i, R.dimen.horizontal_divider_thickness), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36167G, c25613qMo31819i, 0, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C14955c();
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m18992e(C25672c c25672c, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-784978038);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c25672c) ? 4 : 2);
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            C23995S5.m30326c(c25672c, C5550O0.m8149g(ExtensionsKt.m19296b(InterfaceC4280i.a.f14547a, "preference_summary", c25613qMo31819i), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.padding_8)), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i), c25613q, i11 & 14, 0, 262136);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9702n0(i10, 2, c25672c);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m18993f(final String str, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-17869556);
        if ((((c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            Locale locale = Locale.getDefault();
            C19981l.m26524f(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            C19981l.m26524f(upperCase, "toUpperCase(...)");
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(upperCase, C5550O0.m8149g(ExtensionsKt.m19296b(InterfaceC4280i.a.f14547a, "preference_category_".concat(upperCase), c25613qMo31819i), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.padding_8)), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i), c25613q, 0, 0, 131064);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, i10) { // from class: com.apple.android.music.settings2.fragment.b

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f50909a;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    AccountSettingsSubscriptionFragmentKt.m18993f(this.f50909a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m18994g(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-238038500);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding)), c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C4139z(i10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m18995h(C5796d0 c5796d0, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(386221328);
        if (((i10 | (c25613qMo31819i.mo31809O(c5796d0) ? 4 : 2)) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C5589f1.m8194e(aVar, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_horizontal_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_vertical_padding));
            boolean z10 = false;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-771440783);
            Iterator it = C10075n.m14356P(new String[]{c5796d0.f19520a, c5796d0.f19521b}).iterator();
            while (it.hasNext()) {
                C25613q c25613q2 = c25613qMo31819i;
                C23995S5.m30325b((String) it.next(), null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), c25613q2, 0, 0, 131066);
                z10 = z10;
                aVar = aVar;
                c25613qMo31819i = c25613q2;
            }
            InterfaceC4280i.a aVar3 = aVar;
            c25613q = c25613qMo31819i;
            boolean z11 = z10;
            c25613q.m31917Y(z11);
            c25613q.mo31810P(-771431293);
            for (String str : C10075n.m14356P(new String[]{c5796d0.f19522c, c5796d0.f19523d})) {
                C0953M.m1662c(C5589f1.m8195f(aVar3, C0953M.m1665f(c25613q, R.dimen.smaller_margin_3)), c25613q);
                C25613q c25613q3 = c25613q;
                C23995S5.m30325b(str, null, ((C9916a) c25613q.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613q), c25613q3, 0, 0, 131066);
                c25613q = c25613q3;
            }
            c25613q.m31917Y(z11);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C14953a(c5796d0, i10);
        }
    }
}
