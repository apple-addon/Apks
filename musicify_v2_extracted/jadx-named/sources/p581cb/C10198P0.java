package p581cb;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.audio.WavUtil;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p089E1.C0953M;
import p131G1.C1483c;
import p195J3.C2533x;
import p212K.C2942A0;
import p212K.C2980U;
import p212K.C3018i1;
import p212K.C3058w;
import p214K1.C3069a;
import p214K1.C3077i;
import p214K1.C3080l;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5064j;
import p368Rb.C5068n;
import p377S.C5550O0;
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
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23396a;
import p888u1.C23398c;
import p888u1.C23401f;
import p920w0.C23995S5;
import p920w0.C24218w3;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.AbstractC25684o;
import p985z1.C25654L;
import p985z1.C25665X;
import p985z1.C25672c;
import p985z1.InterfaceC25685p;

/* JADX INFO: renamed from: cb.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10198P0 {
    /* JADX INFO: renamed from: a */
    public static final void m14717a(final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(747205262);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.whats_new_legal_social);
            String strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.gdpr_button_title);
            long jM29690a = C23396a.m29690a(c25613qMo31819i, R.color.system_gray);
            long jM29690a2 = C23396a.m29690a(c25613qMo31819i, R.color.color_primary);
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36269w.m24822c(c25613qMo31819i).m24823d(c25613qMo31819i);
            c25613qMo31819i.mo31810P(-533594928);
            C25672c.b bVar = new C25672c.b();
            int iM32023h = bVar.m32023h(new C25654L(jM29690a, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE));
            try {
                bVar.m32018c(strM6520s + " ");
                Unit unit = Unit.f64582a;
                bVar.m32021f(iM32023h);
                c25613qMo31819i.mo31810P(-930082562);
                boolean z10 = (i11 & 14) == 4;
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new InterfaceC25685p() { // from class: cb.N0
                        @Override // p985z1.InterfaceC25685p
                        /* JADX INFO: renamed from: a */
                        public final void mo14716a(AbstractC25684o it) {
                            C19981l.m26525g(it, "it");
                            interfaceC21222a.invoke();
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                int iM32022g = bVar.m32022g(new AbstractC25684o.a("PRIVACY", null, (InterfaceC25685p) objMo31795A));
                try {
                    int iM32023h2 = bVar.m32023h(new C25654L(jM29690a2, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, C3077i.f9987b, (C6989e0) null, 61438));
                    try {
                        bVar.m32018c(strM6520s2);
                        bVar.m32021f(iM32023h2);
                        bVar.m32021f(iM32022g);
                        C25672c c25672cM32024i = bVar.m32024i();
                        c25613qMo31819i.m31917Y(false);
                        C4276e.a aVar = InterfaceC4274c.a.f14532m;
                        InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                        InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8194e(aVar2, 1.0f), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 0.0f, 13);
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, c25613qMo31819i, 48);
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
                        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                        C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                        C2942A0.m4779a(C23398c.m29691a(R.drawable.ic_welcome_privacy, c25613qMo31819i, 6), null, C5550O0.m8152j(aVar2, 0.0f, 0.0f, 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.smaller_margin_4), 7), null, null, 0.0f, null, c25613qMo31819i, 56, 120);
                        C23995S5.m30326c(c25672cM32024i, C5550O0.m8150h(aVar2, 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.smaller_margin_12), 1), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, C25665X.m31994a(c25665xM24823d, 0L, C10254m.f37646a, null, null, 0L, null, 0, 0L, null, null, 0, 16777213), c25613qMo31819i, 0, 0, 262140);
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(true);
                    } catch (Throwable th2) {
                        bVar.m32021f(iM32023h2);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    bVar.m32021f(iM32022g);
                    throw th3;
                }
            } catch (Throwable th4) {
                bVar.m32021f(iM32023h);
                throw th4;
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.O0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C10198P0.m14717a(interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14718b(final String name, final String handle, final Comparable comparable, final boolean z10, final InterfaceC21222a onDismissClick, final InterfaceC21222a onNextClick, final InterfaceC21222a onPrivacyLinkClick, final InterfaceC21222a onPhotoClick, final InterfaceC21233l onNameChange, final InterfaceC21233l onHandleChange, final InterfaceC21237p onValidityChanged, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C19981l.m26525g(name, "name");
        C19981l.m26525g(handle, "handle");
        C19981l.m26525g(onDismissClick, "onDismissClick");
        C19981l.m26525g(onNextClick, "onNextClick");
        C19981l.m26525g(onPrivacyLinkClick, "onPrivacyLinkClick");
        C19981l.m26525g(onPhotoClick, "onPhotoClick");
        C19981l.m26525g(onNameChange, "onNameChange");
        C19981l.m26525g(onHandleChange, "onHandleChange");
        C19981l.m26525g(onValidityChanged, "onValidityChanged");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(664959363);
        int i11 = i10 | (c25613qMo31819i.mo31809O(name) ? 4 : 2) | (c25613qMo31819i.mo31809O(handle) ? 32 : 16) | (c25613qMo31819i.mo31797C(comparable) ? 256 : 128) | (c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onDismissClick) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(onNextClick) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onPrivacyLinkClick) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(onPhotoClick) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(onNameChange) ? 67108864 : 33554432) | (c25613qMo31819i.mo31797C(onHandleChange) ? 536870912 : 268435456);
        if ((306783379 & i11) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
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
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8193d, 0.0f, 0.0f, 0.0f, C5643x1.m8246b(C5640w1.a.m8242c(c25613qMo31819i).f19114g, c25613qMo31819i).mo8153a(), 7);
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar3 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar3, c25613qMo31819i, 0);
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
            InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(C5589f1.m8194e(aVar, 1.0f), C10200Q0.f37358a);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8148f, c25613qMo31819i);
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
            C0280C.f970a.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36388t), null, C4303q.m6520s(c25613qMo31819i, R.string.ax_close_button), C23401f.m29694b(R.drawable.navbar_close, c25613qMo31819i, 54), null, onDismissClick, c25613qMo31819i, ((i11 << 3) & 458752) | 1572864, 18);
            c25613qMo31819i.m31917Y(true);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C3018i1.m4850c(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), C3018i1.m4849b(c25613qMo31819i), true, true), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), 0.0f, 2);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar3, c25613qMo31819i, 0);
            int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613qMo31819i);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.amf_profile_setup_title);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36248b.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(strM6520s, C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, 0.0f, 0.0f, C10200Q0.f37359b, 7), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 48, 0, 131064);
            int i12 = i11 >> 15;
            C10279y.m14756a(name, handle, comparable, onNameChange, onHandleChange, onPhotoClick, onValidityChanged, C5589f1.m8194e(aVar, 1.0f), c25613qMo31819i, (i11 & 14) | 12582912 | (i11 & 112) | (i11 & 896) | (i12 & 7168) | (i12 & 57344) | ((i11 >> 6) & 458752) | 1572864);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c25613qMo31819i);
            m14717a(onPrivacyLinkClick, c25613qMo31819i, (i11 >> 18) & 14);
            C6152u1.m8442a(C4303q.m6520s(c25613qMo31819i, R.string.btn_continue_find_contacts), onNextClick, C5589f1.m8194e(C5550O0.m8150h(aVar, 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 1), 1.0f), null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36202l, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36170J, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36258l, false, c25613qMo31819i, (i11 >> 12) & 112, C13449BR.explanation);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
            c25613q.m31917Y(true);
            c25613q.mo31810P(-937914130);
            if (z10) {
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), C23396a.m29690a(c25613q, R.color.translucent_dark_30), C6981a0.f23513a);
                c25613q.mo31810P(-937907187);
                Object objMo31795A = c25613q.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C5064j(5);
                    c25613q.mo31830t(objMo31795A);
                }
                c25613q.m31917Y(false);
                InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM4886b, false, null, null, (InterfaceC21222a) objMo31795A, 14);
                InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode5 = Long.hashCode(c25613q.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613q.m31912T();
                InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iM4801c, c25613q);
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar2);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d3, cVar, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T5, eVar, c25613q);
                C2533x.m4044f(iHashCode5, c25613q, bVar, c25613q, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c5, dVar, c25613q);
                C24218w3.m30442a(null, C7017y.f23608e, 0.0f, 0L, 0, 0.0f, c25613q, 48, 61);
                c25613q = c25613q;
                c25613q.m31917Y(true);
            }
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(name, handle, comparable, z10, onDismissClick, onNextClick, onPrivacyLinkClick, onPhotoClick, onNameChange, onHandleChange, onValidityChanged, i10) { // from class: cb.M0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f37337a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f37338b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Comparable f37339c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f37340d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21222a f37341e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21222a f37342f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21222a f37343g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21222a f37344h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21233l f37345j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC21233l f37346k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ InterfaceC21237p f37347l;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21233l interfaceC21233l = this.f37346k;
                    InterfaceC21237p interfaceC21237p = this.f37347l;
                    C10198P0.m14718b(this.f37337a, this.f37338b, this.f37339c, this.f37340d, this.f37341e, this.f37342f, this.f37343g, this.f37344h, this.f37345j, interfaceC21233l, interfaceC21237p, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
