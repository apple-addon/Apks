package p581cb;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2448C;
import p195J3.C2505j;
import p195J3.C2533x;
import p212K.C2980U;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p335Q.InterfaceC4709k;
import p368Rb.C5068n;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p438V0.AbstractC7014v;
import p438V0.C6972S;
import p438V0.C6997i0;
import p438V0.C7017y;
import p503Y5.C7935r;
import p518Z0.AbstractC8041c;
import p539a0.C8365h;
import p558b0.C9608J;
import p558b0.C9638T0;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23396a;
import p888u1.C23398c;
import p920w0.C23877B5;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p920w0.C24206u5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: cb.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10279y {
    /* JADX INFO: renamed from: a */
    public static final void m14756a(final String name, final String handle, final Comparable comparable, final InterfaceC21233l onNameChange, InterfaceC21233l interfaceC21233l, final InterfaceC21222a onPhotoClick, final InterfaceC21237p onValidityChanged, final InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC21233l onHandleChange = interfaceC21233l;
        C19981l.m26525g(name, "name");
        C19981l.m26525g(handle, "handle");
        C19981l.m26525g(onNameChange, "onNameChange");
        C19981l.m26525g(onHandleChange, "onHandleChange");
        C19981l.m26525g(onPhotoClick, "onPhotoClick");
        C19981l.m26525g(onValidityChanged, "onValidityChanged");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-867895002);
        int i11 = (c25613qMo31819i.mo31809O(name) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(handle) ? 32 : 16) | (c25613qMo31819i.mo31797C(comparable) ? 256 : 128);
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onNameChange) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onHandleChange) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onPhotoClick) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onValidityChanged) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 8388608 : 4194304;
        }
        if ((4793491 & i11) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(-185773522);
            int i12 = 3670016 & i11;
            int i13 = i11 & 14;
            int i14 = i11 & 112;
            boolean z10 = (i12 == 1048576) | (i13 == 4) | (i14 == 32);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = new C10273v(onValidityChanged, name, handle, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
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
            m14757b(comparable, onPhotoClick, c25613qMo31819i, ((i11 >> 6) & 14) | ((i11 >> 12) & 112));
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            C0953M.m1662c(C5589f1.m8195f(aVar2, C10281z.f37769b), c25613qMo31819i);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.account_edit_hint_name);
            C9638T0 c9638t0 = new C9638T0(2, 1, 0, 122);
            InterfaceC4280i interfaceC4280iM8194e2 = C5589f1.m8194e(aVar2, 1.0f);
            c25613qMo31819i.mo31810P(544193453);
            boolean z11 = (i14 == 32) | ((i11 & 7168) == 2048) | (i12 == 1048576);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: cb.p
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        String newValue = (String) obj;
                        C19981l.m26525g(newValue, "newValue");
                        String strSubstring = newValue.substring(0, newValue.offsetByCodePoints(0, Math.min(64, newValue.codePointCount(0, newValue.length()))));
                        C19981l.m26524f(strSubstring, "substring(...)");
                        onNameChange.invoke(strSubstring);
                        onValidityChanged.invoke(Boolean.valueOf(strSubstring.length() > 0), Boolean.valueOf(handle.length() > 0));
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            int i15 = i11;
            m14758c(name, (InterfaceC21233l) objMo31795A2, strM6520s, interfaceC4280iM8194e2, null, c9638t0, c25613qMo31819i, i13 | 3072, 16);
            C0953M.m1662c(C5589f1.m8195f(aVar2, C10281z.f37770c), c25613qMo31819i);
            String strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.account_edit_hint_nickname);
            C9638T0 c9638t1 = new C9638T0(0, 1, 0, 122);
            InterfaceC4280i interfaceC4280iM8194e3 = C5589f1.m8194e(aVar2, 1.0f);
            c25613qMo31819i.mo31810P(544220684);
            boolean z12 = (i12 == 1048576) | ((i15 & 57344) == 16384) | (i13 == 4);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A3 == c26305a) {
                onHandleChange = interfaceC21233l;
                objMo31795A3 = new C10263q(onHandleChange, onValidityChanged, name);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                onHandleChange = interfaceC21233l;
            }
            c25613qMo31819i.m31917Y(false);
            m14758c(handle, (InterfaceC21233l) objMo31795A3, strM6520s2, interfaceC4280iM8194e3, C10221b.f37477a, c9638t1, c25613qMo31819i, ((i15 >> 3) & 14) | 27648, 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC21233l interfaceC21233l2 = onHandleChange;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.r
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21237p interfaceC21237p = onValidityChanged;
                    InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
                    C10279y.m14756a(name, handle, comparable, onNameChange, interfaceC21233l2, onPhotoClick, interfaceC21237p, interfaceC4280i2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14757b(final Comparable comparable, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC21000g.a.e eVar;
        InterfaceC21000g.a.C26255a c26255a;
        C25613q c25613q;
        InterfaceC21000g.a.c cVar;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-698849450);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(comparable) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            C6972S c6972sM9464g = AbstractC7014v.a.m9464g(C10076o.m14390t(new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.monogram_gradient_end)), new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.monogram_gradient_start))), 0.0f, 0.0f, 14);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM4885a = C3058w.m4885a(C3300f.m5179f(C5589f1.m8203n(aVar, C10281z.f37768a), C8365h.f29043a), c6972sM9464g, null, 6);
            c25613qMo31819i.mo31810P(-1994178059);
            boolean z10 = (i11 & 112) == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10267s(0, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM4885a, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar2, c25613qMo31819i);
            InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar2, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a2);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1923957351);
            if (comparable != null) {
                eVar = eVar2;
                c26255a = c26255a2;
                c25613q = c25613qMo31819i;
                cVar = cVar2;
                C7935r.m10399b(comparable, C4303q.m6520s(c25613qMo31819i, R.string.profile_picture), C5589f1.m8193d(aVar, 1.0f), InterfaceC20527k.a.f66630a, null, c25613q, (i11 & 14) | 1573248, 4024);
            } else {
                eVar = eVar2;
                c26255a = c26255a2;
                c25613q = c25613qMo31819i;
                cVar = cVar2;
            }
            c25613q.m31917Y(false);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613q, 48);
            int iHashCode2 = Long.hashCode(c25613q.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar, c25613q);
            c25613q.mo31801G();
            if (c25613q.f88052S) {
                c25613q.mo31802H(aVar2);
            } else {
                c25613q.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613q);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613q);
            C2533x.m4044f(iHashCode2, c25613q, bVar, c25613q, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613q);
            AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(R.drawable.social_camera_glyph, c25613q, 6);
            String strM6520s = C4303q.m6520s(c25613q, R.string.select_profile_photo_dialog_title);
            long j10 = C7017y.f23608e;
            C23984R1.m30321b(abstractC8041cM29691a, strM6520s, null, j10, c25613q, 3080, 4);
            C23995S5.m30325b(C4303q.m6520s(c25613q, R.string.add_photo), null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36271y.m24823d(c25613q), c25613q, C13449BR.showDescription, 0, 131066);
            c25613q.m31917Y(true);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.t
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C10279y.m14757b(comparable, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m14758c(String str, InterfaceC21233l interfaceC21233l, String str2, InterfaceC4280i interfaceC4280i, C1852h c1852h, C9638T0 c9638t0, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        InterfaceC21233l interfaceC21233l2;
        String str3;
        InterfaceC4280i interfaceC4280i2;
        C1852h c1852h2;
        C1852h c1852h3;
        Object objM3855d;
        C25613q c25613q;
        C1852h c1852h4;
        C25550S0 c25550s0M31919a0;
        int i13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1697229191);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            interfaceC21233l2 = interfaceC21233l;
            i12 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? 32 : 16;
        } else {
            interfaceC21233l2 = interfaceC21233l;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            str3 = str2;
            i12 |= c25613qMo31819i.mo31809O(str3) ? 256 : 128;
        } else {
            str3 = str2;
        }
        if ((i10 & 3072) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            interfaceC4280i2 = interfaceC4280i;
        }
        int i14 = i11 & 16;
        if (i14 == 0) {
            if ((i10 & 24576) == 0) {
                c1852h2 = c1852h;
                i12 |= c25613qMo31819i.mo31797C(c1852h2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((196608 & i10) != 0) {
                if (c25613qMo31819i.mo31809O(c9638t0)) {
                    i13 = 131072;
                } else {
                    i13 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i13;
            }
            if ((74899 & i12) == 74898 || !c25613qMo31819i.mo31820j()) {
                if (i14 != 0) {
                    c1852h3 = null;
                } else {
                    c1852h3 = c1852h2;
                }
                c25613qMo31819i.mo31810P(-1607157859);
                C23877B5 c23877b5 = C23877B5.f79771a;
                long j10 = C7017y.f23611h;
                C25519E1 c25519e1 = C5068n.f17225d;
                C1852h c1852h5 = c1852h3;
                int i15 = i12;
                C24206u5 c24206u5M30264d = C23877B5.m30264d(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, j10, j10, 0L, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36167G, 0L, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A, 0L, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A, c25613qMo31819i, 2122311372, 4047);
                objM3855d = C2448C.m3855d(246298442, c25613qMo31819i, false);
                if (objM3855d == InterfaceC25604n.a.f87992a) {
                    objM3855d = C2505j.m3997c(c25613qMo31819i);
                }
                InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objM3855d;
                c25613qMo31819i.m31917Y(false);
                C9608J.m13972b(str, interfaceC21233l2, interfaceC4280i2, false, C25665X.m31994a(((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214), c9638t0, null, true, 0, 0, null, null, interfaceC4709k, new C6997i0(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J), C1853i.m3073c(-1559532324, true, new C10277x(str, interfaceC4709k, c1852h5, c24206u5M30264d, str3), c25613qMo31819i), c25613qMo31819i, (i15 & 14) | 100663296 | (i15 & 112) | ((i15 >> 3) & 896) | (3670016 & (i15 << 3)), 199680, 7832);
                c25613q = c25613qMo31819i;
                c1852h4 = c1852h5;
            } else {
                c25613qMo31819i.mo31803I();
                c25613q = c25613qMo31819i;
                c1852h4 = c1852h2;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C10271u(str, interfaceC21233l, str2, interfaceC4280i, c1852h4, c9638t0, i10, i11);
            }
        }
        i12 |= 24576;
        c1852h2 = c1852h;
        if ((196608 & i10) != 0) {
            if (c25613qMo31819i.mo31809O(c9638t0)) {
                i13 = 131072;
            } else {
                i13 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i13;
        }
        if ((74899 & i12) == 74898) {
            if (i14 != 0) {
                c1852h3 = null;
            } else {
                c1852h3 = c1852h2;
            }
            c25613qMo31819i.mo31810P(-1607157859);
            C23877B5 c23877b6 = C23877B5.f79771a;
            long j11 = C7017y.f23611h;
            C25519E1 c25519e2 = C5068n.f17225d;
            C1852h c1852h6 = c1852h3;
            int i16 = i12;
            C24206u5 c24206u5M30264d2 = C23877B5.m30264d(((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, j11, j11, 0L, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36167G, 0L, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, c25613qMo31819i, 2122311372, 4047);
            objM3855d = C2448C.m3855d(246298442, c25613qMo31819i, false);
            if (objM3855d == InterfaceC25604n.a.f87992a) {
                objM3855d = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k2 = (InterfaceC4709k) objM3855d;
            c25613qMo31819i.m31917Y(false);
            C9608J.m13972b(str, interfaceC21233l2, interfaceC4280i2, false, C25665X.m31994a(((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214), c9638t0, null, true, 0, 0, null, null, interfaceC4709k2, new C6997i0(((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36170J), C1853i.m3073c(-1559532324, true, new C10277x(str, interfaceC4709k2, c1852h6, c24206u5M30264d2, str3), c25613qMo31819i), c25613qMo31819i, (i16 & 14) | 100663296 | (i16 & 112) | ((i16 >> 3) & 896) | (3670016 & (i16 << 3)), 199680, 7832);
            c25613q = c25613qMo31819i;
            c1852h4 = c1852h6;
        } else {
            if (i14 != 0) {
                c1852h3 = null;
            } else {
                c1852h3 = c1852h2;
            }
            c25613qMo31819i.mo31810P(-1607157859);
            C23877B5 c23877b7 = C23877B5.f79771a;
            long j12 = C7017y.f23611h;
            C25519E1 c25519e3 = C5068n.f17225d;
            C1852h c1852h7 = c1852h3;
            int i17 = i12;
            C24206u5 c24206u5M30264d3 = C23877B5.m30264d(((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36216z, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36216z, j12, j12, 0L, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36167G, 0L, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36170J, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36161A, 0L, 0L, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36216z, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36161A, c25613qMo31819i, 2122311372, 4047);
            objM3855d = C2448C.m3855d(246298442, c25613qMo31819i, false);
            if (objM3855d == InterfaceC25604n.a.f87992a) {
                objM3855d = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k3 = (InterfaceC4709k) objM3855d;
            c25613qMo31819i.m31917Y(false);
            C9608J.m13972b(str, interfaceC21233l2, interfaceC4280i2, false, C25665X.m31994a(((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36216z, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214), c9638t0, null, true, 0, 0, null, null, interfaceC4709k3, new C6997i0(((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36170J), C1853i.m3073c(-1559532324, true, new C10277x(str, interfaceC4709k3, c1852h7, c24206u5M30264d3, str3), c25613qMo31819i), c25613qMo31819i, (i17 & 14) | 100663296 | (i17 & 112) | ((i17 >> 3) & 896) | (3670016 & (i17 << 3)), 199680, 7832);
            c25613q = c25613qMo31819i;
            c1852h4 = c1852h7;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10271u(str, interfaceC21233l, str2, interfaceC4280i, c1852h4, c9638t0, i10, i11);
        }
    }
}
