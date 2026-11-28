package p581cb;

import android.view.View;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import p089E1.C0953M;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p195J3.C2533x;
import p212K.C2980U;
import p212K.C3058w;
import p214K1.C3076h;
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
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5640w1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5646y1;
import p377S.C5647z;
import p389Sb.C5990Y0;
import p389Sb.C6147t3;
import p389Sb.EnumC6154u3;
import p397T.C6218a;
import p438V0.AbstractC7014v;
import p438V0.C6972S;
import p438V0.C6981a0;
import p438V0.C7017y;
import p503Y5.C7935r;
import p539a0.C8364g;
import p539a0.C8365h;
import p550ab.C8469c;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p888u1.C23396a;
import p888u1.C23398c;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: cb.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10190L0 {

    /* JADX INFO: renamed from: cb.L0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37324a;

        static {
            int[] iArr = new int[SocialProfileStatus.values().length];
            try {
                iArr[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SocialProfileStatus.PROFILE_SELF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37324a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m14711a(InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC21222a<Unit> interfaceC21222a2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-920593921);
        int i11 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a2 = interfaceC21222a;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(C5589f1.m8194e(aVar, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), C10167A.f37225k, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.larger_margin));
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8151i, c25613qMo31819i);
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
            interfaceC21222a2 = interfaceC21222a;
            C6147t3.m8441a(C4303q.m6520s(c25613qMo31819i, R.string.find_more_friends), interfaceC21222a2, C5589f1.m8195f(aVar, C10167A.f37226l), false, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J, null, c25613qMo31819i, ((i11 << 3) & 112) | C13449BR.showDescription, 40);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10172C0(i10, 0, interfaceC21222a2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14712b(InterfaceC21222a interfaceC21222a, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1529274853);
        int i12 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16);
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8195f(C5589f1.m8194e(aVar, 1.0f), C10167A.f37223i), C23396a.m29690a(c25613qMo31819i, R.color.secondary_background_color), C6981a0.f23513a);
            c25613qMo31819i.mo31810P(1504242157);
            boolean z10 = (i12 & 112) == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10170B0(0, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C2980U.m4801c(interfaceC4280iM4886b, false, null, null, (InterfaceC21222a) objMo31795A, 15), C0953M.m1665f(c25613qMo31819i, R.dimen.endMargin), 0.0f, 2);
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
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.social_profile_follow_request_count);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36256j.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z;
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C23995S5.m30325b(strM6520s, new C5642x0(1.0f, true), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 131064);
            C23995S5.m30325b(String.valueOf(i10), null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36263q.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131066);
            c25613qMo31819i = c25613qMo31819i;
            C0953M.m1662c(C5589f1.m8208s(aVar, C10167A.f37227m), c25613qMo31819i);
            C23984R1.m30321b(C23398c.m29691a(R.drawable.ic_asset_chevron_profile_requests, c25613qMo31819i, 6), null, C5550O0.m8148f(C5589f1.m8203n(aVar, C10167A.f37224j), C10167A.f37228n), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36189b, c25613qMo31819i, C13449BR.timeCaption, 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5990Y0(i10, i11, interfaceC21222a);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m14713c(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(538974655);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.social_profile_private_notice);
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i);
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(strM6520s, C5550O0.m8149g(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.larger_margin), C10167A.f37230p), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d, c25613q, 0, 0, 130040);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10168A0(i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m14714d(final C8469c c8469c, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, final int i10) {
        boolean z10;
        int i11;
        String strValueOf;
        InterfaceC4280i.a aVar;
        int i12;
        final InterfaceC21222a<Unit> interfaceC21222a3;
        final InterfaceC21222a<Unit> interfaceC21222a4;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1386704965);
        int i13 = i10 | (c25613qMo31819i.mo31809O(c8469c) ? 4 : 2) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21222a2) ? 256 : 128);
        if ((i13 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a3 = interfaceC21222a;
            interfaceC21222a4 = interfaceC21222a2;
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar2, 1.0f);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5646y1.m8249c(interfaceC4280iM8194e, C5640w1.a.m8242c(c25613qMo31819i).f19113f), 0.0f, C10167A.f37215a, 0.0f, C10167A.f37222h, 5);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            C0953M.m1662c(C5589f1.m8195f(aVar2, C10167A.f37219e), c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar2, C10167A.f37216b);
            C4276e c4276e = InterfaceC4274c.a.f14524e;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8203n, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            C6972S c6972sM9464g = AbstractC7014v.a.m9464g(C10076o.m14390t(new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.monogram_gradient_end)), new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.monogram_gradient_start))), 0.0f, 0.0f, 14);
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar2, 1.0f);
            C8364g c8364g = C8365h.f29043a;
            InterfaceC4280i interfaceC4280iM4885a = C3058w.m4885a(C3300f.m5179f(interfaceC4280iM8193d, c8364g), c6972sM9464g, null, 6);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM4885a, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            String str = c8469c.f29357d;
            String str2 = c8469c.f29355b;
            if (str != null) {
                c25613qMo31819i.mo31810P(89506755);
                z10 = false;
                C7935r.m10399b(c8469c.f29357d, null, C3300f.m5179f(C5589f1.m8193d(aVar2, 1.0f), c8364g), InterfaceC20527k.a.f66630a, null, c25613qMo31819i, 1572912, 4024);
                c25613qMo31819i.m31917Y(false);
                i11 = 2;
            } else {
                z10 = false;
                c25613qMo31819i.mo31810P(89869517);
                List listM2870a0 = C1708A.m2870a0(C1708A.m2880k0(str2).toString(), new String[]{" "}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM2870a0) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                i11 = 2;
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
                C23995S5.m30325b(strValueOf, null, C7017y.f23608e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i), c25613qMo31819i, C13449BR.showDescription, 0, 131066);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.mo31810P(-331253608);
            if (c8469c.f29360g) {
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C3300f.m5179f(c5620q.mo8226a(C5589f1.m8203n(aVar2, C10167A.f37217c), InterfaceC4274c.a.f14528i), C8365h.f29043a), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36189b, C6981a0.f23513a);
                InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(c4276e, z10);
                int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM4886b, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar4);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T4, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode4), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c4, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                i12 = i11;
                aVar = aVar2;
                C23984R1.m30321b(C23398c.m29691a(R.drawable.lock, c25613qMo31819i, 6), null, C5589f1.m8203n(aVar2, C10167A.f37218d), C7017y.f23608e, c25613qMo31819i, 3512, 0);
                c25613qMo31819i.m31917Y(true);
            } else {
                aVar = aVar2;
                i12 = i11;
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.m31917Y(true);
            C0953M.m1662c(C5589f1.m8195f(aVar, C10167A.f37220f), c25613qMo31819i);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36248b.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            InterfaceC4280i.a aVar5 = aVar;
            C23995S5.m30325b(str2, C5550O0.m8150h(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), 0.0f, i12), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c25665xM24823d, c25613qMo31819i, 0, 24960, 110584);
            c25613qMo31819i.mo31810P(-1264294164);
            String str3 = c8469c.f29356c;
            if (str3 != null && str3.length() != 0) {
                C23995S5.m30325b("@".concat(str3), C5550O0.m8150h(aVar5, C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), 0.0f, i12), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36258l.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 24960, 110584);
            }
            c25613qMo31819i.m31917Y(z10);
            C0953M.m1662c(C5589f1.m8195f(aVar5, C10167A.f37221g), c25613qMo31819i);
            int[] iArr = a.f37324a;
            SocialProfileStatus socialProfileStatus = c8469c.f29358e;
            if (iArr[socialProfileStatus.ordinal()] == 3) {
                c25613qMo31819i.mo31810P(-1264275029);
                C6147t3.m8441a(C4303q.m6520s(c25613qMo31819i, R.string.social_profile_edit_button), interfaceC21222a, null, false, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36170J, EnumC6154u3.Filled, c25613qMo31819i, (i13 & 112) | 196608, 12);
                interfaceC21222a3 = interfaceC21222a;
                c25613qMo31819i.m31917Y(z10);
                interfaceC21222a4 = interfaceC21222a2;
            } else {
                interfaceC21222a3 = interfaceC21222a;
                boolean z11 = z10;
                c25613qMo31819i.mo31810P(-1264265287);
                int i14 = iArr[socialProfileStatus.ordinal()];
                String strM6520s = C4303q.m6520s(c25613qMo31819i, i14 != 1 ? i14 != i12 ? R.string.social_profile_state_not_following : R.string.social_profile_state_follow_requested : R.string.social_profile_state_following);
                int i15 = iArr[socialProfileStatus.ordinal()];
                interfaceC21222a4 = interfaceC21222a2;
                C6147t3.m8441a(strM6520s, interfaceC21222a4, null, false, 0L, i15 != 1 ? i15 != i12 ? EnumC6154u3.Filled : EnumC6154u3.OutlinedSecondary : EnumC6154u3.OutlinedKey, c25613qMo31819i, (i13 >> 3) & 112, 28);
                c25613qMo31819i.m31917Y(z11);
            }
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC21222a3, interfaceC21222a4, i10) { // from class: cb.z0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f37775b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f37776c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a5 = this.f37775b;
                    InterfaceC21222a interfaceC21222a6 = this.f37776c;
                    C10190L0.m14714d(this.f37774a, interfaceC21222a5, interfaceC21222a6, (InterfaceC25604n) obj2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9901. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: e */
    public static final void m14715e(p550ab.AbstractC8473g r45, p803oi.InterfaceC21222a r46, p803oi.InterfaceC21222a r47, p803oi.InterfaceC21222a r48, p803oi.InterfaceC21222a r49, p803oi.InterfaceC21233l r50, p803oi.InterfaceC21238q r51, p803oi.InterfaceC21237p r52, p803oi.InterfaceC21233l r53, p803oi.InterfaceC21222a r54, p803oi.InterfaceC21233l r55, p984z0.InterfaceC25604n r56, int r57) {
        /*
            Method dump skipped, instruction units count: 990
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p581cb.C10190L0.m14715e(ab.g, oi.a, oi.a, oi.a, oi.a, oi.l, oi.q, oi.p, oi.l, oi.a, oi.l, z0.n, int):void");
    }
}
