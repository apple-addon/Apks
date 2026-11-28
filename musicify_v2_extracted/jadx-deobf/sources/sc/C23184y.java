package sc;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableString;
import android.widget.ImageView;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p032Ba.C0299W;
import p067D1.C0761p;
import p089E1.C0953M;
import p112F3.C1255m;
import p118F9.C1365k;
import p149Gj.C1708A;
import p151H0.C1852h;
import p170I.C2044B0;
import p195J3.C2533x;
import p212K.C2942A0;
import p212K.C2949E;
import p214K1.C3076h;
import p228Kf.C3300f;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p343Q7.C4743b;
import p358R1.C4926e;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p377S.C5649z1;
import p389Sb.C5858F0;
import p397T.C6218a;
import p438V0.C7017y;
import p518Z0.AbstractC8041c;
import p539a0.C8364g;
import p539a0.C8365h;
import p561b3.C9767j;
import p581cb.C10173D;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p797oc.C21181b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23396a;
import p888u1.C23398c;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: sc.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23184y {
    /* JADX INFO: renamed from: a */
    public static final void m29477a(final String str, InterfaceC4280i interfaceC4280i, final int i10, InterfaceC25604n interfaceC25604n, final int i11) {
        final InterfaceC4280i modifier = interfaceC4280i;
        C19981l.m26525g(modifier, "modifier");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2054919818);
        int i12 = i11 | (c25613qMo31819i.mo31809O(str) ? 4 : 2);
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 32 : 16;
        }
        int i13 = i12 | (c25613qMo31819i.mo31809O(modifier) ? 256 : 128);
        if ((i13 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(i10, c25613qMo31819i, (i13 >> 3) & 14);
            InterfaceC20527k.a.C26251a c26251a = InterfaceC20527k.a.f66630a;
            if (str == null || C1708A.m2860Q(str)) {
                c25613qMo31819i.mo31810P(-153695273);
                C2942A0.m4779a(abstractC8041cM29691a, null, interfaceC4280i, null, c26251a, 0.0f, null, c25613qMo31819i, 24632 | (i13 & 896), 104);
                modifier = interfaceC4280i;
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-153506576);
                C5858F0.m8328a(modifier, 0.0f, str, null, null, c26251a, null, null, 0, null, abstractC8041cM29691a, null, null, c25613qMo31819i, ((i13 >> 6) & 14) | 196608 | ((i13 << 6) & 896), 8, 7130);
                c25613qMo31819i.m31917Y(false);
                modifier = interfaceC4280i;
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.x
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    int i14 = i10;
                    InterfaceC4280i interfaceC4280i2 = modifier;
                    C23184y.m29477a(str, interfaceC4280i2, i14, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:70:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x015e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0191  */
    /* JADX WARN: Code duplicated, block: B:75:0x0195  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x0209 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0215  */
    /* JADX WARN: Code duplicated, block: B:87:0x021c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0254  */
    /* JADX WARN: Code duplicated, block: B:90:0x0258  */
    /* JADX WARN: Code duplicated, block: B:93:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:97:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m29478b(String str, boolean z10, boolean z11, String str2, C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        String str3;
        int i13;
        boolean z12;
        int i14;
        int i15;
        int i16;
        String str4;
        int i17;
        int i18;
        boolean z13;
        C23176q c23176q;
        String str5;
        C20956E.a aVar;
        InterfaceC21000g.a.c cVar;
        InterfaceC21000g.a.e eVar;
        InterfaceC21000g.a.b bVar;
        InterfaceC21000g.a.C26255a c26255a;
        InterfaceC21000g.a.d dVar;
        String str6;
        boolean z14;
        String str7;
        String str8;
        String str9;
        final String str10;
        final String str11;
        final boolean z15;
        final boolean z16;
        C25550S0 c25550s0M31919a0;
        int i19;
        final C1852h c1852h2 = c1852h;
        InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1610711315);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(aVar2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                str3 = str;
                i12 |= c25613qMo31819i.mo31809O(str3) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & C13449BR.showDescription) == 0) {
                    z12 = z10;
                    if (c25613qMo31819i.mo31813c(z12)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i12 | 3072;
                i16 = i11 & 16;
                if (i16 != 0) {
                    if ((i10 & 24576) == 0) {
                        str4 = str2;
                        if (c25613qMo31819i.mo31809O(str4)) {
                            i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i15 |= i17;
                    }
                    if ((196608 & i10) == 0) {
                        if (c25613qMo31819i.mo31797C(c1852h2)) {
                            i19 = 131072;
                        } else {
                            i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i15 |= i19;
                    }
                    i18 = i15;
                    if ((74899 & i18) == 74898 || !c25613qMo31819i.mo31820j()) {
                        if (i20 != 0) {
                            str3 = null;
                        }
                        if (i13 != 0) {
                            z13 = true;
                        } else {
                            z13 = z12;
                        }
                        if (i16 != 0) {
                            str4 = null;
                        }
                        c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                        InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                        str5 = str3;
                        int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM5179f, c25613qMo31819i);
                        InterfaceC21000g.f68439I.getClass();
                        aVar = InterfaceC21000g.a.f68441b;
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        cVar = InterfaceC21000g.a.f68445f;
                        C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
                        eVar = InterfaceC21000g.a.f68444e;
                        C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        bVar = InterfaceC21000g.a.f68446g;
                        C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
                        c26255a = InterfaceC21000g.a.f68447h;
                        C25528H1.m31691b(c25613qMo31819i, c26255a);
                        dVar = InterfaceC21000g.a.f68443d;
                        C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
                        str6 = str4;
                        z14 = z13;
                        m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                        c25613qMo31819i.mo31810P(-219945627);
                        InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar2, 1.0f);
                        float f10 = C21181b.f69025s;
                        InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8194e, 0.0f, f10, f10, 0.0f, 9);
                        InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                        int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                        C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                        C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                        float f11 = C21181b.f69024r;
                        InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar2, f11);
                        InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                        int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8203n, c25613qMo31819i);
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d3, cVar, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
                        C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                        C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
                        m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f11 * 0.6f), c25613qMo31819i);
                        C1365k.m2303g(c25613qMo31819i, true, true, false);
                        InterfaceC4280i interfaceC4280iM8194e2 = C5589f1.m8194e(aVar2, 1.0f);
                        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                        int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8194e2, c25613qMo31819i);
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613qMo31819i);
                        C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                        C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613qMo31819i);
                        c25613qMo31819i.mo31810P(-1658717228);
                        if (z14 || str5 == null) {
                            str7 = str5;
                        } else {
                            str7 = str5;
                            m29483g(str7, c25613qMo31819i, (i18 >> 3) & 14);
                        }
                        c25613qMo31819i.m31917Y(false);
                        if (str6 != null) {
                            c25613qMo31819i.mo31810P(119543366);
                            float f12 = C21181b.f68985F;
                            C0953M.m1662c(C5589f1.m8195f(aVar2, f12), c25613qMo31819i);
                            InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f12);
                            InterfaceC20508a0 interfaceC20508a0M8225d4 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                            int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
                            InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
                            InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iM8148f, c25613qMo31819i);
                            c25613qMo31819i.mo31801G();
                            String str12 = str7;
                            if (c25613qMo31819i.f88052S) {
                                c25613qMo31819i.mo31802H(aVar);
                            } else {
                                c25613qMo31819i.mo31828r();
                            }
                            C25528H1.m31692c(interfaceC20508a0M8225d4, cVar, c25613qMo31819i);
                            C25528H1.m31692c(interfaceC25533J0M31912T5, eVar, c25613qMo31819i);
                            C2533x.m4044f(iHashCode5, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                            C25528H1.m31692c(interfaceC4280iM6435c5, dVar, c25613qMo31819i);
                            str9 = str6;
                            str8 = str12;
                            C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                            c25613qMo31819i = c25613qMo31819i;
                            c25613qMo31819i.m31917Y(true);
                            C0953M.m1662c(C5589f1.m8195f(aVar2, f12), c25613qMo31819i);
                            c25613qMo31819i.m31917Y(false);
                            c1852h2 = c1852h;
                        } else {
                            str8 = str7;
                            str9 = str6;
                            c25613qMo31819i.mo31810P(120401074);
                            c1852h2 = c1852h;
                            C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                        }
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(true);
                        str10 = str8;
                        str11 = str9;
                        z15 = true;
                        z16 = z14;
                    } else {
                        c25613qMo31819i.mo31803I();
                        str11 = str4;
                        str10 = str3;
                        z16 = z12;
                        z15 = z11;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.r
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i10 | 1);
                                C1852h c1852h3 = c1852h2;
                                C23184y.m29478b(str10, z16, z15, str11, c1852h3, (InterfaceC25604n) obj, iM16738m, i11);
                                return Unit.f64582a;
                            }
                        };
                    }
                }
                i15 = i12 | 27648;
                str4 = str2;
                if ((196608 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(c1852h2)) {
                        i19 = 131072;
                    } else {
                        i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i15 |= i19;
                }
                i18 = i15;
                if ((74899 & i18) == 74898) {
                    if (i20 != 0) {
                        str3 = null;
                    }
                    if (i13 != 0) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    if (i16 != 0) {
                        str4 = null;
                    }
                    c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                    InterfaceC4280i interfaceC4280iM5179f2 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                    InterfaceC20508a0 interfaceC20508a0M8225d5 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                    str5 = str3;
                    int iHashCode6 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280iM5179f2, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    cVar = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(interfaceC20508a0M8225d5, cVar, c25613qMo31819i);
                    eVar = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T6, eVar, c25613qMo31819i);
                    Integer numValueOf2 = Integer.valueOf(iHashCode6);
                    bVar = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf2, bVar);
                    c26255a = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a);
                    dVar = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c6, dVar, c25613qMo31819i);
                    str6 = str4;
                    z14 = z13;
                    m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                    c25613qMo31819i.mo31810P(-219945627);
                    InterfaceC4280i interfaceC4280iM8194e3 = C5589f1.m8194e(aVar2, 1.0f);
                    float f13 = C21181b.f69025s;
                    InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(interfaceC4280iM8194e3, 0.0f, f13, f13, 0.0f, 9);
                    InterfaceC20508a0 interfaceC20508a0M8225d6 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                    int iHashCode7 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T7 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c7 = C4279h.m6435c(interfaceC4280iM8152j2, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d6, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T7, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode7, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c7, dVar, c25613qMo31819i);
                    float f14 = C21181b.f69024r;
                    InterfaceC4280i interfaceC4280iM8203n2 = C5589f1.m8203n(aVar2, f14);
                    InterfaceC20508a0 interfaceC20508a0M8225d7 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                    int iHashCode8 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T8 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c8 = C4279h.m6435c(interfaceC4280iM8203n2, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d7, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T8, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode8, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c8, dVar, c25613qMo31819i);
                    m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f14 * 0.6f), c25613qMo31819i);
                    C1365k.m2303g(c25613qMo31819i, true, true, false);
                    InterfaceC4280i interfaceC4280iM8194e4 = C5589f1.m8194e(aVar2, 1.0f);
                    C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                    int iHashCode9 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T9 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c9 = C4279h.m6435c(interfaceC4280iM8194e4, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T9, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode9, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c9, dVar, c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-1658717228);
                    if (z14) {
                        str7 = str5;
                    } else {
                        str7 = str5;
                    }
                    c25613qMo31819i.m31917Y(false);
                    if (str6 != null) {
                        c25613qMo31819i.mo31810P(119543366);
                        float f15 = C21181b.f68985F;
                        C0953M.m1662c(C5589f1.m8195f(aVar2, f15), c25613qMo31819i);
                        InterfaceC4280i interfaceC4280iM8148f2 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f15);
                        InterfaceC20508a0 interfaceC20508a0M8225d8 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                        int iHashCode10 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T10 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c10 = C4279h.m6435c(interfaceC4280iM8148f2, c25613qMo31819i);
                        c25613qMo31819i.mo31801G();
                        String str13 = str7;
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d8, cVar, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T10, eVar, c25613qMo31819i);
                        C2533x.m4044f(iHashCode10, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                        C25528H1.m31692c(interfaceC4280iM6435c10, dVar, c25613qMo31819i);
                        str9 = str6;
                        str8 = str13;
                        C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(true);
                        C0953M.m1662c(C5589f1.m8195f(aVar2, f15), c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                        c1852h2 = c1852h;
                    } else {
                        str8 = str7;
                        str9 = str6;
                        c25613qMo31819i.mo31810P(120401074);
                        c1852h2 = c1852h;
                        C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(true);
                    str10 = str8;
                    str11 = str9;
                    z15 = true;
                    z16 = z14;
                } else {
                    if (i20 != 0) {
                        str3 = null;
                    }
                    if (i13 != 0) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    if (i16 != 0) {
                        str4 = null;
                    }
                    c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                    InterfaceC4280i interfaceC4280iM5179f3 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                    InterfaceC20508a0 interfaceC20508a0M8225d9 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                    str5 = str3;
                    int iHashCode11 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T11 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c11 = C4279h.m6435c(interfaceC4280iM5179f3, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    cVar = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(interfaceC20508a0M8225d9, cVar, c25613qMo31819i);
                    eVar = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T11, eVar, c25613qMo31819i);
                    Integer numValueOf3 = Integer.valueOf(iHashCode11);
                    bVar = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf3, bVar);
                    c26255a = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a);
                    dVar = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c11, dVar, c25613qMo31819i);
                    str6 = str4;
                    z14 = z13;
                    m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                    c25613qMo31819i.mo31810P(-219945627);
                    InterfaceC4280i interfaceC4280iM8194e5 = C5589f1.m8194e(aVar2, 1.0f);
                    float f16 = C21181b.f69025s;
                    InterfaceC4280i interfaceC4280iM8152j3 = C5550O0.m8152j(interfaceC4280iM8194e5, 0.0f, f16, f16, 0.0f, 9);
                    InterfaceC20508a0 interfaceC20508a0M8225d10 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                    int iHashCode12 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T12 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c12 = C4279h.m6435c(interfaceC4280iM8152j3, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d10, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T12, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode12, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c12, dVar, c25613qMo31819i);
                    float f17 = C21181b.f69024r;
                    InterfaceC4280i interfaceC4280iM8203n3 = C5589f1.m8203n(aVar2, f17);
                    InterfaceC20508a0 interfaceC20508a0M8225d11 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                    int iHashCode13 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T13 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c13 = C4279h.m6435c(interfaceC4280iM8203n3, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d11, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T13, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode13, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c13, dVar, c25613qMo31819i);
                    m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f17 * 0.6f), c25613qMo31819i);
                    C1365k.m2303g(c25613qMo31819i, true, true, false);
                    InterfaceC4280i interfaceC4280iM8194e6 = C5589f1.m8194e(aVar2, 1.0f);
                    C5647z c5647zM8244a3 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                    int iHashCode14 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T14 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c14 = C4279h.m6435c(interfaceC4280iM8194e6, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a3, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T14, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode14, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c14, dVar, c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-1658717228);
                    if (z14) {
                        str7 = str5;
                    } else {
                        str7 = str5;
                    }
                    c25613qMo31819i.m31917Y(false);
                    if (str6 != null) {
                        c25613qMo31819i.mo31810P(119543366);
                        float f18 = C21181b.f68985F;
                        C0953M.m1662c(C5589f1.m8195f(aVar2, f18), c25613qMo31819i);
                        InterfaceC4280i interfaceC4280iM8148f3 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f18);
                        InterfaceC20508a0 interfaceC20508a0M8225d12 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                        int iHashCode15 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T15 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c15 = C4279h.m6435c(interfaceC4280iM8148f3, c25613qMo31819i);
                        c25613qMo31819i.mo31801G();
                        String str14 = str7;
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d12, cVar, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T15, eVar, c25613qMo31819i);
                        C2533x.m4044f(iHashCode15, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                        C25528H1.m31692c(interfaceC4280iM6435c15, dVar, c25613qMo31819i);
                        str9 = str6;
                        str8 = str14;
                        C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(true);
                        C0953M.m1662c(C5589f1.m8195f(aVar2, f18), c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                        c1852h2 = c1852h;
                    } else {
                        str8 = str7;
                        str9 = str6;
                        c25613qMo31819i.mo31810P(120401074);
                        c1852h2 = c1852h;
                        C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(true);
                    str10 = str8;
                    str11 = str9;
                    z15 = true;
                    z16 = z14;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.r
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C1852h c1852h3 = c1852h2;
                            C23184y.m29478b(str10, z16, z15, str11, c1852h3, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= C13449BR.showDescription;
            z12 = z10;
            i15 = i12 | 3072;
            i16 = i11 & 16;
            if (i16 != 0) {
                if ((i10 & 24576) == 0) {
                    str4 = str2;
                    if (c25613qMo31819i.mo31809O(str4)) {
                        i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i15 |= i17;
                }
                if ((196608 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(c1852h2)) {
                        i19 = 131072;
                    } else {
                        i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i15 |= i19;
                }
                i18 = i15;
                if ((74899 & i18) == 74898) {
                    if (i20 != 0) {
                        str3 = null;
                    }
                    if (i13 != 0) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    if (i16 != 0) {
                        str4 = null;
                    }
                    c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                    InterfaceC4280i interfaceC4280iM5179f4 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                    InterfaceC20508a0 interfaceC20508a0M8225d13 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                    str5 = str3;
                    int iHashCode16 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T16 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c16 = C4279h.m6435c(interfaceC4280iM5179f4, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    cVar = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(interfaceC20508a0M8225d13, cVar, c25613qMo31819i);
                    eVar = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T16, eVar, c25613qMo31819i);
                    Integer numValueOf4 = Integer.valueOf(iHashCode16);
                    bVar = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf4, bVar);
                    c26255a = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a);
                    dVar = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c16, dVar, c25613qMo31819i);
                    str6 = str4;
                    z14 = z13;
                    m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                    c25613qMo31819i.mo31810P(-219945627);
                    InterfaceC4280i interfaceC4280iM8194e7 = C5589f1.m8194e(aVar2, 1.0f);
                    float f19 = C21181b.f69025s;
                    InterfaceC4280i interfaceC4280iM8152j4 = C5550O0.m8152j(interfaceC4280iM8194e7, 0.0f, f19, f19, 0.0f, 9);
                    InterfaceC20508a0 interfaceC20508a0M8225d14 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                    int iHashCode17 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T17 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c17 = C4279h.m6435c(interfaceC4280iM8152j4, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d14, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T17, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode17, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c17, dVar, c25613qMo31819i);
                    float f110 = C21181b.f69024r;
                    InterfaceC4280i interfaceC4280iM8203n4 = C5589f1.m8203n(aVar2, f110);
                    InterfaceC20508a0 interfaceC20508a0M8225d15 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                    int iHashCode18 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T18 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c18 = C4279h.m6435c(interfaceC4280iM8203n4, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d15, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T18, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode18, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c18, dVar, c25613qMo31819i);
                    m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f110 * 0.6f), c25613qMo31819i);
                    C1365k.m2303g(c25613qMo31819i, true, true, false);
                    InterfaceC4280i interfaceC4280iM8194e8 = C5589f1.m8194e(aVar2, 1.0f);
                    C5647z c5647zM8244a4 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                    int iHashCode19 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T19 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c19 = C4279h.m6435c(interfaceC4280iM8194e8, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a4, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T19, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode19, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c19, dVar, c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-1658717228);
                    if (z14) {
                        str7 = str5;
                    } else {
                        str7 = str5;
                    }
                    c25613qMo31819i.m31917Y(false);
                    if (str6 != null) {
                        c25613qMo31819i.mo31810P(119543366);
                        float f111 = C21181b.f68985F;
                        C0953M.m1662c(C5589f1.m8195f(aVar2, f111), c25613qMo31819i);
                        InterfaceC4280i interfaceC4280iM8148f4 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f111);
                        InterfaceC20508a0 interfaceC20508a0M8225d16 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                        int iHashCode110 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T110 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c110 = C4279h.m6435c(interfaceC4280iM8148f4, c25613qMo31819i);
                        c25613qMo31819i.mo31801G();
                        String str15 = str7;
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d16, cVar, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T110, eVar, c25613qMo31819i);
                        C2533x.m4044f(iHashCode110, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                        C25528H1.m31692c(interfaceC4280iM6435c110, dVar, c25613qMo31819i);
                        str9 = str6;
                        str8 = str15;
                        C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(true);
                        C0953M.m1662c(C5589f1.m8195f(aVar2, f111), c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                        c1852h2 = c1852h;
                    } else {
                        str8 = str7;
                        str9 = str6;
                        c25613qMo31819i.mo31810P(120401074);
                        c1852h2 = c1852h;
                        C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(true);
                    str10 = str8;
                    str11 = str9;
                    z15 = true;
                    z16 = z14;
                } else {
                    if (i20 != 0) {
                        str3 = null;
                    }
                    if (i13 != 0) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    if (i16 != 0) {
                        str4 = null;
                    }
                    c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                    InterfaceC4280i interfaceC4280iM5179f5 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                    InterfaceC20508a0 interfaceC20508a0M8225d17 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                    str5 = str3;
                    int iHashCode111 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T111 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c111 = C4279h.m6435c(interfaceC4280iM5179f5, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    cVar = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(interfaceC20508a0M8225d17, cVar, c25613qMo31819i);
                    eVar = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T111, eVar, c25613qMo31819i);
                    Integer numValueOf5 = Integer.valueOf(iHashCode111);
                    bVar = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf5, bVar);
                    c26255a = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a);
                    dVar = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c111, dVar, c25613qMo31819i);
                    str6 = str4;
                    z14 = z13;
                    m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                    c25613qMo31819i.mo31810P(-219945627);
                    InterfaceC4280i interfaceC4280iM8194e9 = C5589f1.m8194e(aVar2, 1.0f);
                    float f112 = C21181b.f69025s;
                    InterfaceC4280i interfaceC4280iM8152j5 = C5550O0.m8152j(interfaceC4280iM8194e9, 0.0f, f112, f112, 0.0f, 9);
                    InterfaceC20508a0 interfaceC20508a0M8225d18 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                    int iHashCode112 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T112 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c112 = C4279h.m6435c(interfaceC4280iM8152j5, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d18, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T112, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode112, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c112, dVar, c25613qMo31819i);
                    float f113 = C21181b.f69024r;
                    InterfaceC4280i interfaceC4280iM8203n5 = C5589f1.m8203n(aVar2, f113);
                    InterfaceC20508a0 interfaceC20508a0M8225d19 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                    int iHashCode113 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T113 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c113 = C4279h.m6435c(interfaceC4280iM8203n5, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d19, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T113, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode113, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c113, dVar, c25613qMo31819i);
                    m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f113 * 0.6f), c25613qMo31819i);
                    C1365k.m2303g(c25613qMo31819i, true, true, false);
                    InterfaceC4280i interfaceC4280iM8194e10 = C5589f1.m8194e(aVar2, 1.0f);
                    C5647z c5647zM8244a5 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                    int iHashCode114 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T114 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c114 = C4279h.m6435c(interfaceC4280iM8194e10, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a5, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T114, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode114, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c114, dVar, c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-1658717228);
                    if (z14) {
                        str7 = str5;
                    } else {
                        str7 = str5;
                    }
                    c25613qMo31819i.m31917Y(false);
                    if (str6 != null) {
                        c25613qMo31819i.mo31810P(119543366);
                        float f114 = C21181b.f68985F;
                        C0953M.m1662c(C5589f1.m8195f(aVar2, f114), c25613qMo31819i);
                        InterfaceC4280i interfaceC4280iM8148f5 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f114);
                        InterfaceC20508a0 interfaceC20508a0M8225d110 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                        int iHashCode115 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T115 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c115 = C4279h.m6435c(interfaceC4280iM8148f5, c25613qMo31819i);
                        c25613qMo31819i.mo31801G();
                        String str16 = str7;
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d110, cVar, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T115, eVar, c25613qMo31819i);
                        C2533x.m4044f(iHashCode115, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                        C25528H1.m31692c(interfaceC4280iM6435c115, dVar, c25613qMo31819i);
                        str9 = str6;
                        str8 = str16;
                        C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(true);
                        C0953M.m1662c(C5589f1.m8195f(aVar2, f114), c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                        c1852h2 = c1852h;
                    } else {
                        str8 = str7;
                        str9 = str6;
                        c25613qMo31819i.mo31810P(120401074);
                        c1852h2 = c1852h;
                        C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(true);
                    str10 = str8;
                    str11 = str9;
                    z15 = true;
                    z16 = z14;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.r
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C1852h c1852h3 = c1852h2;
                            C23184y.m29478b(str10, z16, z15, str11, c1852h3, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i15 = i12 | 27648;
            str4 = str2;
            if ((196608 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h2)) {
                    i19 = 131072;
                } else {
                    i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i15 |= i19;
            }
            i18 = i15;
            if ((74899 & i18) == 74898) {
                if (i20 != 0) {
                    str3 = null;
                }
                if (i13 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                if (i16 != 0) {
                    str4 = null;
                }
                c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                InterfaceC4280i interfaceC4280iM5179f6 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                InterfaceC20508a0 interfaceC20508a0M8225d111 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                str5 = str3;
                int iHashCode116 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T116 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c116 = C4279h.m6435c(interfaceC4280iM5179f6, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(interfaceC20508a0M8225d111, cVar, c25613qMo31819i);
                eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T116, eVar, c25613qMo31819i);
                Integer numValueOf6 = Integer.valueOf(iHashCode116);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf6, bVar);
                c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c116, dVar, c25613qMo31819i);
                str6 = str4;
                z14 = z13;
                m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                c25613qMo31819i.mo31810P(-219945627);
                InterfaceC4280i interfaceC4280iM8194e11 = C5589f1.m8194e(aVar2, 1.0f);
                float f115 = C21181b.f69025s;
                InterfaceC4280i interfaceC4280iM8152j6 = C5550O0.m8152j(interfaceC4280iM8194e11, 0.0f, f115, f115, 0.0f, 9);
                InterfaceC20508a0 interfaceC20508a0M8225d112 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                int iHashCode117 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T117 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c117 = C4279h.m6435c(interfaceC4280iM8152j6, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d112, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T117, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode117, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c117, dVar, c25613qMo31819i);
                float f116 = C21181b.f69024r;
                InterfaceC4280i interfaceC4280iM8203n6 = C5589f1.m8203n(aVar2, f116);
                InterfaceC20508a0 interfaceC20508a0M8225d113 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode118 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T118 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c118 = C4279h.m6435c(interfaceC4280iM8203n6, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d113, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T118, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode118, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c118, dVar, c25613qMo31819i);
                m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f116 * 0.6f), c25613qMo31819i);
                C1365k.m2303g(c25613qMo31819i, true, true, false);
                InterfaceC4280i interfaceC4280iM8194e12 = C5589f1.m8194e(aVar2, 1.0f);
                C5647z c5647zM8244a6 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode119 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T119 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c119 = C4279h.m6435c(interfaceC4280iM8194e12, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a6, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T119, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode119, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c119, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1658717228);
                if (z14) {
                    str7 = str5;
                } else {
                    str7 = str5;
                }
                c25613qMo31819i.m31917Y(false);
                if (str6 != null) {
                    c25613qMo31819i.mo31810P(119543366);
                    float f117 = C21181b.f68985F;
                    C0953M.m1662c(C5589f1.m8195f(aVar2, f117), c25613qMo31819i);
                    InterfaceC4280i interfaceC4280iM8148f6 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f117);
                    InterfaceC20508a0 interfaceC20508a0M8225d114 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                    int iHashCode1110 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T1110 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c1110 = C4279h.m6435c(interfaceC4280iM8148f6, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    String str17 = str7;
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d114, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T1110, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode1110, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c1110, dVar, c25613qMo31819i);
                    str9 = str6;
                    str8 = str17;
                    C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(true);
                    C0953M.m1662c(C5589f1.m8195f(aVar2, f117), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                    c1852h2 = c1852h;
                } else {
                    str8 = str7;
                    str9 = str6;
                    c25613qMo31819i.mo31810P(120401074);
                    c1852h2 = c1852h;
                    C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                }
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(true);
                str10 = str8;
                str11 = str9;
                z15 = true;
                z16 = z14;
            } else {
                if (i20 != 0) {
                    str3 = null;
                }
                if (i13 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                if (i16 != 0) {
                    str4 = null;
                }
                c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                InterfaceC4280i interfaceC4280iM5179f7 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                InterfaceC20508a0 interfaceC20508a0M8225d115 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                str5 = str3;
                int iHashCode1111 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T1111 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c1111 = C4279h.m6435c(interfaceC4280iM5179f7, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(interfaceC20508a0M8225d115, cVar, c25613qMo31819i);
                eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T1111, eVar, c25613qMo31819i);
                Integer numValueOf7 = Integer.valueOf(iHashCode1111);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf7, bVar);
                c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c1111, dVar, c25613qMo31819i);
                str6 = str4;
                z14 = z13;
                m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                c25613qMo31819i.mo31810P(-219945627);
                InterfaceC4280i interfaceC4280iM8194e13 = C5589f1.m8194e(aVar2, 1.0f);
                float f118 = C21181b.f69025s;
                InterfaceC4280i interfaceC4280iM8152j7 = C5550O0.m8152j(interfaceC4280iM8194e13, 0.0f, f118, f118, 0.0f, 9);
                InterfaceC20508a0 interfaceC20508a0M8225d116 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                int iHashCode1112 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T1112 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c1112 = C4279h.m6435c(interfaceC4280iM8152j7, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d116, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T1112, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode1112, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c1112, dVar, c25613qMo31819i);
                float f119 = C21181b.f69024r;
                InterfaceC4280i interfaceC4280iM8203n7 = C5589f1.m8203n(aVar2, f119);
                InterfaceC20508a0 interfaceC20508a0M8225d117 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode1113 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T1113 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c1113 = C4279h.m6435c(interfaceC4280iM8203n7, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d117, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T1113, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode1113, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c1113, dVar, c25613qMo31819i);
                m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f119 * 0.6f), c25613qMo31819i);
                C1365k.m2303g(c25613qMo31819i, true, true, false);
                InterfaceC4280i interfaceC4280iM8194e14 = C5589f1.m8194e(aVar2, 1.0f);
                C5647z c5647zM8244a7 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode1114 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T1114 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c1114 = C4279h.m6435c(interfaceC4280iM8194e14, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a7, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T1114, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode1114, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c1114, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1658717228);
                if (z14) {
                    str7 = str5;
                } else {
                    str7 = str5;
                }
                c25613qMo31819i.m31917Y(false);
                if (str6 != null) {
                    c25613qMo31819i.mo31810P(119543366);
                    float f1110 = C21181b.f68985F;
                    C0953M.m1662c(C5589f1.m8195f(aVar2, f1110), c25613qMo31819i);
                    InterfaceC4280i interfaceC4280iM8148f7 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f1110);
                    InterfaceC20508a0 interfaceC20508a0M8225d118 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                    int iHashCode1115 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T1115 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c1115 = C4279h.m6435c(interfaceC4280iM8148f7, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    String str18 = str7;
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d118, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T1115, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode1115, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c1115, dVar, c25613qMo31819i);
                    str9 = str6;
                    str8 = str18;
                    C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(true);
                    C0953M.m1662c(C5589f1.m8195f(aVar2, f1110), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                    c1852h2 = c1852h;
                } else {
                    str8 = str7;
                    str9 = str6;
                    c25613qMo31819i.mo31810P(120401074);
                    c1852h2 = c1852h;
                    C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                }
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(true);
                str10 = str8;
                str11 = str9;
                z15 = true;
                z16 = z14;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.r
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h3 = c1852h2;
                        C23184y.m29478b(str10, z16, z15, str11, c1852h3, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        str3 = str;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                z12 = z10;
                if (c25613qMo31819i.mo31813c(z12)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i12 | 3072;
            i16 = i11 & 16;
            if (i16 != 0) {
                if ((i10 & 24576) == 0) {
                    str4 = str2;
                    if (c25613qMo31819i.mo31809O(str4)) {
                        i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i15 |= i17;
                }
                if ((196608 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(c1852h2)) {
                        i19 = 131072;
                    } else {
                        i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i15 |= i19;
                }
                i18 = i15;
                if ((74899 & i18) == 74898) {
                    if (i20 != 0) {
                        str3 = null;
                    }
                    if (i13 != 0) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    if (i16 != 0) {
                        str4 = null;
                    }
                    c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                    InterfaceC4280i interfaceC4280iM5179f8 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                    InterfaceC20508a0 interfaceC20508a0M8225d119 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                    str5 = str3;
                    int iHashCode1116 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T1116 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c1116 = C4279h.m6435c(interfaceC4280iM5179f8, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    cVar = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(interfaceC20508a0M8225d119, cVar, c25613qMo31819i);
                    eVar = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T1116, eVar, c25613qMo31819i);
                    Integer numValueOf8 = Integer.valueOf(iHashCode1116);
                    bVar = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf8, bVar);
                    c26255a = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a);
                    dVar = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c1116, dVar, c25613qMo31819i);
                    str6 = str4;
                    z14 = z13;
                    m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                    c25613qMo31819i.mo31810P(-219945627);
                    InterfaceC4280i interfaceC4280iM8194e15 = C5589f1.m8194e(aVar2, 1.0f);
                    float f1111 = C21181b.f69025s;
                    InterfaceC4280i interfaceC4280iM8152j8 = C5550O0.m8152j(interfaceC4280iM8194e15, 0.0f, f1111, f1111, 0.0f, 9);
                    InterfaceC20508a0 interfaceC20508a0M8225d1110 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                    int iHashCode1117 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T1117 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c1117 = C4279h.m6435c(interfaceC4280iM8152j8, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d1110, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T1117, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode1117, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c1117, dVar, c25613qMo31819i);
                    float f1112 = C21181b.f69024r;
                    InterfaceC4280i interfaceC4280iM8203n8 = C5589f1.m8203n(aVar2, f1112);
                    InterfaceC20508a0 interfaceC20508a0M8225d1111 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                    int iHashCode1118 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T1118 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c1118 = C4279h.m6435c(interfaceC4280iM8203n8, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d1111, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T1118, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode1118, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c1118, dVar, c25613qMo31819i);
                    m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f1112 * 0.6f), c25613qMo31819i);
                    C1365k.m2303g(c25613qMo31819i, true, true, false);
                    InterfaceC4280i interfaceC4280iM8194e16 = C5589f1.m8194e(aVar2, 1.0f);
                    C5647z c5647zM8244a8 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                    int iHashCode1119 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T1119 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c1119 = C4279h.m6435c(interfaceC4280iM8194e16, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a8, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T1119, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode1119, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c1119, dVar, c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-1658717228);
                    if (z14) {
                        str7 = str5;
                    } else {
                        str7 = str5;
                    }
                    c25613qMo31819i.m31917Y(false);
                    if (str6 != null) {
                        c25613qMo31819i.mo31810P(119543366);
                        float f1113 = C21181b.f68985F;
                        C0953M.m1662c(C5589f1.m8195f(aVar2, f1113), c25613qMo31819i);
                        InterfaceC4280i interfaceC4280iM8148f8 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f1113);
                        InterfaceC20508a0 interfaceC20508a0M8225d1112 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                        int iHashCode11110 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T11110 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c11110 = C4279h.m6435c(interfaceC4280iM8148f8, c25613qMo31819i);
                        c25613qMo31819i.mo31801G();
                        String str19 = str7;
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d1112, cVar, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T11110, eVar, c25613qMo31819i);
                        C2533x.m4044f(iHashCode11110, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                        C25528H1.m31692c(interfaceC4280iM6435c11110, dVar, c25613qMo31819i);
                        str9 = str6;
                        str8 = str19;
                        C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(true);
                        C0953M.m1662c(C5589f1.m8195f(aVar2, f1113), c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                        c1852h2 = c1852h;
                    } else {
                        str8 = str7;
                        str9 = str6;
                        c25613qMo31819i.mo31810P(120401074);
                        c1852h2 = c1852h;
                        C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(true);
                    str10 = str8;
                    str11 = str9;
                    z15 = true;
                    z16 = z14;
                } else {
                    if (i20 != 0) {
                        str3 = null;
                    }
                    if (i13 != 0) {
                        z13 = true;
                    } else {
                        z13 = z12;
                    }
                    if (i16 != 0) {
                        str4 = null;
                    }
                    c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                    InterfaceC4280i interfaceC4280iM5179f9 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                    InterfaceC20508a0 interfaceC20508a0M8225d1113 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                    str5 = str3;
                    int iHashCode11111 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T11111 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c11111 = C4279h.m6435c(interfaceC4280iM5179f9, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    cVar = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(interfaceC20508a0M8225d1113, cVar, c25613qMo31819i);
                    eVar = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T11111, eVar, c25613qMo31819i);
                    Integer numValueOf9 = Integer.valueOf(iHashCode11111);
                    bVar = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf9, bVar);
                    c26255a = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a);
                    dVar = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c11111, dVar, c25613qMo31819i);
                    str6 = str4;
                    z14 = z13;
                    m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                    c25613qMo31819i.mo31810P(-219945627);
                    InterfaceC4280i interfaceC4280iM8194e17 = C5589f1.m8194e(aVar2, 1.0f);
                    float f1114 = C21181b.f69025s;
                    InterfaceC4280i interfaceC4280iM8152j9 = C5550O0.m8152j(interfaceC4280iM8194e17, 0.0f, f1114, f1114, 0.0f, 9);
                    InterfaceC20508a0 interfaceC20508a0M8225d1114 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                    int iHashCode11112 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T11112 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c11112 = C4279h.m6435c(interfaceC4280iM8152j9, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d1114, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T11112, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode11112, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c11112, dVar, c25613qMo31819i);
                    float f1115 = C21181b.f69024r;
                    InterfaceC4280i interfaceC4280iM8203n9 = C5589f1.m8203n(aVar2, f1115);
                    InterfaceC20508a0 interfaceC20508a0M8225d1115 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                    int iHashCode11113 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T11113 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c11113 = C4279h.m6435c(interfaceC4280iM8203n9, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d1115, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T11113, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode11113, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c11113, dVar, c25613qMo31819i);
                    m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f1115 * 0.6f), c25613qMo31819i);
                    C1365k.m2303g(c25613qMo31819i, true, true, false);
                    InterfaceC4280i interfaceC4280iM8194e18 = C5589f1.m8194e(aVar2, 1.0f);
                    C5647z c5647zM8244a9 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                    int iHashCode11114 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T11114 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c11114 = C4279h.m6435c(interfaceC4280iM8194e18, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a9, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T11114, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode11114, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c11114, dVar, c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-1658717228);
                    if (z14) {
                        str7 = str5;
                    } else {
                        str7 = str5;
                    }
                    c25613qMo31819i.m31917Y(false);
                    if (str6 != null) {
                        c25613qMo31819i.mo31810P(119543366);
                        float f1116 = C21181b.f68985F;
                        C0953M.m1662c(C5589f1.m8195f(aVar2, f1116), c25613qMo31819i);
                        InterfaceC4280i interfaceC4280iM8148f9 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f1116);
                        InterfaceC20508a0 interfaceC20508a0M8225d1116 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                        int iHashCode11115 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T11115 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c11115 = C4279h.m6435c(interfaceC4280iM8148f9, c25613qMo31819i);
                        c25613qMo31819i.mo31801G();
                        String str110 = str7;
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d1116, cVar, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T11115, eVar, c25613qMo31819i);
                        C2533x.m4044f(iHashCode11115, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                        C25528H1.m31692c(interfaceC4280iM6435c11115, dVar, c25613qMo31819i);
                        str9 = str6;
                        str8 = str110;
                        C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                        c25613qMo31819i = c25613qMo31819i;
                        c25613qMo31819i.m31917Y(true);
                        C0953M.m1662c(C5589f1.m8195f(aVar2, f1116), c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                        c1852h2 = c1852h;
                    } else {
                        str8 = str7;
                        str9 = str6;
                        c25613qMo31819i.mo31810P(120401074);
                        c1852h2 = c1852h;
                        C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(true);
                    str10 = str8;
                    str11 = str9;
                    z15 = true;
                    z16 = z14;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.r
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C1852h c1852h3 = c1852h2;
                            C23184y.m29478b(str10, z16, z15, str11, c1852h3, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i15 = i12 | 27648;
            str4 = str2;
            if ((196608 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h2)) {
                    i19 = 131072;
                } else {
                    i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i15 |= i19;
            }
            i18 = i15;
            if ((74899 & i18) == 74898) {
                if (i20 != 0) {
                    str3 = null;
                }
                if (i13 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                if (i16 != 0) {
                    str4 = null;
                }
                c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                InterfaceC4280i interfaceC4280iM5179f10 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                InterfaceC20508a0 interfaceC20508a0M8225d1117 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                str5 = str3;
                int iHashCode11116 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T11116 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c11116 = C4279h.m6435c(interfaceC4280iM5179f10, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(interfaceC20508a0M8225d1117, cVar, c25613qMo31819i);
                eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T11116, eVar, c25613qMo31819i);
                Integer numValueOf10 = Integer.valueOf(iHashCode11116);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf10, bVar);
                c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c11116, dVar, c25613qMo31819i);
                str6 = str4;
                z14 = z13;
                m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                c25613qMo31819i.mo31810P(-219945627);
                InterfaceC4280i interfaceC4280iM8194e19 = C5589f1.m8194e(aVar2, 1.0f);
                float f1117 = C21181b.f69025s;
                InterfaceC4280i interfaceC4280iM8152j10 = C5550O0.m8152j(interfaceC4280iM8194e19, 0.0f, f1117, f1117, 0.0f, 9);
                InterfaceC20508a0 interfaceC20508a0M8225d1118 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                int iHashCode11117 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T11117 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c11117 = C4279h.m6435c(interfaceC4280iM8152j10, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d1118, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T11117, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode11117, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c11117, dVar, c25613qMo31819i);
                float f1118 = C21181b.f69024r;
                InterfaceC4280i interfaceC4280iM8203n10 = C5589f1.m8203n(aVar2, f1118);
                InterfaceC20508a0 interfaceC20508a0M8225d1119 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode11118 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T11118 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c11118 = C4279h.m6435c(interfaceC4280iM8203n10, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d1119, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T11118, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode11118, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c11118, dVar, c25613qMo31819i);
                m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f1118 * 0.6f), c25613qMo31819i);
                C1365k.m2303g(c25613qMo31819i, true, true, false);
                InterfaceC4280i interfaceC4280iM8194e110 = C5589f1.m8194e(aVar2, 1.0f);
                C5647z c5647zM8244a10 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode11119 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T11119 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c11119 = C4279h.m6435c(interfaceC4280iM8194e110, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a10, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T11119, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode11119, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c11119, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1658717228);
                if (z14) {
                    str7 = str5;
                } else {
                    str7 = str5;
                }
                c25613qMo31819i.m31917Y(false);
                if (str6 != null) {
                    c25613qMo31819i.mo31810P(119543366);
                    float f1119 = C21181b.f68985F;
                    C0953M.m1662c(C5589f1.m8195f(aVar2, f1119), c25613qMo31819i);
                    InterfaceC4280i interfaceC4280iM8148f10 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f1119);
                    InterfaceC20508a0 interfaceC20508a0M8225d11110 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                    int iHashCode111110 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T111110 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c111110 = C4279h.m6435c(interfaceC4280iM8148f10, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    String str111 = str7;
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d11110, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T111110, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode111110, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c111110, dVar, c25613qMo31819i);
                    str9 = str6;
                    str8 = str111;
                    C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(true);
                    C0953M.m1662c(C5589f1.m8195f(aVar2, f1119), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                    c1852h2 = c1852h;
                } else {
                    str8 = str7;
                    str9 = str6;
                    c25613qMo31819i.mo31810P(120401074);
                    c1852h2 = c1852h;
                    C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                }
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(true);
                str10 = str8;
                str11 = str9;
                z15 = true;
                z16 = z14;
            } else {
                if (i20 != 0) {
                    str3 = null;
                }
                if (i13 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                if (i16 != 0) {
                    str4 = null;
                }
                c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                InterfaceC4280i interfaceC4280iM5179f11 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                InterfaceC20508a0 interfaceC20508a0M8225d11111 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                str5 = str3;
                int iHashCode111111 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T111111 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c111111 = C4279h.m6435c(interfaceC4280iM5179f11, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(interfaceC20508a0M8225d11111, cVar, c25613qMo31819i);
                eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T111111, eVar, c25613qMo31819i);
                Integer numValueOf11 = Integer.valueOf(iHashCode111111);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf11, bVar);
                c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c111111, dVar, c25613qMo31819i);
                str6 = str4;
                z14 = z13;
                m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                c25613qMo31819i.mo31810P(-219945627);
                InterfaceC4280i interfaceC4280iM8194e111 = C5589f1.m8194e(aVar2, 1.0f);
                float f11110 = C21181b.f69025s;
                InterfaceC4280i interfaceC4280iM8152j11 = C5550O0.m8152j(interfaceC4280iM8194e111, 0.0f, f11110, f11110, 0.0f, 9);
                InterfaceC20508a0 interfaceC20508a0M8225d11112 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                int iHashCode111112 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T111112 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c111112 = C4279h.m6435c(interfaceC4280iM8152j11, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d11112, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T111112, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode111112, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c111112, dVar, c25613qMo31819i);
                float f11111 = C21181b.f69024r;
                InterfaceC4280i interfaceC4280iM8203n11 = C5589f1.m8203n(aVar2, f11111);
                InterfaceC20508a0 interfaceC20508a0M8225d11113 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode111113 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T111113 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c111113 = C4279h.m6435c(interfaceC4280iM8203n11, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d11113, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T111113, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode111113, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c111113, dVar, c25613qMo31819i);
                m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f11111 * 0.6f), c25613qMo31819i);
                C1365k.m2303g(c25613qMo31819i, true, true, false);
                InterfaceC4280i interfaceC4280iM8194e112 = C5589f1.m8194e(aVar2, 1.0f);
                C5647z c5647zM8244a11 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode111114 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T111114 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c111114 = C4279h.m6435c(interfaceC4280iM8194e112, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a11, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T111114, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode111114, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c111114, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1658717228);
                if (z14) {
                    str7 = str5;
                } else {
                    str7 = str5;
                }
                c25613qMo31819i.m31917Y(false);
                if (str6 != null) {
                    c25613qMo31819i.mo31810P(119543366);
                    float f11112 = C21181b.f68985F;
                    C0953M.m1662c(C5589f1.m8195f(aVar2, f11112), c25613qMo31819i);
                    InterfaceC4280i interfaceC4280iM8148f11 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f11112);
                    InterfaceC20508a0 interfaceC20508a0M8225d11114 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                    int iHashCode111115 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T111115 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c111115 = C4279h.m6435c(interfaceC4280iM8148f11, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    String str112 = str7;
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d11114, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T111115, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode111115, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c111115, dVar, c25613qMo31819i);
                    str9 = str6;
                    str8 = str112;
                    C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(true);
                    C0953M.m1662c(C5589f1.m8195f(aVar2, f11112), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                    c1852h2 = c1852h;
                } else {
                    str8 = str7;
                    str9 = str6;
                    c25613qMo31819i.mo31810P(120401074);
                    c1852h2 = c1852h;
                    C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                }
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(true);
                str10 = str8;
                str11 = str9;
                z15 = true;
                z16 = z14;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.r
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h3 = c1852h2;
                        C23184y.m29478b(str10, z16, z15, str11, c1852h3, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        z12 = z10;
        i15 = i12 | 3072;
        i16 = i11 & 16;
        if (i16 != 0) {
            if ((i10 & 24576) == 0) {
                str4 = str2;
                if (c25613qMo31819i.mo31809O(str4)) {
                    i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i15 |= i17;
            }
            if ((196608 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h2)) {
                    i19 = 131072;
                } else {
                    i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i15 |= i19;
            }
            i18 = i15;
            if ((74899 & i18) == 74898) {
                if (i20 != 0) {
                    str3 = null;
                }
                if (i13 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                if (i16 != 0) {
                    str4 = null;
                }
                c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                InterfaceC4280i interfaceC4280iM5179f12 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                InterfaceC20508a0 interfaceC20508a0M8225d11115 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                str5 = str3;
                int iHashCode111116 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T111116 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c111116 = C4279h.m6435c(interfaceC4280iM5179f12, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(interfaceC20508a0M8225d11115, cVar, c25613qMo31819i);
                eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T111116, eVar, c25613qMo31819i);
                Integer numValueOf12 = Integer.valueOf(iHashCode111116);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf12, bVar);
                c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c111116, dVar, c25613qMo31819i);
                str6 = str4;
                z14 = z13;
                m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                c25613qMo31819i.mo31810P(-219945627);
                InterfaceC4280i interfaceC4280iM8194e113 = C5589f1.m8194e(aVar2, 1.0f);
                float f11113 = C21181b.f69025s;
                InterfaceC4280i interfaceC4280iM8152j12 = C5550O0.m8152j(interfaceC4280iM8194e113, 0.0f, f11113, f11113, 0.0f, 9);
                InterfaceC20508a0 interfaceC20508a0M8225d11116 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                int iHashCode111117 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T111117 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c111117 = C4279h.m6435c(interfaceC4280iM8152j12, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d11116, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T111117, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode111117, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c111117, dVar, c25613qMo31819i);
                float f11114 = C21181b.f69024r;
                InterfaceC4280i interfaceC4280iM8203n12 = C5589f1.m8203n(aVar2, f11114);
                InterfaceC20508a0 interfaceC20508a0M8225d11117 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode111118 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T111118 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c111118 = C4279h.m6435c(interfaceC4280iM8203n12, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d11117, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T111118, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode111118, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c111118, dVar, c25613qMo31819i);
                m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f11114 * 0.6f), c25613qMo31819i);
                C1365k.m2303g(c25613qMo31819i, true, true, false);
                InterfaceC4280i interfaceC4280iM8194e114 = C5589f1.m8194e(aVar2, 1.0f);
                C5647z c5647zM8244a12 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode111119 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T111119 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c111119 = C4279h.m6435c(interfaceC4280iM8194e114, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a12, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T111119, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode111119, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c111119, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1658717228);
                if (z14) {
                    str7 = str5;
                } else {
                    str7 = str5;
                }
                c25613qMo31819i.m31917Y(false);
                if (str6 != null) {
                    c25613qMo31819i.mo31810P(119543366);
                    float f11115 = C21181b.f68985F;
                    C0953M.m1662c(C5589f1.m8195f(aVar2, f11115), c25613qMo31819i);
                    InterfaceC4280i interfaceC4280iM8148f12 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f11115);
                    InterfaceC20508a0 interfaceC20508a0M8225d11118 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                    int iHashCode1111110 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T1111110 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c1111110 = C4279h.m6435c(interfaceC4280iM8148f12, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    String str113 = str7;
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d11118, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T1111110, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode1111110, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c1111110, dVar, c25613qMo31819i);
                    str9 = str6;
                    str8 = str113;
                    C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(true);
                    C0953M.m1662c(C5589f1.m8195f(aVar2, f11115), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                    c1852h2 = c1852h;
                } else {
                    str8 = str7;
                    str9 = str6;
                    c25613qMo31819i.mo31810P(120401074);
                    c1852h2 = c1852h;
                    C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                }
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(true);
                str10 = str8;
                str11 = str9;
                z15 = true;
                z16 = z14;
            } else {
                if (i20 != 0) {
                    str3 = null;
                }
                if (i13 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                if (i16 != 0) {
                    str4 = null;
                }
                c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                InterfaceC4280i interfaceC4280iM5179f13 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
                InterfaceC20508a0 interfaceC20508a0M8225d11119 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                str5 = str3;
                int iHashCode1111111 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T1111111 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c1111111 = C4279h.m6435c(interfaceC4280iM5179f13, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(interfaceC20508a0M8225d11119, cVar, c25613qMo31819i);
                eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T1111111, eVar, c25613qMo31819i);
                Integer numValueOf13 = Integer.valueOf(iHashCode1111111);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf13, bVar);
                c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c1111111, dVar, c25613qMo31819i);
                str6 = str4;
                z14 = z13;
                m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
                c25613qMo31819i.mo31810P(-219945627);
                InterfaceC4280i interfaceC4280iM8194e115 = C5589f1.m8194e(aVar2, 1.0f);
                float f11116 = C21181b.f69025s;
                InterfaceC4280i interfaceC4280iM8152j13 = C5550O0.m8152j(interfaceC4280iM8194e115, 0.0f, f11116, f11116, 0.0f, 9);
                InterfaceC20508a0 interfaceC20508a0M8225d111110 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
                int iHashCode1111112 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T1111112 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c1111112 = C4279h.m6435c(interfaceC4280iM8152j13, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d111110, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T1111112, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode1111112, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c1111112, dVar, c25613qMo31819i);
                float f11117 = C21181b.f69024r;
                InterfaceC4280i interfaceC4280iM8203n13 = C5589f1.m8203n(aVar2, f11117);
                InterfaceC20508a0 interfaceC20508a0M8225d111111 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode1111113 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T1111113 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c1111113 = C4279h.m6435c(interfaceC4280iM8203n13, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d111111, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T1111113, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode1111113, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c1111113, dVar, c25613qMo31819i);
                m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f11117 * 0.6f), c25613qMo31819i);
                C1365k.m2303g(c25613qMo31819i, true, true, false);
                InterfaceC4280i interfaceC4280iM8194e116 = C5589f1.m8194e(aVar2, 1.0f);
                C5647z c5647zM8244a13 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode1111114 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T1111114 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c1111114 = C4279h.m6435c(interfaceC4280iM8194e116, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a13, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T1111114, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode1111114, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c1111114, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1658717228);
                if (z14) {
                    str7 = str5;
                } else {
                    str7 = str5;
                }
                c25613qMo31819i.m31917Y(false);
                if (str6 != null) {
                    c25613qMo31819i.mo31810P(119543366);
                    float f11118 = C21181b.f68985F;
                    C0953M.m1662c(C5589f1.m8195f(aVar2, f11118), c25613qMo31819i);
                    InterfaceC4280i interfaceC4280iM8148f13 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f11118);
                    InterfaceC20508a0 interfaceC20508a0M8225d111112 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                    int iHashCode1111115 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T1111115 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c1111115 = C4279h.m6435c(interfaceC4280iM8148f13, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    String str114 = str7;
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d111112, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T1111115, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode1111115, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c1111115, dVar, c25613qMo31819i);
                    str9 = str6;
                    str8 = str114;
                    C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                    c25613qMo31819i = c25613qMo31819i;
                    c25613qMo31819i.m31917Y(true);
                    C0953M.m1662c(C5589f1.m8195f(aVar2, f11118), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                    c1852h2 = c1852h;
                } else {
                    str8 = str7;
                    str9 = str6;
                    c25613qMo31819i.mo31810P(120401074);
                    c1852h2 = c1852h;
                    C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
                }
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(true);
                str10 = str8;
                str11 = str9;
                z15 = true;
                z16 = z14;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.r
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h3 = c1852h2;
                        C23184y.m29478b(str10, z16, z15, str11, c1852h3, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i15 = i12 | 27648;
        str4 = str2;
        if ((196608 & i10) == 0) {
            if (c25613qMo31819i.mo31797C(c1852h2)) {
                i19 = 131072;
            } else {
                i19 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i15 |= i19;
        }
        i18 = i15;
        if ((74899 & i18) == 74898) {
            if (i20 != 0) {
                str3 = null;
            }
            if (i13 != 0) {
                z13 = true;
            } else {
                z13 = z12;
            }
            if (i16 != 0) {
                str4 = null;
            }
            c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
            InterfaceC4280i interfaceC4280iM5179f14 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
            InterfaceC20508a0 interfaceC20508a0M8225d111113 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            str5 = str3;
            int iHashCode1111116 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T1111116 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c1111116 = C4279h.m6435c(interfaceC4280iM5179f14, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d111113, cVar, c25613qMo31819i);
            eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T1111116, eVar, c25613qMo31819i);
            Integer numValueOf14 = Integer.valueOf(iHashCode1111116);
            bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf14, bVar);
            c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c1111116, dVar, c25613qMo31819i);
            str6 = str4;
            z14 = z13;
            m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
            c25613qMo31819i.mo31810P(-219945627);
            InterfaceC4280i interfaceC4280iM8194e117 = C5589f1.m8194e(aVar2, 1.0f);
            float f11119 = C21181b.f69025s;
            InterfaceC4280i interfaceC4280iM8152j14 = C5550O0.m8152j(interfaceC4280iM8194e117, 0.0f, f11119, f11119, 0.0f, 9);
            InterfaceC20508a0 interfaceC20508a0M8225d111114 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
            int iHashCode1111117 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T1111117 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c1111117 = C4279h.m6435c(interfaceC4280iM8152j14, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d111114, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T1111117, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode1111117, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c1111117, dVar, c25613qMo31819i);
            float f111110 = C21181b.f69024r;
            InterfaceC4280i interfaceC4280iM8203n14 = C5589f1.m8203n(aVar2, f111110);
            InterfaceC20508a0 interfaceC20508a0M8225d111115 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode1111118 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T1111118 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c1111118 = C4279h.m6435c(interfaceC4280iM8203n14, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d111115, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T1111118, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode1111118, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c1111118, dVar, c25613qMo31819i);
            m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f111110 * 0.6f), c25613qMo31819i);
            C1365k.m2303g(c25613qMo31819i, true, true, false);
            InterfaceC4280i interfaceC4280iM8194e118 = C5589f1.m8194e(aVar2, 1.0f);
            C5647z c5647zM8244a14 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode1111119 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T1111119 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c1111119 = C4279h.m6435c(interfaceC4280iM8194e118, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a14, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T1111119, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode1111119, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c1111119, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1658717228);
            if (z14) {
                str7 = str5;
            } else {
                str7 = str5;
            }
            c25613qMo31819i.m31917Y(false);
            if (str6 != null) {
                c25613qMo31819i.mo31810P(119543366);
                float f111111 = C21181b.f68985F;
                C0953M.m1662c(C5589f1.m8195f(aVar2, f111111), c25613qMo31819i);
                InterfaceC4280i interfaceC4280iM8148f14 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f111111);
                InterfaceC20508a0 interfaceC20508a0M8225d111116 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                int iHashCode11111110 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T11111110 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c11111110 = C4279h.m6435c(interfaceC4280iM8148f14, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                String str115 = str7;
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d111116, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T11111110, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode11111110, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c11111110, dVar, c25613qMo31819i);
                str9 = str6;
                str8 = str115;
                C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(true);
                C0953M.m1662c(C5589f1.m8195f(aVar2, f111111), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
                c1852h2 = c1852h;
            } else {
                str8 = str7;
                str9 = str6;
                c25613qMo31819i.mo31810P(120401074);
                c1852h2 = c1852h;
                C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
            }
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
            str10 = str8;
            str11 = str9;
            z15 = true;
            z16 = z14;
        } else {
            if (i20 != 0) {
                str3 = null;
            }
            if (i13 != 0) {
                z13 = true;
            } else {
                z13 = z12;
            }
            if (i16 != 0) {
                str4 = null;
            }
            c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
            InterfaceC4280i interfaceC4280iM5179f15 = C3300f.m5179f(C5589f1.m8211v(C5589f1.m8194e(aVar2, 1.0f), null, 3), C8365h.m10884a(C21181b.f69017k));
            InterfaceC20508a0 interfaceC20508a0M8225d111117 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            str5 = str3;
            int iHashCode11111111 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T11111111 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c11111111 = C4279h.m6435c(interfaceC4280iM5179f15, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d111117, cVar, c25613qMo31819i);
            eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T11111111, eVar, c25613qMo31819i);
            Integer numValueOf15 = Integer.valueOf(iHashCode11111111);
            bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf15, bVar);
            c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c11111111, dVar, c25613qMo31819i);
            str6 = str4;
            z14 = z13;
            m29481e(R.drawable.appwidget_background, c23176q.f77379d, C5620q.f19077a.m8229b(), c25613qMo31819i, 6);
            c25613qMo31819i.mo31810P(-219945627);
            InterfaceC4280i interfaceC4280iM8194e119 = C5589f1.m8194e(aVar2, 1.0f);
            float f111112 = C21181b.f69025s;
            InterfaceC4280i interfaceC4280iM8152j15 = C5550O0.m8152j(interfaceC4280iM8194e119, 0.0f, f111112, f111112, 0.0f, 9);
            InterfaceC20508a0 interfaceC20508a0M8225d111118 = C5605l.m8225d(InterfaceC4274c.a.f14522c, false);
            int iHashCode11111112 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T11111112 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c11111112 = C4279h.m6435c(interfaceC4280iM8152j15, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d111118, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T11111112, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode11111112, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c11111112, dVar, c25613qMo31819i);
            float f111113 = C21181b.f69024r;
            InterfaceC4280i interfaceC4280iM8203n15 = C5589f1.m8203n(aVar2, f111113);
            InterfaceC20508a0 interfaceC20508a0M8225d111119 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode11111113 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T11111113 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c11111113 = C4279h.m6435c(interfaceC4280iM8203n15, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d111119, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T11111113, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode11111113, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c11111113, dVar, c25613qMo31819i);
            m29482f(R.drawable.ic_widgets_appicon_note, C13449BR.showMoreOptionsButton, c23176q.f77378c, C5589f1.m8203n(aVar2, f111113 * 0.6f), c25613qMo31819i);
            C1365k.m2303g(c25613qMo31819i, true, true, false);
            InterfaceC4280i interfaceC4280iM8194e1110 = C5589f1.m8194e(aVar2, 1.0f);
            C5647z c5647zM8244a15 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode11111114 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T11111114 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c11111114 = C4279h.m6435c(interfaceC4280iM8194e1110, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a15, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T11111114, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode11111114, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c11111114, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1658717228);
            if (z14) {
                str7 = str5;
            } else {
                str7 = str5;
            }
            c25613qMo31819i.m31917Y(false);
            if (str6 != null) {
                c25613qMo31819i.mo31810P(119543366);
                float f111114 = C21181b.f68985F;
                C0953M.m1662c(C5589f1.m8195f(aVar2, f111114), c25613qMo31819i);
                InterfaceC4280i interfaceC4280iM8148f15 = C5550O0.m8148f(C5589f1.m8194e(aVar2, 1.0f), f111114);
                InterfaceC20508a0 interfaceC20508a0M8225d1111110 = C5605l.m8225d(InterfaceC4274c.a.f14527h, false);
                int iHashCode11111115 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T11111115 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c11111115 = C4279h.m6435c(interfaceC4280iM8148f15, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                String str116 = str7;
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d1111110, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T11111115, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode11111115, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c11111115, dVar, c25613qMo31819i);
                str9 = str6;
                str8 = str116;
                C23995S5.m30325b(str9, C5589f1.m8194e(aVar2, 1.0f), c23176q.f77377b, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 2, 0, null, null, c25613qMo31819i, ((i18 >> 12) & 14) | 1597488, 24576, 244648);
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(true);
                C0953M.m1662c(C5589f1.m8195f(aVar2, f111114), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
                c1852h2 = c1852h;
            } else {
                str8 = str7;
                str9 = str6;
                c25613qMo31819i.mo31810P(120401074);
                c1852h2 = c1852h;
                C2044B0.m3393g((i18 >> 15) & 14, c1852h2, c25613qMo31819i, false);
            }
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
            str10 = str8;
            str11 = str9;
            z15 = true;
            z16 = z14;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.r
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h2;
                    C23184y.m29478b(str10, z16, z15, str11, c1852h3, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01a3  */
    /* JADX INFO: renamed from: c */
    public static final void m29479c(C23170k item, InterfaceC25604n interfaceC25604n, int i10) {
        boolean z10;
        boolean z11;
        String string;
        float f10 = C21181b.f68982C;
        C19981l.m26525g(item, "item");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(972379127);
        int i11 = (c25613qMo31819i.mo31809O(item) ? 4 : 2) | i10;
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C23176q c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
            float f11 = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getResources().getConfiguration().fontScale;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            float f12 = C21181b.f69019m;
            InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(C5589f1.m8208s(aVar, (2 * f12) + f10), f12);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8148f, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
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
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar, c25613qMo31819i);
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
            m29477a(item.f77353d, m29484h(f10, item.f77357h, c25613qMo31819i, 6), item.f77358i, c25613qMo31819i, 0);
            c25613qMo31819i.mo31810P(-674071525);
            if (item.f77355f != null) {
                InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, f10);
                float f13 = C21181b.f69029w;
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8203n, 0.0f, 0.0f, f13, f13, 3);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14528i, false);
                int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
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
                c25613qMo31819i.mo31810P(17634262);
                boolean z12 = (i11 & 14) == 4;
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (z12 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C0299W(item, 13);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C4926e.m7171b((InterfaceC21233l) objMo31795A, C5589f1.m8203n(aVar, C21181b.f68993N), null, c25613qMo31819i, 48, 4);
                z10 = true;
                c25613qMo31819i.m31917Y(true);
            } else {
                z10 = true;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.mo31810P(-159196859);
            String str = item.f77350a;
            if (str != null) {
                C0953M.m1662c(C5589f1.m8195f(aVar, C21181b.f69028v), c25613qMo31819i);
                if (item.f77356g) {
                    C20618O.f66915a.getClass();
                    SpannableString spannableStringM27173b = C20618O.m27173b(str);
                    if (spannableStringM27173b == null || (string = spannableStringM27173b.toString()) == null) {
                        string = str;
                    }
                } else {
                    string = str;
                }
                z11 = false;
                C23995S5.m30325b(string, C5589f1.m8194e(aVar, 1.0f), c23176q.f77376a, C4303q.m6512k(12), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 2, false, f11 > 1.5f ? 3 : 2, 0, null, null, c25613qMo31819i, 1597488, C13449BR.showDescription, 240552);
                c25613qMo31819i = c25613qMo31819i;
            } else {
                z11 = false;
            }
            c25613qMo31819i.m31917Y(z11);
            c25613qMo31819i.m31917Y(z10);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9767j(item, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0362  */
    /* JADX WARN: Code duplicated, block: B:104:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:106:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:110:0x0408  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x0134  */
    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:54:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:57:0x0202  */
    /* JADX WARN: Code duplicated, block: B:64:0x0212  */
    /* JADX WARN: Code duplicated, block: B:68:0x021d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0252  */
    /* JADX WARN: Code duplicated, block: B:72:0x0256  */
    /* JADX WARN: Code duplicated, block: B:75:0x0276  */
    /* JADX WARN: Code duplicated, block: B:79:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x0303  */
    /* JADX WARN: Code duplicated, block: B:84:0x030e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0316  */
    /* JADX WARN: Code duplicated, block: B:88:0x0318  */
    /* JADX WARN: Code duplicated, block: B:89:0x031a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0329  */
    /* JADX WARN: Code duplicated, block: B:95:0x032f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [int] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX INFO: renamed from: d */
    public static final void m29480d(final C23170k item, float f10, boolean z10, boolean z11, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        float f11;
        int i12;
        boolean z12;
        int i13;
        int i14;
        float f12;
        boolean z13;
        C23176q c23176q;
        InterfaceC4280i.a aVar;
        float f13;
        C20956E.a aVar2;
        InterfaceC21000g.a.c cVar;
        InterfaceC21000g.a.b bVar;
        InterfaceC21000g.a.C26255a c26255a;
        InterfaceC21000g.a.d dVar;
        float f14;
        InterfaceC4280i.a aVar3;
        C23176q c23176q2;
        float f15;
        InterfaceC21000g.a.d dVar2;
        InterfaceC21000g.a.c cVar2;
        String str;
        boolean z14;
        InterfaceC21000g.a.d dVar3;
        String str2;
        String str3;
        boolean z15;
        float f16;
        InterfaceC21000g.a.b bVar2;
        InterfaceC21000g.a.d dVar4;
        InterfaceC21000g.a.C26255a c26255a2;
        C23176q c23176q3;
        boolean z16;
        String str4;
        String string;
        final boolean z17;
        final boolean z18;
        final float f17;
        SpannableString spannableStringM27173b;
        Integer num;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(item, "item");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-170437637);
        int i15 = (c25613qMo31819i.mo31809O(item) ? 4 : 2) | i10;
        int i16 = i11 & 2;
        if (i16 == 0) {
            if ((i10 & 48) == 0) {
                f11 = f10;
                i15 |= c25613qMo31819i.mo31814d(f11) ? 32 : 16;
            }
            i12 = i11 & 4;
            if (i12 != 0) {
                if ((i10 & C13449BR.showDescription) == 0) {
                    z12 = z10;
                    if (c25613qMo31819i.mo31813c(z12)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i15 |= i13;
                }
                i14 = i15 | 3072;
                if ((i14 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                    if (i16 != 0) {
                        f12 = C21181b.f69030x;
                    } else {
                        f12 = f11;
                    }
                    if (i12 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                    float f18 = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getResources().getConfiguration().fontScale;
                    aVar = InterfaceC4280i.a.f14547a;
                    InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
                    f13 = C21181b.f69019m;
                    InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(interfaceC4280iM8194e, f13, 0.0f, 2);
                    C4276e.b bVar3 = InterfaceC4274c.a.f14530k;
                    C5584e.k kVar = C5584e.f18972a;
                    C5574a1 c5574a1M8172a = C5569Y0.m8172a(kVar, bVar3, c25613qMo31819i, 48);
                    int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    cVar = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
                    InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    bVar = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
                    c26255a = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a);
                    dVar = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
                    f14 = f12;
                    InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), C21181b.f69020n, f13, 0.0f, f13, 4);
                    C5574a1 c5574a1M8172a2 = C5569Y0.m8172a(kVar, bVar3, c25613qMo31819i, 48);
                    int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5574a1M8172a2, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                    c25613qMo31819i.mo31810P(1028170295);
                    if (z13 || (num = item.f77354e) == null) {
                        aVar3 = aVar;
                        c23176q2 = c23176q;
                        f15 = f13;
                        dVar2 = dVar;
                        cVar2 = cVar;
                    } else {
                        c23176q2 = c23176q;
                        dVar2 = dVar;
                        aVar3 = aVar;
                        f15 = f13;
                        cVar2 = cVar;
                        C23995S5.m30325b(num.toString(), C5589f1.m8208s(aVar, 18), c23176q.f77376a, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, null, c25613qMo31819i, 1597488, 0, 261032);
                        c25613qMo31819i = c25613qMo31819i;
                        C0953M.m1662c(C5589f1.m8208s(aVar3, f15), c25613qMo31819i);
                    }
                    c25613qMo31819i.m31917Y(false);
                    m29477a(item.f77353d, m29484h(f14, item.f77357h, c25613qMo31819i, (i14 >> 3) & 14), item.f77358i, c25613qMo31819i, 0);
                    str = item.f77351b;
                    if (str != null || C1708A.m2860Q(str) || f18 >= 1.5f) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    if (1.0f <= 0.0d) {
                        C6218a.m8500a("invalid weight; must be greater than zero");
                    }
                    InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(new C5642x0(1.0f, true), C21181b.f69018l, 0.0f, C21181b.f69021o, 0.0f, 10);
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                    int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8152j2, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, cVar2, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    dVar3 = dVar2;
                    C25528H1.m31692c(interfaceC4280iM6435c3, dVar3, c25613qMo31819i);
                    c25613qMo31819i.mo31810P(571296869);
                    str2 = item.f77352c;
                    if (str2 != null || r18 > 1.2f) {
                        str3 = str;
                        z15 = true;
                        f16 = f14;
                        bVar2 = bVar;
                        dVar4 = dVar3;
                        c26255a2 = c26255a;
                        c23176q3 = c23176q2;
                    } else {
                        C23176q c23176q4 = c23176q2;
                        C25613q c25613q = c25613qMo31819i;
                        f16 = f14;
                        c26255a2 = c26255a;
                        bVar2 = bVar;
                        c23176q3 = c23176q4;
                        str3 = str;
                        dVar4 = dVar3;
                        z15 = true;
                        C23995S5.m30325b(str2, null, c23176q4.f77377b, C4303q.m6512k(11), null, C0761p.f2517e, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c25613q, 1597440, 24960, 241578);
                        c25613qMo31819i = c25613q;
                    }
                    c25613qMo31819i.m31917Y(false);
                    z16 = item.f77356g;
                    str4 = item.f77350a;
                    if (z16) {
                        C20618O.f66915a.getClass();
                        spannableStringM27173b = C20618O.m27173b(str4);
                        if (spannableStringM27173b != null || (string = spannableStringM27173b.toString()) == null) {
                            if (str4 == null) {
                                string = "";
                            } else {
                                string = str4;
                            }
                        }
                    } else if (str4 == null) {
                        string = "";
                    } else {
                        string = str4;
                    }
                    C25613q c25613q2 = c25613qMo31819i;
                    C23995S5.m30325b(string, null, c23176q3.f77376a, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, null, 0L, 2, false, ((str3 != null || C1708A.m2860Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c25613q2, 1597440, C13449BR.showDescription, 241578);
                    c25613qMo31819i = c25613q2;
                    c25613qMo31819i.mo31810P(571333995);
                    if (z14) {
                        C19981l.m26522d(str3);
                        C23995S5.m30325b(str3, null, c23176q3.f77377b, C4303q.m6512k(15), null, C0761p.f2516d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c25613qMo31819i, 1597440, 24960, 241578);
                        c25613qMo31819i = c25613qMo31819i;
                    }
                    c25613qMo31819i.m31917Y(false);
                    c25613qMo31819i.m31917Y(z15);
                    c25613qMo31819i.mo31810P(1028258302);
                    InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(aVar3, f15);
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                    int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8148f, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d, cVar2, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
                    C25528H1.m31692c(interfaceC4280iM6435c4, dVar4, c25613qMo31819i);
                    m29482f(R.drawable.appwidget_ellipse_play, C13449BR.showMoreOptionsButton, c23176q3.f77377b, C5589f1.m8203n(aVar3, C21181b.f68992M), c25613qMo31819i);
                    c25613qMo31819i.m31917Y(z15);
                    c25613qMo31819i.m31917Y(false);
                    c25613qMo31819i.m31917Y(z15);
                    c25613qMo31819i.m31917Y(z15);
                    z17 = z15;
                    z18 = z13;
                    f17 = f16;
                } else {
                    c25613qMo31819i.mo31803I();
                    f17 = f11;
                    z18 = z12;
                    z17 = z11;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.s
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            boolean z19 = z17;
                            C23184y.m29480d(item, f17, z18, z19, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i15 |= C13449BR.showDescription;
            z12 = z10;
            i14 = i15 | 3072;
            if ((i14 & 1171) == 1170) {
                if (i16 != 0) {
                    f12 = C21181b.f69030x;
                } else {
                    f12 = f11;
                }
                if (i12 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                float f19 = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getResources().getConfiguration().fontScale;
                aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8194e2 = C5589f1.m8194e(aVar, 1.0f);
                f13 = C21181b.f69019m;
                InterfaceC4280i interfaceC4280iM8150h2 = C5550O0.m8150h(interfaceC4280iM8194e2, f13, 0.0f, 2);
                C4276e.b bVar4 = InterfaceC4274c.a.f14530k;
                C5584e.k kVar2 = C5584e.f18972a;
                C5574a1 c5574a1M8172a3 = C5569Y0.m8172a(kVar2, bVar4, c25613qMo31819i, 48);
                int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iM8150h2, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5574a1M8172a3, cVar, c25613qMo31819i);
                InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T5, eVar2, c25613qMo31819i);
                Integer numValueOf2 = Integer.valueOf(iHashCode5);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf2, bVar);
                c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c5, dVar, c25613qMo31819i);
                f14 = f12;
                InterfaceC4280i interfaceC4280iM8152j3 = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), C21181b.f69020n, f13, 0.0f, f13, 4);
                C5574a1 c5574a1M8172a4 = C5569Y0.m8172a(kVar2, bVar4, c25613qMo31819i, 48);
                int iHashCode6 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280iM8152j3, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a4, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T6, eVar2, c25613qMo31819i);
                C2533x.m4044f(iHashCode6, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c6, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(1028170295);
                if (z13) {
                    aVar3 = aVar;
                    c23176q2 = c23176q;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                } else {
                    aVar3 = aVar;
                    c23176q2 = c23176q;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                }
                c25613qMo31819i.m31917Y(false);
                m29477a(item.f77353d, m29484h(f14, item.f77357h, c25613qMo31819i, (i14 >> 3) & 14), item.f77358i, c25613qMo31819i, 0);
                str = item.f77351b;
                if (str != null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                InterfaceC4280i interfaceC4280iM8152j4 = C5550O0.m8152j(new C5642x0(1.0f, true), C21181b.f69018l, 0.0f, C21181b.f69021o, 0.0f, 10);
                C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                int iHashCode7 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T7 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c7 = C4279h.m6435c(interfaceC4280iM8152j4, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a2, cVar2, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T7, eVar2, c25613qMo31819i);
                C2533x.m4044f(iHashCode7, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                dVar3 = dVar2;
                C25528H1.m31692c(interfaceC4280iM6435c7, dVar3, c25613qMo31819i);
                c25613qMo31819i.mo31810P(571296869);
                str2 = item.f77352c;
                if (str2 != null) {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c26255a2 = c26255a;
                    c23176q3 = c23176q2;
                } else {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c26255a2 = c26255a;
                    c23176q3 = c23176q2;
                }
                c25613qMo31819i.m31917Y(false);
                z16 = item.f77356g;
                str4 = item.f77350a;
                if (z16) {
                    C20618O.f66915a.getClass();
                    spannableStringM27173b = C20618O.m27173b(str4);
                    if (spannableStringM27173b != null) {
                    }
                    if (str4 == null) {
                        string = "";
                    } else {
                        string = str4;
                    }
                } else if (str4 == null) {
                    string = "";
                } else {
                    string = str4;
                }
                C25613q c25613q3 = c25613qMo31819i;
                C23995S5.m30325b(string, null, c23176q3.f77376a, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, null, 0L, 2, false, ((str3 != null || C1708A.m2860Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c25613q3, 1597440, C13449BR.showDescription, 241578);
                c25613qMo31819i = c25613q3;
                c25613qMo31819i.mo31810P(571333995);
                if (z14) {
                    C19981l.m26522d(str3);
                    C23995S5.m30325b(str3, null, c23176q3.f77377b, C4303q.m6512k(15), null, C0761p.f2516d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c25613qMo31819i, 1597440, 24960, 241578);
                    c25613qMo31819i = c25613qMo31819i;
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(z15);
                c25613qMo31819i.mo31810P(1028258302);
                InterfaceC4280i interfaceC4280iM8148f2 = C5550O0.m8148f(aVar3, f15);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode8 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T8 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c8 = C4279h.m6435c(interfaceC4280iM8148f2, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar2, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T8, eVar2, c25613qMo31819i);
                C2533x.m4044f(iHashCode8, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
                C25528H1.m31692c(interfaceC4280iM6435c8, dVar4, c25613qMo31819i);
                m29482f(R.drawable.appwidget_ellipse_play, C13449BR.showMoreOptionsButton, c23176q3.f77377b, C5589f1.m8203n(aVar3, C21181b.f68992M), c25613qMo31819i);
                c25613qMo31819i.m31917Y(z15);
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(z15);
                c25613qMo31819i.m31917Y(z15);
                z17 = z15;
                z18 = z13;
                f17 = f16;
            } else {
                if (i16 != 0) {
                    f12 = C21181b.f69030x;
                } else {
                    f12 = f11;
                }
                if (i12 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                float f110 = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getResources().getConfiguration().fontScale;
                aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8194e3 = C5589f1.m8194e(aVar, 1.0f);
                f13 = C21181b.f69019m;
                InterfaceC4280i interfaceC4280iM8150h3 = C5550O0.m8150h(interfaceC4280iM8194e3, f13, 0.0f, 2);
                C4276e.b bVar5 = InterfaceC4274c.a.f14530k;
                C5584e.k kVar3 = C5584e.f18972a;
                C5574a1 c5574a1M8172a5 = C5569Y0.m8172a(kVar3, bVar5, c25613qMo31819i, 48);
                int iHashCode9 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T9 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c9 = C4279h.m6435c(interfaceC4280iM8150h3, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5574a1M8172a5, cVar, c25613qMo31819i);
                InterfaceC21000g.a.e eVar3 = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T9, eVar3, c25613qMo31819i);
                Integer numValueOf3 = Integer.valueOf(iHashCode9);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf3, bVar);
                c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c9, dVar, c25613qMo31819i);
                f14 = f12;
                InterfaceC4280i interfaceC4280iM8152j5 = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), C21181b.f69020n, f13, 0.0f, f13, 4);
                C5574a1 c5574a1M8172a6 = C5569Y0.m8172a(kVar3, bVar5, c25613qMo31819i, 48);
                int iHashCode10 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T10 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c10 = C4279h.m6435c(interfaceC4280iM8152j5, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a6, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T10, eVar3, c25613qMo31819i);
                C2533x.m4044f(iHashCode10, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c10, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(1028170295);
                if (z13) {
                    aVar3 = aVar;
                    c23176q2 = c23176q;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                } else {
                    aVar3 = aVar;
                    c23176q2 = c23176q;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                }
                c25613qMo31819i.m31917Y(false);
                m29477a(item.f77353d, m29484h(f14, item.f77357h, c25613qMo31819i, (i14 >> 3) & 14), item.f77358i, c25613qMo31819i, 0);
                str = item.f77351b;
                if (str != null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                InterfaceC4280i interfaceC4280iM8152j6 = C5550O0.m8152j(new C5642x0(1.0f, true), C21181b.f69018l, 0.0f, C21181b.f69021o, 0.0f, 10);
                C5647z c5647zM8244a3 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                int iHashCode11 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T11 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c11 = C4279h.m6435c(interfaceC4280iM8152j6, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a3, cVar2, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T11, eVar3, c25613qMo31819i);
                C2533x.m4044f(iHashCode11, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                dVar3 = dVar2;
                C25528H1.m31692c(interfaceC4280iM6435c11, dVar3, c25613qMo31819i);
                c25613qMo31819i.mo31810P(571296869);
                str2 = item.f77352c;
                if (str2 != null) {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c26255a2 = c26255a;
                    c23176q3 = c23176q2;
                } else {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c26255a2 = c26255a;
                    c23176q3 = c23176q2;
                }
                c25613qMo31819i.m31917Y(false);
                z16 = item.f77356g;
                str4 = item.f77350a;
                if (z16) {
                    C20618O.f66915a.getClass();
                    spannableStringM27173b = C20618O.m27173b(str4);
                    if (spannableStringM27173b != null) {
                    }
                    if (str4 == null) {
                        string = "";
                    } else {
                        string = str4;
                    }
                } else if (str4 == null) {
                    string = "";
                } else {
                    string = str4;
                }
                C25613q c25613q4 = c25613qMo31819i;
                C23995S5.m30325b(string, null, c23176q3.f77376a, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, null, 0L, 2, false, ((str3 != null || C1708A.m2860Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c25613q4, 1597440, C13449BR.showDescription, 241578);
                c25613qMo31819i = c25613q4;
                c25613qMo31819i.mo31810P(571333995);
                if (z14) {
                    C19981l.m26522d(str3);
                    C23995S5.m30325b(str3, null, c23176q3.f77377b, C4303q.m6512k(15), null, C0761p.f2516d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c25613qMo31819i, 1597440, 24960, 241578);
                    c25613qMo31819i = c25613qMo31819i;
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(z15);
                c25613qMo31819i.mo31810P(1028258302);
                InterfaceC4280i interfaceC4280iM8148f3 = C5550O0.m8148f(aVar3, f15);
                InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode12 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T12 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c12 = C4279h.m6435c(interfaceC4280iM8148f3, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d3, cVar2, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T12, eVar3, c25613qMo31819i);
                C2533x.m4044f(iHashCode12, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
                C25528H1.m31692c(interfaceC4280iM6435c12, dVar4, c25613qMo31819i);
                m29482f(R.drawable.appwidget_ellipse_play, C13449BR.showMoreOptionsButton, c23176q3.f77377b, C5589f1.m8203n(aVar3, C21181b.f68992M), c25613qMo31819i);
                c25613qMo31819i.m31917Y(z15);
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(z15);
                c25613qMo31819i.m31917Y(z15);
                z17 = z15;
                z18 = z13;
                f17 = f16;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.s
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        boolean z19 = z17;
                        C23184y.m29480d(item, f17, z18, z19, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i15 |= 48;
        f11 = f10;
        i12 = i11 & 4;
        if (i12 != 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                z12 = z10;
                if (c25613qMo31819i.mo31813c(z12)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i15 |= i13;
            }
            i14 = i15 | 3072;
            if ((i14 & 1171) == 1170) {
                if (i16 != 0) {
                    f12 = C21181b.f69030x;
                } else {
                    f12 = f11;
                }
                if (i12 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                float f111 = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getResources().getConfiguration().fontScale;
                aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8194e4 = C5589f1.m8194e(aVar, 1.0f);
                f13 = C21181b.f69019m;
                InterfaceC4280i interfaceC4280iM8150h4 = C5550O0.m8150h(interfaceC4280iM8194e4, f13, 0.0f, 2);
                C4276e.b bVar6 = InterfaceC4274c.a.f14530k;
                C5584e.k kVar4 = C5584e.f18972a;
                C5574a1 c5574a1M8172a7 = C5569Y0.m8172a(kVar4, bVar6, c25613qMo31819i, 48);
                int iHashCode13 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T13 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c13 = C4279h.m6435c(interfaceC4280iM8150h4, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5574a1M8172a7, cVar, c25613qMo31819i);
                InterfaceC21000g.a.e eVar4 = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T13, eVar4, c25613qMo31819i);
                Integer numValueOf4 = Integer.valueOf(iHashCode13);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf4, bVar);
                c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c13, dVar, c25613qMo31819i);
                f14 = f12;
                InterfaceC4280i interfaceC4280iM8152j7 = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), C21181b.f69020n, f13, 0.0f, f13, 4);
                C5574a1 c5574a1M8172a8 = C5569Y0.m8172a(kVar4, bVar6, c25613qMo31819i, 48);
                int iHashCode14 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T14 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c14 = C4279h.m6435c(interfaceC4280iM8152j7, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a8, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T14, eVar4, c25613qMo31819i);
                C2533x.m4044f(iHashCode14, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c14, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(1028170295);
                if (z13) {
                    aVar3 = aVar;
                    c23176q2 = c23176q;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                } else {
                    aVar3 = aVar;
                    c23176q2 = c23176q;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                }
                c25613qMo31819i.m31917Y(false);
                m29477a(item.f77353d, m29484h(f14, item.f77357h, c25613qMo31819i, (i14 >> 3) & 14), item.f77358i, c25613qMo31819i, 0);
                str = item.f77351b;
                if (str != null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                InterfaceC4280i interfaceC4280iM8152j8 = C5550O0.m8152j(new C5642x0(1.0f, true), C21181b.f69018l, 0.0f, C21181b.f69021o, 0.0f, 10);
                C5647z c5647zM8244a4 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                int iHashCode15 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T15 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c15 = C4279h.m6435c(interfaceC4280iM8152j8, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a4, cVar2, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T15, eVar4, c25613qMo31819i);
                C2533x.m4044f(iHashCode15, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                dVar3 = dVar2;
                C25528H1.m31692c(interfaceC4280iM6435c15, dVar3, c25613qMo31819i);
                c25613qMo31819i.mo31810P(571296869);
                str2 = item.f77352c;
                if (str2 != null) {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c26255a2 = c26255a;
                    c23176q3 = c23176q2;
                } else {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c26255a2 = c26255a;
                    c23176q3 = c23176q2;
                }
                c25613qMo31819i.m31917Y(false);
                z16 = item.f77356g;
                str4 = item.f77350a;
                if (z16) {
                    C20618O.f66915a.getClass();
                    spannableStringM27173b = C20618O.m27173b(str4);
                    if (spannableStringM27173b != null) {
                    }
                    if (str4 == null) {
                        string = "";
                    } else {
                        string = str4;
                    }
                } else if (str4 == null) {
                    string = "";
                } else {
                    string = str4;
                }
                C25613q c25613q5 = c25613qMo31819i;
                C23995S5.m30325b(string, null, c23176q3.f77376a, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, null, 0L, 2, false, ((str3 != null || C1708A.m2860Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c25613q5, 1597440, C13449BR.showDescription, 241578);
                c25613qMo31819i = c25613q5;
                c25613qMo31819i.mo31810P(571333995);
                if (z14) {
                    C19981l.m26522d(str3);
                    C23995S5.m30325b(str3, null, c23176q3.f77377b, C4303q.m6512k(15), null, C0761p.f2516d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c25613qMo31819i, 1597440, 24960, 241578);
                    c25613qMo31819i = c25613qMo31819i;
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(z15);
                c25613qMo31819i.mo31810P(1028258302);
                InterfaceC4280i interfaceC4280iM8148f4 = C5550O0.m8148f(aVar3, f15);
                InterfaceC20508a0 interfaceC20508a0M8225d4 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode16 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T16 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c16 = C4279h.m6435c(interfaceC4280iM8148f4, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d4, cVar2, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T16, eVar4, c25613qMo31819i);
                C2533x.m4044f(iHashCode16, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
                C25528H1.m31692c(interfaceC4280iM6435c16, dVar4, c25613qMo31819i);
                m29482f(R.drawable.appwidget_ellipse_play, C13449BR.showMoreOptionsButton, c23176q3.f77377b, C5589f1.m8203n(aVar3, C21181b.f68992M), c25613qMo31819i);
                c25613qMo31819i.m31917Y(z15);
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(z15);
                c25613qMo31819i.m31917Y(z15);
                z17 = z15;
                z18 = z13;
                f17 = f16;
            } else {
                if (i16 != 0) {
                    f12 = C21181b.f69030x;
                } else {
                    f12 = f11;
                }
                if (i12 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
                float f112 = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getResources().getConfiguration().fontScale;
                aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8194e5 = C5589f1.m8194e(aVar, 1.0f);
                f13 = C21181b.f69019m;
                InterfaceC4280i interfaceC4280iM8150h5 = C5550O0.m8150h(interfaceC4280iM8194e5, f13, 0.0f, 2);
                C4276e.b bVar7 = InterfaceC4274c.a.f14530k;
                C5584e.k kVar5 = C5584e.f18972a;
                C5574a1 c5574a1M8172a9 = C5569Y0.m8172a(kVar5, bVar7, c25613qMo31819i, 48);
                int iHashCode17 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T17 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c17 = C4279h.m6435c(interfaceC4280iM8150h5, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5574a1M8172a9, cVar, c25613qMo31819i);
                InterfaceC21000g.a.e eVar5 = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T17, eVar5, c25613qMo31819i);
                Integer numValueOf5 = Integer.valueOf(iHashCode17);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf5, bVar);
                c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c17, dVar, c25613qMo31819i);
                f14 = f12;
                InterfaceC4280i interfaceC4280iM8152j9 = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), C21181b.f69020n, f13, 0.0f, f13, 4);
                C5574a1 c5574a1M8172a10 = C5569Y0.m8172a(kVar5, bVar7, c25613qMo31819i, 48);
                int iHashCode18 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T18 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c18 = C4279h.m6435c(interfaceC4280iM8152j9, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a10, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T18, eVar5, c25613qMo31819i);
                C2533x.m4044f(iHashCode18, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c18, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(1028170295);
                if (z13) {
                    aVar3 = aVar;
                    c23176q2 = c23176q;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                } else {
                    aVar3 = aVar;
                    c23176q2 = c23176q;
                    f15 = f13;
                    dVar2 = dVar;
                    cVar2 = cVar;
                }
                c25613qMo31819i.m31917Y(false);
                m29477a(item.f77353d, m29484h(f14, item.f77357h, c25613qMo31819i, (i14 >> 3) & 14), item.f77358i, c25613qMo31819i, 0);
                str = item.f77351b;
                if (str != null) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                InterfaceC4280i interfaceC4280iM8152j10 = C5550O0.m8152j(new C5642x0(1.0f, true), C21181b.f69018l, 0.0f, C21181b.f69021o, 0.0f, 10);
                C5647z c5647zM8244a5 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                int iHashCode19 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T19 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c19 = C4279h.m6435c(interfaceC4280iM8152j10, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a5, cVar2, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T19, eVar5, c25613qMo31819i);
                C2533x.m4044f(iHashCode19, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                dVar3 = dVar2;
                C25528H1.m31692c(interfaceC4280iM6435c19, dVar3, c25613qMo31819i);
                c25613qMo31819i.mo31810P(571296869);
                str2 = item.f77352c;
                if (str2 != null) {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c26255a2 = c26255a;
                    c23176q3 = c23176q2;
                } else {
                    str3 = str;
                    z15 = true;
                    f16 = f14;
                    bVar2 = bVar;
                    dVar4 = dVar3;
                    c26255a2 = c26255a;
                    c23176q3 = c23176q2;
                }
                c25613qMo31819i.m31917Y(false);
                z16 = item.f77356g;
                str4 = item.f77350a;
                if (z16) {
                    C20618O.f66915a.getClass();
                    spannableStringM27173b = C20618O.m27173b(str4);
                    if (spannableStringM27173b != null) {
                    }
                    if (str4 == null) {
                        string = "";
                    } else {
                        string = str4;
                    }
                } else if (str4 == null) {
                    string = "";
                } else {
                    string = str4;
                }
                C25613q c25613q6 = c25613qMo31819i;
                C23995S5.m30325b(string, null, c23176q3.f77376a, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, null, 0L, 2, false, ((str3 != null || C1708A.m2860Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c25613q6, 1597440, C13449BR.showDescription, 241578);
                c25613qMo31819i = c25613q6;
                c25613qMo31819i.mo31810P(571333995);
                if (z14) {
                    C19981l.m26522d(str3);
                    C23995S5.m30325b(str3, null, c23176q3.f77377b, C4303q.m6512k(15), null, C0761p.f2516d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c25613qMo31819i, 1597440, 24960, 241578);
                    c25613qMo31819i = c25613qMo31819i;
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(z15);
                c25613qMo31819i.mo31810P(1028258302);
                InterfaceC4280i interfaceC4280iM8148f5 = C5550O0.m8148f(aVar3, f15);
                InterfaceC20508a0 interfaceC20508a0M8225d5 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode110 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T110 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c110 = C4279h.m6435c(interfaceC4280iM8148f5, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d5, cVar2, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T110, eVar5, c25613qMo31819i);
                C2533x.m4044f(iHashCode110, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
                C25528H1.m31692c(interfaceC4280iM6435c110, dVar4, c25613qMo31819i);
                m29482f(R.drawable.appwidget_ellipse_play, C13449BR.showMoreOptionsButton, c23176q3.f77377b, C5589f1.m8203n(aVar3, C21181b.f68992M), c25613qMo31819i);
                c25613qMo31819i.m31917Y(z15);
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(z15);
                c25613qMo31819i.m31917Y(z15);
                z17 = z15;
                z18 = z13;
                f17 = f16;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.s
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        boolean z19 = z17;
                        C23184y.m29480d(item, f17, z18, z19, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i15 |= C13449BR.showDescription;
        z12 = z10;
        i14 = i15 | 3072;
        if ((i14 & 1171) == 1170) {
            if (i16 != 0) {
                f12 = C21181b.f69030x;
            } else {
                f12 = f11;
            }
            if (i12 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
            float f113 = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getResources().getConfiguration().fontScale;
            aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e6 = C5589f1.m8194e(aVar, 1.0f);
            f13 = C21181b.f69019m;
            InterfaceC4280i interfaceC4280iM8150h6 = C5550O0.m8150h(interfaceC4280iM8194e6, f13, 0.0f, 2);
            C4276e.b bVar8 = InterfaceC4274c.a.f14530k;
            C5584e.k kVar6 = C5584e.f18972a;
            C5574a1 c5574a1M8172a11 = C5569Y0.m8172a(kVar6, bVar8, c25613qMo31819i, 48);
            int iHashCode111 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T111 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c111 = C4279h.m6435c(interfaceC4280iM8150h6, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a11, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar6 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T111, eVar6, c25613qMo31819i);
            Integer numValueOf6 = Integer.valueOf(iHashCode111);
            bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf6, bVar);
            c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c111, dVar, c25613qMo31819i);
            f14 = f12;
            InterfaceC4280i interfaceC4280iM8152j11 = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), C21181b.f69020n, f13, 0.0f, f13, 4);
            C5574a1 c5574a1M8172a12 = C5569Y0.m8172a(kVar6, bVar8, c25613qMo31819i, 48);
            int iHashCode112 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T112 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c112 = C4279h.m6435c(interfaceC4280iM8152j11, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a12, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T112, eVar6, c25613qMo31819i);
            C2533x.m4044f(iHashCode112, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c112, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1028170295);
            if (z13) {
                aVar3 = aVar;
                c23176q2 = c23176q;
                f15 = f13;
                dVar2 = dVar;
                cVar2 = cVar;
            } else {
                aVar3 = aVar;
                c23176q2 = c23176q;
                f15 = f13;
                dVar2 = dVar;
                cVar2 = cVar;
            }
            c25613qMo31819i.m31917Y(false);
            m29477a(item.f77353d, m29484h(f14, item.f77357h, c25613qMo31819i, (i14 >> 3) & 14), item.f77358i, c25613qMo31819i, 0);
            str = item.f77351b;
            if (str != null) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iM8152j12 = C5550O0.m8152j(new C5642x0(1.0f, true), C21181b.f69018l, 0.0f, C21181b.f69021o, 0.0f, 10);
            C5647z c5647zM8244a6 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
            int iHashCode113 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T113 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c113 = C4279h.m6435c(interfaceC4280iM8152j12, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a6, cVar2, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T113, eVar6, c25613qMo31819i);
            C2533x.m4044f(iHashCode113, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            dVar3 = dVar2;
            C25528H1.m31692c(interfaceC4280iM6435c113, dVar3, c25613qMo31819i);
            c25613qMo31819i.mo31810P(571296869);
            str2 = item.f77352c;
            if (str2 != null) {
                str3 = str;
                z15 = true;
                f16 = f14;
                bVar2 = bVar;
                dVar4 = dVar3;
                c26255a2 = c26255a;
                c23176q3 = c23176q2;
            } else {
                str3 = str;
                z15 = true;
                f16 = f14;
                bVar2 = bVar;
                dVar4 = dVar3;
                c26255a2 = c26255a;
                c23176q3 = c23176q2;
            }
            c25613qMo31819i.m31917Y(false);
            z16 = item.f77356g;
            str4 = item.f77350a;
            if (z16) {
                C20618O.f66915a.getClass();
                spannableStringM27173b = C20618O.m27173b(str4);
                if (spannableStringM27173b != null) {
                }
                if (str4 == null) {
                    string = "";
                } else {
                    string = str4;
                }
            } else if (str4 == null) {
                string = "";
            } else {
                string = str4;
            }
            C25613q c25613q7 = c25613qMo31819i;
            C23995S5.m30325b(string, null, c23176q3.f77376a, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, null, 0L, 2, false, ((str3 != null || C1708A.m2860Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c25613q7, 1597440, C13449BR.showDescription, 241578);
            c25613qMo31819i = c25613q7;
            c25613qMo31819i.mo31810P(571333995);
            if (z14) {
                C19981l.m26522d(str3);
                C23995S5.m30325b(str3, null, c23176q3.f77377b, C4303q.m6512k(15), null, C0761p.f2516d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c25613qMo31819i, 1597440, 24960, 241578);
                c25613qMo31819i = c25613qMo31819i;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(z15);
            c25613qMo31819i.mo31810P(1028258302);
            InterfaceC4280i interfaceC4280iM8148f6 = C5550O0.m8148f(aVar3, f15);
            InterfaceC20508a0 interfaceC20508a0M8225d6 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode114 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T114 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c114 = C4279h.m6435c(interfaceC4280iM8148f6, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d6, cVar2, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T114, eVar6, c25613qMo31819i);
            C2533x.m4044f(iHashCode114, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
            C25528H1.m31692c(interfaceC4280iM6435c114, dVar4, c25613qMo31819i);
            m29482f(R.drawable.appwidget_ellipse_play, C13449BR.showMoreOptionsButton, c23176q3.f77377b, C5589f1.m8203n(aVar3, C21181b.f68992M), c25613qMo31819i);
            c25613qMo31819i.m31917Y(z15);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(z15);
            c25613qMo31819i.m31917Y(z15);
            z17 = z15;
            z18 = z13;
            f17 = f16;
        } else {
            if (i16 != 0) {
                f12 = C21181b.f69030x;
            } else {
                f12 = f11;
            }
            if (i12 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            c23176q = (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a);
            float f114 = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getResources().getConfiguration().fontScale;
            aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e7 = C5589f1.m8194e(aVar, 1.0f);
            f13 = C21181b.f69019m;
            InterfaceC4280i interfaceC4280iM8150h7 = C5550O0.m8150h(interfaceC4280iM8194e7, f13, 0.0f, 2);
            C4276e.b bVar9 = InterfaceC4274c.a.f14530k;
            C5584e.k kVar7 = C5584e.f18972a;
            C5574a1 c5574a1M8172a13 = C5569Y0.m8172a(kVar7, bVar9, c25613qMo31819i, 48);
            int iHashCode115 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T115 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c115 = C4279h.m6435c(interfaceC4280iM8150h7, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a13, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar7 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T115, eVar7, c25613qMo31819i);
            Integer numValueOf7 = Integer.valueOf(iHashCode115);
            bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf7, bVar);
            c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c115, dVar, c25613qMo31819i);
            f14 = f12;
            InterfaceC4280i interfaceC4280iM8152j13 = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), C21181b.f69020n, f13, 0.0f, f13, 4);
            C5574a1 c5574a1M8172a14 = C5569Y0.m8172a(kVar7, bVar9, c25613qMo31819i, 48);
            int iHashCode116 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T116 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c116 = C4279h.m6435c(interfaceC4280iM8152j13, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a14, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T116, eVar7, c25613qMo31819i);
            C2533x.m4044f(iHashCode116, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c116, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1028170295);
            if (z13) {
                aVar3 = aVar;
                c23176q2 = c23176q;
                f15 = f13;
                dVar2 = dVar;
                cVar2 = cVar;
            } else {
                aVar3 = aVar;
                c23176q2 = c23176q;
                f15 = f13;
                dVar2 = dVar;
                cVar2 = cVar;
            }
            c25613qMo31819i.m31917Y(false);
            m29477a(item.f77353d, m29484h(f14, item.f77357h, c25613qMo31819i, (i14 >> 3) & 14), item.f77358i, c25613qMo31819i, 0);
            str = item.f77351b;
            if (str != null) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iM8152j14 = C5550O0.m8152j(new C5642x0(1.0f, true), C21181b.f69018l, 0.0f, C21181b.f69021o, 0.0f, 10);
            C5647z c5647zM8244a7 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
            int iHashCode117 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T117 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c117 = C4279h.m6435c(interfaceC4280iM8152j14, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a7, cVar2, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T117, eVar7, c25613qMo31819i);
            C2533x.m4044f(iHashCode117, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            dVar3 = dVar2;
            C25528H1.m31692c(interfaceC4280iM6435c117, dVar3, c25613qMo31819i);
            c25613qMo31819i.mo31810P(571296869);
            str2 = item.f77352c;
            if (str2 != null) {
                str3 = str;
                z15 = true;
                f16 = f14;
                bVar2 = bVar;
                dVar4 = dVar3;
                c26255a2 = c26255a;
                c23176q3 = c23176q2;
            } else {
                str3 = str;
                z15 = true;
                f16 = f14;
                bVar2 = bVar;
                dVar4 = dVar3;
                c26255a2 = c26255a;
                c23176q3 = c23176q2;
            }
            c25613qMo31819i.m31917Y(false);
            z16 = item.f77356g;
            str4 = item.f77350a;
            if (z16) {
                C20618O.f66915a.getClass();
                spannableStringM27173b = C20618O.m27173b(str4);
                if (spannableStringM27173b != null) {
                }
                if (str4 == null) {
                    string = "";
                } else {
                    string = str4;
                }
            } else if (str4 == null) {
                string = "";
            } else {
                string = str4;
            }
            C25613q c25613q8 = c25613qMo31819i;
            C23995S5.m30325b(string, null, c23176q3.f77376a, C4303q.m6512k(15), null, C0761p.f2517e, null, 0L, null, null, 0L, 2, false, ((str3 != null || C1708A.m2860Q(str3)) && r18 < 1.5f) ? 2 : z15, 0, null, null, c25613q8, 1597440, C13449BR.showDescription, 241578);
            c25613qMo31819i = c25613q8;
            c25613qMo31819i.mo31810P(571333995);
            if (z14) {
                C19981l.m26522d(str3);
                C23995S5.m30325b(str3, null, c23176q3.f77377b, C4303q.m6512k(15), null, C0761p.f2516d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c25613qMo31819i, 1597440, 24960, 241578);
                c25613qMo31819i = c25613qMo31819i;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(z15);
            c25613qMo31819i.mo31810P(1028258302);
            InterfaceC4280i interfaceC4280iM8148f7 = C5550O0.m8148f(aVar3, f15);
            InterfaceC20508a0 interfaceC20508a0M8225d7 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode118 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T118 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c118 = C4279h.m6435c(interfaceC4280iM8148f7, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d7, cVar2, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T118, eVar7, c25613qMo31819i);
            C2533x.m4044f(iHashCode118, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
            C25528H1.m31692c(interfaceC4280iM6435c118, dVar4, c25613qMo31819i);
            m29482f(R.drawable.appwidget_ellipse_play, C13449BR.showMoreOptionsButton, c23176q3.f77377b, C5589f1.m8203n(aVar3, C21181b.f68992M), c25613qMo31819i);
            c25613qMo31819i.m31917Y(z15);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(z15);
            c25613qMo31819i.m31917Y(z15);
            z17 = z15;
            z18 = z13;
            f17 = f16;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.s
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    boolean z19 = z17;
                    C23184y.m29480d(item, f17, z18, z19, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m29481e(final int i10, final C7017y c7017y, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, int i11) {
        InterfaceC4280i interfaceC4280i2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1622889428);
        int i12 = (c25613qMo31819i.mo31809O(c7017y) ? 32 : 16) | i11 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128);
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            c25613qMo31819i.mo31810P(1037344591);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C4743b(8);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1037348629);
            boolean z10 = (i12 & 112) == 32;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: sc.w
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        ImageView imageView = (ImageView) obj;
                        C19981l.m26525g(imageView, "imageView");
                        imageView.setImageResource(i10);
                        C7017y c7017y2 = c7017y;
                        if (c7017y2 != null) {
                            imageView.setColorFilter(C1255m.m2187L(c7017y2.f23614a), PorterDuff.Mode.SRC_IN);
                        } else {
                            imageView.clearColorFilter();
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            interfaceC4280i2 = interfaceC4280i;
            C4926e.m7171b(interfaceC21233l, interfaceC4280i2, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, ((i12 >> 3) & 112) | 6, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10173D(i10, c7017y, interfaceC4280i2, i11);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m29482f(final int i10, final int i11, final long j10, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n) {
        final InterfaceC4280i interfaceC4280i2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1580915201);
        int i12 = (c25613qMo31819i.mo31816f(j10) ? 32 : 16) | i11;
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            c25613qMo31819i.mo31810P(949181918);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C5649z1(7);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(949185965);
            boolean z10 = (i12 & 112) == 32;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: sc.u
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        ImageView imageView = (ImageView) obj;
                        C19981l.m26525g(imageView, "imageView");
                        imageView.setImageResource(i10);
                        imageView.setColorFilter(C1255m.m2187L(j10), PorterDuff.Mode.SRC_IN);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C4926e.m7171b(interfaceC21233l, interfaceC4280i, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, 54, 0);
            interfaceC4280i2 = interfaceC4280i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, i11, j10, interfaceC4280i2) { // from class: sc.v

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ int f77398a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f77399b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC4280i f77400c;

                {
                    this.f77399b = j10;
                    this.f77400c = interfaceC4280i2;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(391);
                    long j11 = this.f77399b;
                    InterfaceC4280i interfaceC4280i3 = this.f77400c;
                    C23184y.m29482f(this.f77398a, iM16738m, j11, interfaceC4280i3, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m29483g(final String str, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(931903053);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            float f10 = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getResources().getConfiguration().fontScale;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            float f11 = C21181b.f69016j;
            InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(aVar, f11, C21181b.f69026t / f10, (2 * f11) + 6, 4);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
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
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C23995S5.m30325b(str, null, ((C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a)).f77378c, C4303q.m6512k(17), null, C0761p.f2517e, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, c25613qMo31819i, (i11 & 14) | 1597440, 24960, 241578);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: sc.t
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C23184y.m29483g(str, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC4280i m29484h(float f10, boolean z10, InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1302846441);
        InterfaceC4280i interfaceC4280iM29485i = m29485i(f10, z10 ? C8365h.f29043a : C8365h.m10884a(C21181b.m27875a(f10) + C21181b.f68981B), interfaceC25604n);
        interfaceC25604n.mo31804J();
        return interfaceC4280iM29485i;
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC4280i m29485i(float f10, C8364g shape, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(shape, "shape");
        interfaceC25604n.mo31810P(105579300);
        InterfaceC4280i interfaceC4280iM4782a = C2949E.m4782a(C21181b.f68981B, C23396a.m29690a(interfaceC25604n, R.color.appwidget_image_outline_color), C3300f.m5179f(C5589f1.m8203n(InterfaceC4280i.a.f14547a, f10), shape), shape);
        interfaceC25604n.mo31804J();
        return interfaceC4280iM4782a;
    }
}
