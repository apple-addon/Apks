package p581cb;

import bi.C10076o;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p088E0.C0938x;
import p089E1.C0953M;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p195J3.C2533x;
import p212K.C3018i1;
import p212K.C3058w;
import p214K1.C3076h;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p389Sb.C6152u1;
import p397T.C6218a;
import p408Ta.C6400b0;
import p438V0.AbstractC7014v;
import p438V0.C7017y;
import p503Y5.C7935r;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p888u1.C23396a;
import p920w0.C23957N1;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: cb.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10262p0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v9, types: [bi.x] */
    /* JADX INFO: renamed from: a */
    public static final void m14749a(String str, String str2, InterfaceC25604n interfaceC25604n, int i10) {
        ?? arrayList;
        String strValueOf;
        boolean z10;
        String string;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(894198794);
        int i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str2) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.social_profile_page_header_image));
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
                c25613qMo31819i.mo31810P(1881651405);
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
                c25613qMo31819i.mo31810P(1881363694);
                C7935r.m10399b(str, null, C3300f.m5179f(C5589f1.m8193d(aVar, 1.0f), c8364g), InterfaceC20527k.a.f66630a, null, c25613qMo31819i, (i11 & 14) | 1572912, 4024);
                c25613qMo31819i.m31917Y(false);
                z10 = true;
            }
            c25613qMo31819i.m31917Y(z10);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6400b0(i10, 1, str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14750b(String str, String str2, InterfaceC21222a<Unit> onAllowClick, InterfaceC21222a<Unit> onDismissClick, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(onAllowClick, "onAllowClick");
        C19981l.m26525g(onDismissClick, "onDismissClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1973582017);
        int i11 = i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31797C(onAllowClick) ? 256 : 128) | (c25613qMo31819i.mo31797C(onDismissClick) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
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
            C5584e.l lVar = C5584e.f18974c;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8193d2, c25613qMo31819i);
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
            C23957N1.m30300b(onDismissClick, C5550O0.m8152j(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 12), false, null, null, C10233f.f37555a, c25613qMo31819i, ((i11 >> 9) & 14) | 1572864, 60);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C3018i1.m4850c(C5589f1.m8194e(new C5642x0(1.0f, true), 1.0f), C3018i1.m4849b(c25613qMo31819i), true, true), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), 0.0f, 2);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            m14749a(str, str2, c25613qMo31819i, i11 & 126);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.social_profile_privacy_consent_title), C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 13), C0938x.m1639m(c25613qMo31819i).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, C0938x.m1640n(c25613qMo31819i).f36248b.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 130040);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.social_profile_privacy_consent_section_one_title);
            C25665X c25665xM24823d = C0938x.m1640n(c25613qMo31819i).f36256j.m24823d(c25613qMo31819i);
            long j10 = C0938x.m1639m(c25613qMo31819i).f36216z;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            float f10 = C10257n.f37655a;
            float f11 = C10257n.f37656b;
            C23995S5.m30325b(strM6520s, C5550O0.m8152j(interfaceC4280iM8194e, 0.0f, f10, 0.0f, f11, 5), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 48, 0, 131064);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.social_profile_privacy_consent_section_one_sub_title), C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, 0.0f, 0.0f, C10257n.f37657c, 7), C0938x.m1639m(c25613qMo31819i).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C0938x.m1640n(c25613qMo31819i).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 0, 131064);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.social_profile_privacy_consent_section_two_title), C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, 0.0f, 0.0f, f11, 7), C0938x.m1639m(c25613qMo31819i).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C0938x.m1640n(c25613qMo31819i).f36256j.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 0, 131064);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.amf_profile_privacy_friend_recommendation_from_contact_subtitle), C5589f1.m8194e(aVar, 1.0f), C0938x.m1639m(c25613qMo31819i).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C0938x.m1640n(c25613qMo31819i).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 0, 131064);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.social_profile_privacy_consent_disclaimer), C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.larger_margin), 0.0f, 0.0f, 13), C23396a.m29690a(c25613qMo31819i, R.color.system_gray), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C0938x.m1640n(c25613qMo31819i).f36271y.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131064);
            C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding)), c25613qMo31819i);
            c25613qMo31819i.m31917Y(true);
            C6152u1.m8442a(C4303q.m6520s(c25613qMo31819i, R.string.explicit_dialog_action_allow), onAllowClick, C5589f1.m8194e(C5550O0.m8148f(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding)), 1.0f), null, C0938x.m1639m(c25613qMo31819i).f36202l, C0938x.m1639m(c25613qMo31819i).f36170J, C0938x.m1640n(c25613qMo31819i).f36258l, false, c25613qMo31819i, (i11 >> 3) & 112, C13449BR.explanation);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10260o0(str, str2, onAllowClick, onDismissClick, i10);
        }
    }
}
