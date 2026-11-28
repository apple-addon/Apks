package p731k8;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.DataProvider;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import java.time.LocalDateTime;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p195J3.C2533x;
import p212K.C2980U;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p389Sb.C5895K2;
import p397T.C6218a;
import p449Vb.C7172z0;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19695B {
    /* JADX INFO: renamed from: a */
    public static final void m26276a(InterfaceC4280i interfaceC4280i, final LocalDateTime localDateTime, final MediaEntity mediaEntity, final DataProvider dataProvider, final InterfaceC21222a onAddToCalendarClicked, final InterfaceC21233l onVenueLocationClicked, final InterfaceC21233l onVendorFootnoteClicked, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC4280i.a aVar;
        final InterfaceC4280i interfaceC4280i2;
        C19981l.m26525g(onAddToCalendarClicked, "onAddToCalendarClicked");
        C19981l.m26525g(onVenueLocationClicked, "onVenueLocationClicked");
        C19981l.m26525g(onVendorFootnoteClicked, "onVendorFootnoteClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(871242921);
        int i11 = i10 | 6 | (c25613qMo31819i.mo31797C(localDateTime) ? 32 : 16) | (c25613qMo31819i.mo31797C(mediaEntity) ? 256 : 128) | (c25613qMo31819i.mo31797C(dataProvider) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onAddToCalendarClicked) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(onVenueLocationClicked) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onVendorFootnoteClicked) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C5895K2.m8338a(ExtensionsKt.m19296b(aVar2, "concert_details_info_card", c25613qMo31819i), null, null, C1853i.m3073c(1207039314, true, new C19692A(localDateTime, onAddToCalendarClicked, mediaEntity, onVenueLocationClicked), c25613qMo31819i), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36188a0, true, c25613qMo31819i, 199680, 6);
            c25613qMo31819i = c25613qMo31819i;
            String name = dataProvider != null ? dataProvider.getName() : null;
            String url = dataProvider != null ? dataProvider.getUrl() : null;
            c25613qMo31819i.mo31810P(-739926884);
            if (name == null || url == null) {
                aVar = aVar2;
            } else {
                aVar = aVar2;
                C19820m2.m26317a(C5550O0.m8152j(aVar2, 0.0f, C19698C.f63518c, 0.0f, 0.0f, 13), name, url, onVendorFootnoteClicked, c25613qMo31819i, ((i11 >> 9) & 7168) | 6, 0);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            interfaceC4280i2 = aVar;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(localDateTime, mediaEntity, dataProvider, onAddToCalendarClicked, onVenueLocationClicked, onVendorFootnoteClicked, i10) { // from class: k8.y

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ LocalDateTime f64169b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ MediaEntity f64170c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ DataProvider f64171d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21222a f64172e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21233l f64173f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21233l f64174g;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    LocalDateTime localDateTime2 = this.f64169b;
                    MediaEntity mediaEntity2 = this.f64170c;
                    InterfaceC21233l interfaceC21233l = this.f64173f;
                    InterfaceC21233l interfaceC21233l2 = this.f64174g;
                    C19695B.m26276a(this.f64168a, localDateTime2, mediaEntity2, this.f64171d, this.f64172e, interfaceC21233l, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26277b(final String str, final String str2, int i10, final InterfaceC21222a interfaceC21222a, final String str3, final String str4, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        InterfaceC4280i.a aVar;
        int i13;
        final int i14;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-416521937);
        int i15 = i11 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((74899 & i15) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            i14 = i10;
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(C5550O0.m8150h(ExtensionsKt.m19296b(aVar2, str4 == null ? "concert_info_cell" : str4, c25613qMo31819i), C19698C.f63516a, 0.0f, 2), C19698C.f63517b, 0.0f, 2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8197h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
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
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(460708598);
            if (str != null) {
                aVar = aVar2;
                i12 = i15;
                C23995S5.m30325b(str, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36265s.m24823d(c25613qMo31819i), c25613qMo31819i, i15 & 14, 0, 131066);
                c25613qMo31819i = c25613qMo31819i;
            } else {
                i12 = i15;
                aVar = aVar2;
            }
            boolean z10 = false;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(460717320);
            if (str2 != null) {
                int i16 = i12;
                C25613q c25613q = c25613qMo31819i;
                i13 = i16;
                C23995S5.m30325b(str2, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36162B, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i), c25613q, (i16 >> 3) & 14, 0, 131066);
                c25613qMo31819i = c25613q;
                z10 = false;
            } else {
                i13 = i12;
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.mo31810P(558557174);
            i14 = i10;
            if (i14 != -1) {
                c25613qMo31819i.mo31810P(558560310);
                int i17 = i13;
                boolean z11 = (i17 & 7168) == 2048 ? true : z10;
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (z11 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C7172z0(1, interfaceC21222a);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(z10);
                C23984R1.m30322c(C23401f.m29694b(i14, c25613qMo31819i, 54), str3, C2980U.m4801c(aVar, false, null, null, (InterfaceC21222a) objMo31795A, 15), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, c25613qMo31819i, (i17 >> 9) & 112, 0);
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, i14, interfaceC21222a, str3, str4, i11) { // from class: k8.z

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f64186a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f64187b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f64188c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f64189d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f64190e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ String f64191f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(196993);
                    String str5 = this.f64190e;
                    String str6 = this.f64191f;
                    C19695B.m26277b(this.f64186a, this.f64187b, this.f64188c, this.f64189d, str5, str6, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
