package p581cb;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.audio.WavUtil;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p032Ba.C0292O;
import p032Ba.C0293P;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p088E0.C0938x;
import p089E1.C0953M;
import p118F9.C1365k;
import p131G1.C1483c;
import p149Gj.C1708A;
import p195J3.C2533x;
import p212K.C2949E;
import p212K.C2980U;
import p212K.C3018i1;
import p212K.C3058w;
import p214K1.C3069a;
import p214K1.C3077i;
import p214K1.C3080l;
import p234L0.C3423p;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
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
import p389Sb.C6152u1;
import p397T.C6218a;
import p438V0.C6981a0;
import p438V0.C6989e0;
import p438V0.C7017y;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p841r0.C22898a;
import p862s0.C23005a;
import p888u1.C23396a;
import p920w0.C23880C1;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p920w0.C24178q5;
import p920w0.C24199t5;
import p920w0.C24218w3;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.AbstractC25684o;
import p985z1.C25654L;
import p985z1.C25660S;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: renamed from: cb.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10276w0 {
    /* JADX INFO: renamed from: a */
    public static final void m14751a(boolean z10, InterfaceC21233l<? super Boolean, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final boolean z11 = z10;
        final InterfaceC21233l<? super Boolean, Unit> interfaceC21233l2 = interfaceC21233l;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-49165184);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31813c(z11) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.amf_profile_privacy_find_by_apple_id_subtitle_compose);
            c25613qMo31819i.mo31810P(-452093525);
            C25672c.b bVar = new C25672c.b();
            int iM2858O = C1708A.m2858O(strM6520s, "Apple Account", 0, false, 6);
            c25613qMo31819i.mo31810P(-452089966);
            if (iM2858O >= 0) {
                String strSubstring = strM6520s.substring(0, iM2858O);
                C19981l.m26524f(strSubstring, "substring(...)");
                bVar.m32018c(strSubstring);
                int iM32022g = bVar.m32022g(new AbstractC25684o.b("https://appleid.apple.com/account/manage", (C25660S) null, 6));
                try {
                    int iM32023h = bVar.m32023h(new C25654L(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE));
                    try {
                        bVar.m32018c("Apple Account");
                        Unit unit = Unit.f64582a;
                        bVar.m32021f(iM32023h);
                        bVar.m32021f(iM32022g);
                        String strSubstring2 = strM6520s.substring(iM2858O + 13);
                        C19981l.m26524f(strSubstring2, "substring(...)");
                        bVar.m32018c(strSubstring2);
                    } catch (Throwable th2) {
                        bVar.m32021f(iM32023h);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    bVar.m32021f(iM32022g);
                    throw th3;
                }
            } else {
                bVar.m32018c(strM6520s);
            }
            c25613qMo31819i.m31917Y(false);
            C25672c c25672cM32024i = bVar.m32024i();
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8194e(aVar, 1.0f), 0.0f, C10259o.f37670c, 1);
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
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar2);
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
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            String strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.amf_profile_privacy_find_by_apple_id_title);
            C25665X c25665xM24823d2 = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36260n.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(strM6520s2, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d2, c25613qMo31819i, 0, 0, 131066);
            C23995S5.m30326c(c25672cM32024i, C5550O0.m8152j(aVar, 0.0f, C10259o.f37671d, 0.0f, 0.0f, 13), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, c25665xM24823d, c25613qMo31819i, 48, 0, 262136);
            c25613qMo31819i.m31917Y(true);
            z11 = z10;
            interfaceC21233l2 = interfaceC21233l;
            C24199t5.m30433a(z11, interfaceC21233l2, C5550O0.m8152j(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 0.0f, 14), false, C24178q5.m30428a(C7017y.f23608e, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36170J, 0L, 0L, 0L, c25613qMo31819i, 65532), c25613qMo31819i, i11 & 126, 88);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.s0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C10276w0.m14751a(z11, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14752b(String str, boolean z10, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final boolean z11;
        final String str2 = str;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1789239488);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(str2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            z11 = z10;
        } else {
            C25519E1 c25519e1 = C5068n.f17225d;
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            c25613qMo31819i.mo31810P(499937259);
            boolean z12 = (i11 & 896) == 256;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10270t0(0, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            int i12 = i11;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C2980U.m4801c(interfaceC4280iM8194e, false, null, null, (InterfaceC21222a) objMo31795A, 15), 0.0f, C10259o.f37670c, 1);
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
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i);
            long j11 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            str2 = str;
            C23995S5.m30325b(str2, new C5642x0(1.0f, true), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, i12 & 14, 0, 131064);
            c25613qMo31819i = c25613qMo31819i;
            z11 = z10;
            InterfaceC4280i interfaceC4280iMo6436d1 = C5589f1.m8203n(aVar, C10259o.f37672e).mo6436d1(z11 ? C3058w.m4886b(aVar, j10, C8365h.f29043a) : C2949E.m4782a(C10259o.f37674g, j10, aVar, C8365h.f29043a));
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iMo6436d1, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(802435964);
            if (z11) {
                C23984R1.m30322c(C23005a.m29345a(), null, C5589f1.m8203n(aVar, C10259o.f37673f), C7017y.f23608e, c25613qMo31819i, 3504, 0);
            }
            C1365k.m2303g(c25613qMo31819i, false, true, true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.u0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C10276w0.m14752b(str2, z11, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m14753c(int i10, InterfaceC4280i interfaceC4280i, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n) {
        int i11;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1902755369);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(C3058w.m4886b(interfaceC4280i, C23396a.m29690a(c25613qMo31819i, R.color.background_color), C6981a0.f23513a), C0953M.m1665f(c25613qMo31819i, R.dimen.larger_margin));
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8148f, c25613qMo31819i);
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
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c25613qMo31819i);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.userprofile_update_common_error_onboarding_title);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36252f.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(strM6520s, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 131066);
            C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.list_bottom_padding_small)), c25613qMo31819i);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.userprofile_update_common_error_onboarding_body), null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131066);
            C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.list_bottom_padding_small)), c25613qMo31819i);
            String strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.connection_loss_btn_text);
            C25665X c25665xM24823d2 = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i);
            long jM29690a = C23396a.m29690a(c25613qMo31819i, R.color.color_primary);
            c25613qMo31819i.mo31810P(879084293);
            boolean z10 = (i12 & 14) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10274v0(0, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23995S5.m30325b(strM6520s2, C2980U.m4801c(aVar2, false, null, null, (InterfaceC21222a) objMo31795A, 15), jM29690a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d2, c25613qMo31819i, 0, 0, 131064);
            c25613q = c25613qMo31819i;
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c25613q);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10173D(interfaceC21222a, interfaceC4280i, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m14754d(final String str, final String str2, final boolean z10, final InterfaceC21233l<? super Boolean, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC21233l<? super Boolean, Unit> interfaceC21233l2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1682036921);
        int i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str2) ? 32 : 16) | (c25613qMo31819i.mo31813c(z10) ? 256 : 128);
        if ((i10 & 3072) == 0) {
            interfaceC21233l2 = interfaceC21233l;
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            interfaceC21233l2 = interfaceC21233l;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8194e(aVar, 1.0f), 0.0f, C10259o.f37670c, 1);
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
            int i12 = i11;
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
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36260n.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(str, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, i12 & 14, 0, 131066);
            C23995S5.m30325b(str2, C5550O0.m8152j(aVar, 0.0f, C10259o.f37671d, 0.0f, 0.0f, 13), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, ((i12 >> 3) & 14) | 48, 0, 131064);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i = c25613qMo31819i;
            C24199t5.m30433a(z10, interfaceC21233l2, C5550O0.m8152j(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 0.0f, 14), false, C24178q5.m30428a(C7017y.f23608e, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36170J, 0L, 0L, 0L, c25613qMo31819i, 65532), c25613qMo31819i, (i12 >> 6) & 126, 88);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.r0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    boolean z11 = z10;
                    InterfaceC21233l interfaceC21233l3 = interfaceC21233l;
                    C10276w0.m14754d(str, str2, z11, interfaceC21233l3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m14755e(final boolean z10, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final InterfaceC21222a onBackClick, final InterfaceC21233l onIsPrivateChanged, final InterfaceC21233l onDiscoverableByContactChanged, final InterfaceC21233l onContactsCheckAllowedChanged, final InterfaceC21222a onRetry, final InterfaceC21222a onNextClick, InterfaceC25604n interfaceC25604n, final int i10) {
        C20956E.a aVar;
        InterfaceC21000g.a.e eVar;
        InterfaceC21000g.a.d dVar;
        int i11;
        InterfaceC4280i.a aVar2;
        C20956E.a aVar3;
        int i12;
        C25613q c25613q;
        boolean z15;
        C19981l.m26525g(onBackClick, "onBackClick");
        C19981l.m26525g(onIsPrivateChanged, "onIsPrivateChanged");
        C19981l.m26525g(onDiscoverableByContactChanged, "onDiscoverableByContactChanged");
        C19981l.m26525g(onContactsCheckAllowedChanged, "onContactsCheckAllowedChanged");
        C19981l.m26525g(onRetry, "onRetry");
        C19981l.m26525g(onNextClick, "onNextClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-679949512);
        int i13 = i10 | (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | (c25613qMo31819i.mo31813c(z11) ? 32 : 16) | (c25613qMo31819i.mo31813c(z12) ? 256 : 128) | (c25613qMo31819i.mo31813c(z13) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31813c(z14) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(onBackClick) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onIsPrivateChanged) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(onDiscoverableByContactChanged) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(onContactsCheckAllowedChanged) ? 67108864 : 33554432) | (c25613qMo31819i.mo31797C(onRetry) ? 536870912 : 268435456);
        int i14 = c25613qMo31819i.mo31797C(onNextClick) ? 4 : 2;
        if ((i13 & 306783379) == 306783378 && (i14 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar4, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar5 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar5);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar2, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar2, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8193d2 = C5589f1.m8193d(aVar4, 1.0f);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8193d2, 0.0f, 0.0f, 0.0f, C5643x1.m8246b(C5640w1.a.m8242c(c25613qMo31819i).f19114g, c25613qMo31819i).mo8153a(), 7);
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar6 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar6, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar5);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar2, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar2, c25613qMo31819i);
            float f10 = 16;
            C0280C.f970a.m532f(C5589f1.m8203n(aVar4, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36388t), new C5559T0(f10, f10, f10, f10), C4303q.m6520s(c25613qMo31819i, R.string.navigate_up), C22898a.m29226a(), null, onBackClick, c25613qMo31819i, (i13 & 458752) | 1572912, 16);
            C25613q c25613q2 = c25613qMo31819i;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z14) {
                c25613q2.mo31810P(1301807011);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                m14753c((i13 >> 27) & 14, C5589f1.m8194e(new C5642x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f), onRetry, c25613q2);
                c25613q2.m31917Y(false);
                dVar = dVar2;
                aVar3 = aVar5;
                eVar = eVar2;
                i12 = 2;
                aVar2 = aVar4;
            } else {
                c25613q2.mo31810P(1302145190);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C3018i1.m4850c(new C5642x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), C3018i1.m4849b(c25613q2), true, true), C0953M.m1665f(c25613q2, R.dimen.margin_24), 0.0f, 2);
                C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar6, c25613q2, 0);
                int iHashCode3 = Long.hashCode(c25613q2.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q2.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8150h, c25613q2);
                c25613q2.mo31801G();
                if (c25613q2.f88052S) {
                    aVar = aVar5;
                    c25613q2.mo31802H(aVar);
                } else {
                    aVar = aVar5;
                    c25613q2.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a2, cVar, c25613q2);
                eVar = eVar2;
                C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613q2);
                C2533x.m4044f(iHashCode3, c25613q2, bVar, c25613q2, c26255a);
                dVar = dVar2;
                C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613q2);
                String strM6520s = C4303q.m6520s(c25613q2, R.string.amf_profile_privacysetup_title);
                C25665X c25665xM24823d = C0938x.m1640n(c25613q2).f36248b.m24823d(c25613q2);
                long j10 = C0938x.m1639m(c25613q2).f36216z;
                int i15 = 2;
                C23995S5.m30325b(strM6520s, C5550O0.m8152j(C5589f1.m8194e(aVar4, 1.0f), 0.0f, 0.0f, 0.0f, C10259o.f37668a, 7), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613q2, 48, 0, 131064);
                C23880C1.m30274a(C5589f1.m8195f(aVar4, C0953M.m1665f(c25613q2, R.dimen.line_divider_stroke)), 0.0f, C0938x.m1639m(c25613q2).f36167G, c25613q2, 0, 2);
                String strM6520s2 = C4303q.m6520s(c25613q2, R.string.social_profile_privacy_everyone);
                boolean z16 = !z10;
                c25613q2.mo31810P(860098456);
                int i16 = 3670016 & i13;
                boolean z17 = i16 == 1048576;
                Object objMo31795A = c25613q2.mo31795A();
                if (z17 || objMo31795A == c26305a) {
                    objMo31795A = new C0292O(onIsPrivateChanged, i15);
                    c25613q2.mo31830t(objMo31795A);
                }
                c25613q2.m31917Y(false);
                m14752b(strM6520s2, z16, (InterfaceC21222a) objMo31795A, c25613q2, 0);
                C23880C1.m30274a(C5589f1.m8195f(aVar4, C0953M.m1665f(c25613q2, R.dimen.line_divider_stroke)), 0.0f, C0938x.m1639m(c25613q2).f36167G, c25613q2, 0, 2);
                c25613q2 = c25613q2;
                String strM6520s3 = C4303q.m6520s(c25613q2, R.string.social_profile_privacy_selected_people);
                c25613q2.mo31810P(860114327);
                boolean z18 = i16 == 1048576;
                Object objMo31795A2 = c25613q2.mo31795A();
                if (z18 || objMo31795A2 == c26305a) {
                    i11 = 3;
                    objMo31795A2 = new C0293P(onIsPrivateChanged, i11);
                    c25613q2.mo31830t(objMo31795A2);
                } else {
                    i11 = 3;
                }
                c25613q2.m31917Y(false);
                m14752b(strM6520s3, z10, (InterfaceC21222a) objMo31795A2, c25613q2, (i13 << 3) & 112);
                C23880C1.m30274a(C5589f1.m8195f(aVar4, C0953M.m1665f(c25613q2, R.dimen.line_divider_stroke)), 0.0f, C0938x.m1639m(c25613q2).f36167G, c25613q2, 0, 2);
                String upperCase = C4303q.m6520s(c25613q2, R.string.amf_profile_privacy_friend_recommendation).toUpperCase(Locale.ROOT);
                C19981l.m26524f(upperCase, "toUpperCase(...)");
                C23995S5.m30325b(upperCase, C5550O0.m8152j(C5589f1.m8194e(aVar4, 1.0f), 0.0f, C10259o.f37669b, 0.0f, 0.0f, 13), C0938x.m1639m(c25613q2).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C0938x.m1640n(c25613q2).f36266t.m24823d(c25613q2), c25613q2, 48, 0, 131064);
                aVar2 = aVar4;
                aVar3 = aVar;
                m14754d(C4303q.m6520s(c25613q2, R.string.amf_profile_privacy_friend_recommendation_from_contact_title), C4303q.m6520s(c25613q2, R.string.amf_profile_privacy_friend_recommendation_from_contact_subtitle), z12, onContactsCheckAllowedChanged, c25613q2, (i13 & 896) | ((i13 >> 15) & 7168));
                i12 = 2;
                C23880C1.m30274a(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613q2, R.dimen.line_divider_stroke)), 0.0f, C0938x.m1639m(c25613q2).f36167G, c25613q2, 0, 2);
                m14751a(z11, onDiscoverableByContactChanged, c25613q2, ((i13 >> 18) & 112) | ((i13 >> 3) & 14));
                C23880C1.m30274a(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613q2, R.dimen.line_divider_stroke)), 0.0f, C0938x.m1639m(c25613q2).f36167G, c25613q2, 0, 2);
                C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613q2, R.dimen.default_padding)), c25613q2);
                c25613q2.m31917Y(true);
                c25613q2.m31917Y(false);
            }
            C25613q c25613q3 = c25613q2;
            InterfaceC21000g.a.d dVar3 = dVar;
            C20956E.a aVar7 = aVar3;
            int i17 = i12;
            C6152u1.m8442a(C4303q.m6520s(c25613q2, R.string.next), onNextClick, C5589f1.m8194e(C5550O0.m8148f(aVar2, C0953M.m1665f(c25613q2, R.dimen.default_padding)), 1.0f), null, C0938x.m1639m(c25613q2).f36202l, C0938x.m1639m(c25613q2).f36170J, C0938x.m1640n(c25613q2).f36258l, false, c25613q3, (i14 << 3) & 112, C13449BR.explanation);
            c25613q = c25613q3;
            c25613q.m31917Y(true);
            c25613q.mo31810P(-954985440);
            if (z13) {
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8193d(aVar2, 1.0f), C23396a.m29690a(c25613q, R.color.translucent_dark_30), C6981a0.f23513a);
                c25613q.mo31810P(-954978497);
                Object objMo31795A3 = c25613q.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = new C3423p(i17);
                    c25613q.mo31830t(objMo31795A3);
                }
                c25613q.m31917Y(false);
                InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM4886b, false, null, null, (InterfaceC21222a) objMo31795A3, 14);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode4 = Long.hashCode(c25613q.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613q.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM4801c, c25613q);
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar7);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613q);
                C2533x.m4044f(iHashCode4, c25613q, bVar, c25613q, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c4, dVar3, c25613q);
                C24218w3.m30442a(null, C7017y.f23608e, 0.0f, 0L, 0, 0.0f, c25613q, 48, 61);
                z15 = true;
                c25613q.m31917Y(true);
            } else {
                z15 = true;
            }
            c25613q.m31917Y(false);
            c25613q.m31917Y(z15);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, z11, z12, z13, z14, onBackClick, onIsPrivateChanged, onDiscoverableByContactChanged, onContactsCheckAllowedChanged, onRetry, onNextClick, i10) { // from class: cb.q0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f37687a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f37688b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f37689c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f37690d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f37691e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21222a f37692f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21233l f37693g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21233l f37694h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21233l f37695j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC21222a f37696k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ InterfaceC21222a f37697l;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a = this.f37696k;
                    InterfaceC21222a interfaceC21222a2 = this.f37697l;
                    C10276w0.m14755e(this.f37687a, this.f37688b, this.f37689c, this.f37690d, this.f37691e, this.f37692f, this.f37693g, this.f37694h, this.f37695j, interfaceC21222a, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
