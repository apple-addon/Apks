package p672hb;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p116F7.C1320c;
import p151H0.C1853i;
import p195J3.C2444A;
import p195J3.C2505j;
import p195J3.C2533x;
import p212K.C2980U;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p335Q.InterfaceC4709k;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p389Sb.C5866G1;
import p389Sb.C5895K2;
import p397T.C6218a;
import p438V0.C7017y;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p693ib.InterfaceC19134b;
import p709j7.EnumC19326a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p920w0.C23880C1;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: hb.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18906j {
    /* JADX INFO: renamed from: a */
    public static final void m25126a(String str, int i10, C7017y c7017y, final String str2, final String str3, final boolean z10, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        String str4;
        int i13;
        int i14;
        int i15;
        C7017y c7017y2;
        int i16;
        InterfaceC21222a<Unit> interfaceC21222a3;
        int i17;
        InterfaceC21222a<Unit> interfaceC21222a4;
        int i18;
        InterfaceC21000g.a.C26255a c26255a;
        C4276e.a aVar;
        int i19;
        InterfaceC21000g.a.e eVar;
        C4276e.a aVar2;
        InterfaceC21000g.a.e eVar2;
        C20956E.a aVar3;
        InterfaceC21000g.a.c cVar;
        InterfaceC21000g.a.d dVar;
        C7017y c7017y3;
        String str5;
        InterfaceC4280i.a aVar4;
        boolean z11;
        boolean z12;
        final InterfaceC21222a<Unit> interfaceC21222a5;
        final String str6;
        final C7017y c7017y4;
        final InterfaceC21222a<Unit> interfaceC21222a6;
        final int i20;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1739478901);
        int i21 = i12 & 1;
        if (i21 != 0) {
            i13 = i11 | 6;
            str4 = str;
        } else {
            str4 = str;
            i13 = i11 | (c25613qMo31819i.mo31809O(str4) ? 4 : 2);
        }
        int i22 = i12 & 2;
        if (i22 != 0) {
            i15 = i13 | 48;
            i14 = i10;
        } else {
            i14 = i10;
            i15 = i13 | (c25613qMo31819i.mo31815e(i14) ? 32 : 16);
        }
        int i23 = i12 & 4;
        if (i23 != 0) {
            i16 = i15 | C13449BR.showDescription;
            c7017y2 = c7017y;
        } else {
            c7017y2 = c7017y;
            i16 = i15 | (c25613qMo31819i.mo31809O(c7017y2) ? 256 : 128);
        }
        int i24 = i16 | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        int i25 = i12 & 64;
        if (i25 != 0) {
            i17 = i24 | 1572864;
            interfaceC21222a3 = interfaceC21222a;
        } else {
            interfaceC21222a3 = interfaceC21222a;
            i17 = i24 | (c25613qMo31819i.mo31797C(interfaceC21222a3) ? 1048576 : 524288);
        }
        int i26 = i12 & 128;
        if (i26 != 0) {
            i18 = i17 | 12582912;
            interfaceC21222a4 = interfaceC21222a2;
        } else {
            interfaceC21222a4 = interfaceC21222a2;
            i18 = i17 | (c25613qMo31819i.mo31797C(interfaceC21222a4) ? 8388608 : 4194304);
        }
        int i27 = i18;
        if ((i27 & 4793491) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            str6 = str4;
            i20 = i14;
            c7017y4 = c7017y2;
            interfaceC21222a5 = interfaceC21222a3;
            interfaceC21222a6 = interfaceC21222a4;
        } else {
            String str7 = i21 != 0 ? null : str4;
            int i28 = i22 != 0 ? -1 : i14;
            C7017y c7017y5 = i23 != 0 ? null : c7017y2;
            if (i25 != 0) {
                interfaceC21222a3 = null;
            }
            InterfaceC21222a<Unit> interfaceC21222a7 = i26 != 0 ? null : interfaceC21222a4;
            InterfaceC4280i.a aVar5 = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(-2078916653);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-2078922437);
            boolean z13 = (i27 & 3670016) == 1048576;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z13 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C1320c(interfaceC21222a3, 10);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4802d = C2980U.m4802d(aVar5, interfaceC4709k, null, false, interfaceC21222a7, (InterfaceC21222a) objMo31795A2, C13449BR.topBody);
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar6 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar6, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4802d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            InterfaceC21222a<Unit> interfaceC21222a8 = interfaceC21222a3;
            C20956E.a aVar7 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar7);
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
            InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a2);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1602404224);
            if (z10) {
                float f10 = (str7 == null && i28 == -1) ? C18897a.f60680b : (C18897a.f60680b * 2) + C18897a.f60679a;
                eVar = eVar3;
                aVar = aVar6;
                i19 = i28;
                c26255a = c26255a2;
                C23880C1.m30274a(C5589f1.m8195f(C5550O0.m8152j(aVar5, f10, 0.0f, C18897a.f60680b, 0.0f, 10), C0953M.m1665f(c25613qMo31819i, R.dimen.line_divider_stroke)), 0.0f, C5055a.m7352c(c25613qMo31819i), c25613qMo31819i, 0, 2);
            } else {
                c26255a = c26255a2;
                aVar = aVar6;
                i19 = i28;
                eVar = eVar3;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(C5589f1.m8194e(aVar5, 1.0f), C18897a.f60683e, 0.0f, 2);
            float f11 = C18897a.f60680b;
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(interfaceC4280iM8197h, f11, C18897a.f60681c);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            InterfaceC21000g.a.e eVar4 = eVar;
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar7);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar2, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar4, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar2, c25613qMo31819i);
            if (i19 != -1) {
                c25613qMo31819i.mo31810P(868023100);
                aVar2 = aVar;
                eVar2 = eVar4;
                C23984R1.m30321b(C23398c.m29691a(i19, c25613qMo31819i, (i27 >> 3) & 14), null, C5589f1.m8203n(aVar5, C18897a.f60679a), C7017y.f23612i, c25613qMo31819i, 3512, 0);
                c25613qMo31819i = c25613qMo31819i;
                C0953M.m1662c(C5589f1.m8208s(aVar5, f11), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
                aVar3 = aVar7;
                cVar = cVar2;
                dVar = dVar2;
                c7017y3 = c7017y5;
                str5 = str7;
            } else {
                aVar2 = aVar;
                eVar2 = eVar4;
                if (str7 != 0) {
                    c25613qMo31819i.mo31810P(868466431);
                    C7017y c7017y6 = c7017y5;
                    String str8 = str7;
                    aVar3 = aVar7;
                    cVar = cVar2;
                    dVar = dVar2;
                    C5866G1.m8330a(C5589f1.m8203n(aVar5, C18897a.f60679a), str8, null, 1.0f, C8365h.f29043a, false, EnumC19326a.SPECIFIC_RECTANGLE.m25649a(), c7017y6, null, null, R.drawable.placeholder_artist, null, c25613qMo31819i, ((i27 << 3) & 112) | 3078 | ((i27 << 15) & 29360128), 6, 2852);
                    str5 = str8;
                    c7017y3 = c7017y6;
                    c25613qMo31819i = c25613qMo31819i;
                    C0953M.m1662c(C5589f1.m8208s(aVar5, f11), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    aVar3 = aVar7;
                    cVar = cVar2;
                    dVar = dVar2;
                    c7017y3 = c7017y5;
                    str5 = str7;
                    c25613qMo31819i.mo31810P(869013240);
                    c25613qMo31819i.m31917Y(false);
                }
            }
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, true);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar2, c25613qMo31819i, 0);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(c5642x0, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar2, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-908007621);
            if (str2 != null) {
                C25613q c25613q = c25613qMo31819i;
                aVar4 = aVar5;
                C23995S5.m30325b(str2, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), c25613q, (i27 >> 9) & 14, 24960, 110586);
                c25613qMo31819i = c25613q;
                z11 = false;
            } else {
                aVar4 = aVar5;
                z11 = false;
            }
            c25613qMo31819i.m31917Y(z11);
            c25613qMo31819i.mo31810P(-907995085);
            if (str3 != null) {
                C25613q c25613q2 = c25613qMo31819i;
                C23995S5.m30325b(str3, C5550O0.m8152j(aVar4, 0.0f, C18897a.f60682d, 0.0f, 0.0f, 13), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613qMo31819i), c25613q2, ((i27 >> 12) & 14) | 48, C13449BR.showDescription, 126968);
                c25613qMo31819i = c25613q2;
                z12 = false;
            } else {
                z12 = z11;
            }
            c25613qMo31819i.m31917Y(z12);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
            interfaceC21222a5 = interfaceC21222a8;
            str6 = str5;
            c7017y4 = c7017y3;
            interfaceC21222a6 = interfaceC21222a7;
            i20 = i19;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str6, i20, c7017y4, str2, str3, z10, interfaceC21222a5, interfaceC21222a6, i11, i12) { // from class: hb.f

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f60701a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f60702b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C7017y f60703c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f60704d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f60705e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ boolean f60706f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21222a f60707g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21222a f60708h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f60709j;

                {
                    this.f60709j = i12;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a9 = this.f60708h;
                    int i29 = this.f60709j;
                    C18906j.m25126a(this.f60701a, this.f60702b, this.f60703c, this.f60704d, this.f60705e, this.f60706f, this.f60707g, interfaceC21222a9, (InterfaceC25604n) obj, iM16738m, i29);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m25127b(final String str, final String str2, final ArrayList creditItems, final InterfaceC21237p onCreditArtistClicked, final InterfaceC21237p onCreditArtistLongClicked, InterfaceC25604n interfaceC25604n, final int i10) {
        C19981l.m26525g(creditItems, "creditItems");
        C19981l.m26525g(onCreditArtistClicked, "onCreditArtistClicked");
        C19981l.m26525g(onCreditArtistLongClicked, "onCreditArtistLongClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-784275038);
        if (((i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31797C(creditItems) ? 256 : 128) | (c25613qMo31819i.mo31797C(onCreditArtistClicked) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onCreditArtistLongClicked) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ)) & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C5895K2.m8338a(null, C1853i.m3073c(-1590469295, true, new C18903g(str), c25613qMo31819i), C1853i.m3073c(1842193840, true, new C18904h(str2), c25613qMo31819i), C1853i.m3073c(979889679, true, new C18905i(creditItems, onCreditArtistClicked, onCreditArtistLongClicked), c25613qMo31819i), 0L, false, c25613qMo31819i, 3504, 49);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, creditItems, onCreditArtistClicked, onCreditArtistLongClicked, i10) { // from class: hb.b

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f60687a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f60688b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ ArrayList f60689c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21237p f60690d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21237p f60691e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21237p interfaceC21237p = this.f60690d;
                    InterfaceC21237p interfaceC21237p2 = this.f60691e;
                    C18906j.m25127b(this.f60687a, this.f60688b, this.f60689c, interfaceC21237p, interfaceC21237p2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m25128c(final ArrayList arrayList, final InterfaceC21237p interfaceC21237p, final InterfaceC21237p interfaceC21237p2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        int i12;
        int i13;
        boolean z10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(437574917);
        int i14 = 32;
        int i15 = 256;
        int i16 = (c25613qMo31819i.mo31797C(arrayList) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(interfaceC21237p) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21237p2) ? 256 : 128);
        if ((i16 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            boolean z11 = false;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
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
            c25613qMo31819i.mo31810P(1509204175);
            final int i17 = 0;
            for (Object obj : arrayList) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                InterfaceC19134b interfaceC19134b = (InterfaceC19134b) obj;
                if (interfaceC19134b instanceof InterfaceC19134b.c) {
                    c25613qMo31819i.mo31810P(1411549743);
                    InterfaceC19134b.c cVar = (InterfaceC19134b.c) interfaceC19134b;
                    String str = cVar.f61325d;
                    boolean z12 = i17 != 0 ? true : z11;
                    c25613qMo31819i.mo31810P(461186731);
                    boolean zMo31797C = ((i16 & 112) == i14 ? true : z11) | c25613qMo31819i.mo31797C(interfaceC19134b) | c25613qMo31819i.mo31815e(i17);
                    Object objMo31795A = c25613qMo31819i.mo31795A();
                    InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                    if (zMo31797C || objMo31795A == c26305a) {
                        final InterfaceC19134b.c cVar2 = (InterfaceC19134b.c) interfaceC19134b;
                        objMo31795A = new InterfaceC21222a() { // from class: hb.c
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                interfaceC21237p.invoke(cVar2, Integer.valueOf(i17));
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                    c25613qMo31819i.m31917Y(z11);
                    c25613qMo31819i.mo31810P(461191535);
                    boolean zMo31797C2 = ((i16 & 896) == i15 ? true : z11) | c25613qMo31819i.mo31797C(interfaceC19134b) | c25613qMo31819i.mo31815e(i17);
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31797C2 || objMo31795A2 == c26305a) {
                        final InterfaceC19134b.c cVar3 = (InterfaceC19134b.c) interfaceC19134b;
                        objMo31795A2 = new InterfaceC21222a() { // from class: hb.d
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                interfaceC21237p2.invoke(cVar3, Integer.valueOf(i17));
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(z11);
                    i11 = i16;
                    z10 = z11;
                    i12 = 32;
                    i13 = 256;
                    m25126a(str, 0, cVar.f61326e, cVar.f61327f, cVar.f61328g, z12, interfaceC21222a, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0, 2);
                    c25613qMo31819i.m31917Y(z10);
                } else {
                    i11 = i16;
                    i12 = i14;
                    i13 = i15;
                    z10 = z11;
                    if (interfaceC19134b instanceof InterfaceC19134b.b) {
                        c25613qMo31819i.mo31810P(1412227465);
                        InterfaceC19134b.b bVar = (InterfaceC19134b.b) interfaceC19134b;
                        m25126a(null, bVar.f61319a, null, C4303q.m6520s(c25613qMo31819i, bVar.f61320b), C4303q.m6520s(c25613qMo31819i, bVar.f61321c), i17 != 0 ? true : z10, null, null, c25613qMo31819i, 0, C13449BR.indicatorColor);
                        c25613qMo31819i.m31917Y(z10);
                    } else {
                        if (!(interfaceC19134b instanceof InterfaceC19134b.a)) {
                            throw C2444A.m3845a(461174482, c25613qMo31819i, z10);
                        }
                        c25613qMo31819i.mo31810P(1412597357);
                        InterfaceC19134b.a aVar3 = (InterfaceC19134b.a) interfaceC19134b;
                        m25126a(null, 0, null, aVar3.f61317b, aVar3.f61318c, i17 != 0 ? true : z10, null, null, c25613qMo31819i, 0, C13449BR.invitee_first_name);
                        c25613qMo31819i.m31917Y(z10);
                    }
                }
                z11 = z10;
                i17 = i18;
                i14 = i12;
                i16 = i11;
                i15 = i13;
            }
            c25613qMo31819i.m31917Y(z11);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(arrayList, interfaceC21237p, interfaceC21237p2, i10) { // from class: hb.e

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ArrayList f60698a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21237p f60699b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21237p f60700c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21237p interfaceC21237p3 = this.f60699b;
                    InterfaceC21237p interfaceC21237p4 = this.f60700c;
                    C18906j.m25128c(this.f60698a, interfaceC21237p3, interfaceC21237p4, (InterfaceC25604n) obj2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
