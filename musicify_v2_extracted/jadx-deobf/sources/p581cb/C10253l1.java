package p581cb;

import android.content.Context;
import android.view.View;
import bi.C10076o;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p151H0.C1853i;
import p195J3.C2533x;
import p212K.C2942A0;
import p212K.C2980U;
import p212K.C3058w;
import p214K1.C3076h;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p296O2.AbstractC4310e;
import p347Qb.C4777a;
import p368Rb.C5068n;
import p377S.C5514A1;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5640w1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5643x1;
import p377S.C5647z;
import p377S.C5649z1;
import p377S.InterfaceC5512A;
import p389Sb.C6152u1;
import p397T.C6218a;
import p438V0.AbstractC7014v;
import p438V0.C7010r;
import p438V0.C7017y;
import p503Y5.C7935r;
import p518Z0.AbstractC8041c;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p712ja.C19418a1;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21390G0;
import p888u1.C23396a;
import p888u1.C23398c;
import p920w0.C23958N2;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: cb.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10253l1 {

    /* JADX INFO: renamed from: cb.l1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f37641a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f37642b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f37643c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21222a<Unit> f37644d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC21222a<Unit> f37645e;

        public a(String str, String str2, String str3, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2) {
            this.f37641a = str;
            this.f37642b = str2;
            this.f37643c = str3;
            this.f37644d = interfaceC21222a;
            this.f37645e = interfaceC21222a2;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5512A ModalBottomSheet = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(ModalBottomSheet, "$this$ModalBottomSheet");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C5514A1.m8123a(C5589f1.m8194e(aVar, 1.0f), C21390G0.f69483a, new C5649z1(0)), C0953M.m1665f(interfaceC25604n2, R.dimen.larger_margin), C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding));
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, interfaceC25604n2, 48);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8149g, interfaceC25604n2);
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
                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                C10253l1.m14742f(this.f37641a, this.f37642b, interfaceC25604n2, 0);
                C0953M.m1662c(C5589f1.m8195f(aVar, C10256m1.f37654e), interfaceC25604n2);
                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
                C10253l1.m14741e(this.f37643c, this.f37644d, this.f37645e, interfaceC4280iM8194e, interfaceC25604n2, 3072);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m14737a(final String str, final String str2, final String ctaText, final InterfaceC21222a<Unit> onTryClick, final InterfaceC21222a<Unit> onDismiss, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C19981l.m26525g(ctaText, "ctaText");
        C19981l.m26525g(onTryClick, "onTryClick");
        C19981l.m26525g(onDismiss, "onDismiss");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1681817992);
        int i11 = (c25613qMo31819i.mo31797C(onDismiss) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31809O(ctaText) ? 256 : 128) | (c25613qMo31819i.mo31797C(onTryClick) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            C23958N2.m30303a(onDismiss, null, C23958N2.m30308f(true, c25613qMo31819i, 6, 2), 0.0f, false, null, C23396a.m29690a(c25613qMo31819i, R.color.background_color_layer1), 0L, 0.0f, 0L, null, null, null, C1853i.m3073c(-1510447530, true, new a(str, str2, ctaText, onTryClick, onDismiss), c25613qMo31819i), c25613q, (i11 >> 12) & 14, 3072, 8122);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, ctaText, onTryClick, onDismiss, i10) { // from class: cb.e1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f37550a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f37551b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f37552c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f37553d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21222a f37554e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a = this.f37553d;
                    InterfaceC21222a interfaceC21222a2 = this.f37554e;
                    C10253l1.m14737a(this.f37550a, this.f37551b, this.f37552c, interfaceC21222a, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14738b(final String str, final String str2, final String ctaText, final InterfaceC21222a<Unit> onTryClick, final InterfaceC21222a<Unit> onNotNowClick, InterfaceC25604n interfaceC25604n, final int i10) {
        C19981l.m26525g(ctaText, "ctaText");
        C19981l.m26525g(onTryClick, "onTryClick");
        C19981l.m26525g(onNotNowClick, "onNotNowClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(44686336);
        int i11 = i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31809O(ctaText) ? 256 : 128) | (c25613qMo31819i.mo31797C(onTryClick) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onNotNowClick) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8193d2 = C5589f1.m8193d(aVar, 1.0f);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8193d2, 0.0f, 0.0f, 0.0f, C5643x1.m8246b(C5640w1.a.m8242c(c25613qMo31819i).f19114g, c25613qMo31819i).mo8153a(), 7);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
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
            m14740d(onNotNowClick, c25613qMo31819i, (i11 >> 12) & 14);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8194e(new C5642x0(1.0f, true), 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.larger_margin), 0.0f, 2);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            m14742f(str, str2, c25613qMo31819i, i11 & 126);
            c25613qMo31819i.m31917Y(true);
            m14741e(ctaText, onTryClick, onNotNowClick, C5550O0.m8149g(C5514A1.m8123a(C5589f1.m8194e(aVar, 1.0f), C21390G0.f69483a, new C5649z1(0)), C0953M.m1665f(c25613qMo31819i, R.dimen.larger_margin), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding)), c25613qMo31819i, (i11 >> 6) & 1022);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, ctaText, onTryClick, onNotNowClick, i10) { // from class: cb.f1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f37565a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f37566b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f37567c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f37568d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21222a f37569e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a = this.f37568d;
                    InterfaceC21222a interfaceC21222a2 = this.f37569e;
                    C10253l1.m14738b(this.f37565a, this.f37566b, this.f37567c, interfaceC21222a, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v9, types: [bi.x] */
    /* JADX INFO: renamed from: c */
    public static final void m14739c(String str, String str2, InterfaceC25604n interfaceC25604n, int i10) {
        ?? arrayList;
        String strValueOf;
        boolean z10;
        String string;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1437596923);
        int i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str2) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, C10256m1.f37651b);
            C8364g c8364g = C8365h.f29043a;
            InterfaceC4280i interfaceC4280iM4885a = C3058w.m4885a(C3300f.m5179f(interfaceC4280iM8203n, c8364g), AbstractC7014v.a.m9464g(C10076o.m14390t(new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.monogram_gradient_end)), new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.monogram_gradient_start))), 0.0f, 0.0f, 14), null, 6);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4885a, c25613qMo31819i);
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
            if (str == null || str.length() == 0) {
                c25613qMo31819i.mo31810P(1832294604);
                if (str2 == null || (string = C1708A.m2880k0(str2).toString()) == null) {
                    arrayList = 0;
                } else {
                    List listM2870a0 = C1708A.m2870a0(string, new String[]{" "}, 6);
                    arrayList = new ArrayList();
                    for (Object obj : listM2870a0) {
                        if (((String) obj).length() > 0) {
                            arrayList.add(obj);
                        }
                    }
                }
                if (arrayList == 0) {
                    arrayList = C10085x.f36819a;
                }
                if (arrayList.size() >= 2) {
                    char upperCase = Character.toUpperCase(C1709B.m2883n0((CharSequence) arrayList.get(0)));
                    char upperCase2 = Character.toUpperCase(C1709B.m2883n0((CharSequence) arrayList.get(1)));
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(upperCase);
                    sb2.append(upperCase2);
                    strValueOf = sb2.toString();
                } else {
                    strValueOf = arrayList.size() == 1 ? String.valueOf(Character.toUpperCase(C1709B.m2883n0((CharSequence) arrayList.get(0)))) : "";
                }
                String str3 = strValueOf;
                z10 = true;
                C23995S5.m30325b(str3, null, C7017y.f23608e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i), c25613qMo31819i, C13449BR.showDescription, 0, 131066);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1832007296);
                C7935r.m10399b(str, null, C3300f.m5179f(C5589f1.m8193d(aVar, 1.0f), c8364g), InterfaceC20527k.a.f66630a, null, c25613qMo31819i, (i11 & 14) | 1572912, 4024);
                c25613qMo31819i.m31917Y(false);
                z10 = true;
            }
            c25613qMo31819i.m31917Y(z10);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10250k1(i10, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m14740d(final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(17900646);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C3058w.m4885a(C5589f1.m8195f(C5589f1.m8194e(aVar, 1.0f), C10256m1.f37650a), AbstractC7014v.a.m9458a(C10076o.m14390t(new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.upsell_button_background_start_color)), new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.upsell_button_background_end_color))), 0.0f, 0.0f, 14), null, 6), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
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
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.wordmark_default_height));
            AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(R.drawable.apple_music_wordmark, c25613qMo31819i, 6);
            long j10 = C7017y.f23608e;
            C2942A0.m4779a(abstractC8041cM29691a, null, interfaceC4280iM8195f, null, null, 0.0f, new C7010r(j10, 5), c25613qMo31819i, 1572920, 56);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.welcome_button_notnow);
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, true);
            c25613qMo31819i.mo31810P(-890619254);
            boolean z10 = (i11 & 14) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10244i1(0, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23995S5.m30325b(strM6520s, C5550O0.m8152j(C2980U.m4801c(c5642x0, false, null, null, (InterfaceC21222a) objMo31795A, 15), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 0.0f, 14), j10, 0L, null, null, null, 0L, null, new C3076h(6), 0L, 2, false, 2, 0, null, c25665xM24823d, c25613qMo31819i, C13449BR.showDescription, 24960, 109560);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.j1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C10253l1.m14740d(interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m14741e(final String str, final InterfaceC21222a interfaceC21222a, final InterfaceC21222a interfaceC21222a2, final InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10) {
        String str2;
        int i11;
        InterfaceC21222a interfaceC21222a3;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-435006203);
        if ((i10 & 6) == 0) {
            str2 = str;
            i11 = (c25613qMo31819i.mo31809O(str2) ? 4 : 2) | i10;
        } else {
            str2 = str;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            interfaceC21222a3 = interfaceC21222a2;
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a3) ? 256 : 128;
        } else {
            interfaceC21222a3 = interfaceC21222a2;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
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
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            C6152u1.m8442a(str2, interfaceC21222a, C5589f1.m8194e(aVar2, 1.0f), null, 0L, 0L, null, false, c25613qMo31819i, (i11 & 14) | C13449BR.showDescription | (i11 & 112), C13449BR.isProfileEditMode);
            C0953M.m1662c(C5589f1.m8195f(aVar2, C10256m1.f37653d), c25613qMo31819i);
            C6152u1.m8442a(C4303q.m6520s(c25613qMo31819i, R.string.welcome_button_notnow), interfaceC21222a3, C5589f1.m8194e(aVar2, 1.0f), null, 0L, C7017y.f23611h, null, false, c25613qMo31819i, ((i11 >> 3) & 112) | 196992, C13449BR.isDigitalMaster);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.h1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21222a interfaceC21222a4 = interfaceC21222a2;
                    InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
                    C10253l1.m14741e(str, interfaceC21222a, interfaceC21222a4, interfaceC4280i2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m14742f(final String str, final String str2, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1991338900);
        int i11 = i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31809O(str2) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14533n, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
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
            m14739c(str, str2, c25613qMo31819i, i11 & 126);
            C0953M.m1662c(C5589f1.m8195f(aVar, C10256m1.f37652c), c25613qMo31819i);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.upsell_social_title);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36255i.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(strM6520s, C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, 0.0f, 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 7), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 130040);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.upsell_social_subtitle), C5589f1.m8194e(aVar, 1.0f), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 0, 130040);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, i10) { // from class: cb.g1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f37575a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f37576b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C10253l1.m14742f(this.f37575a, this.f37576b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final String m14743g(Context context) {
        String str;
        C4777a.f15977a.getClass();
        String strM7052f = C4777a.m7052f("FUSE.UpsellBanner.Subscribe.Short");
        if (strM7052f.length() > 0) {
            return strM7052f;
        }
        if (C19418a1.m25763d()) {
            String string = context.getString(R.string.default_welcome_button);
            C19981l.m26522d(string);
            return string;
        }
        AbstractC4310e abstractC4310e = (AbstractC4310e) C19418a1.f62235H.getValue();
        if (abstractC4310e == null || (str = (String) abstractC4310e.mo6534c(C19418a1.f62254r)) == null) {
            str = "";
        }
        if (str.length() != 0) {
            return str;
        }
        String string2 = context.getString(R.string.default_welcome_button_notrial);
        C19981l.m26524f(string2, "getString(...)");
        return string2;
    }
}
