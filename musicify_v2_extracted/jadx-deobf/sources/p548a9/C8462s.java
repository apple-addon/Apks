package p548a9;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1852h;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5515B;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p438V0.C6981a0;
import p488Xb.C7789m;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23880C1;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: a9.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8462s {
    /* JADX INFO: renamed from: a */
    public static final void m10969a(InterfaceC4280i interfaceC4280i, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(60462919);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        }
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C3300f.m5179f(C5589f1.m8194e(interfaceC4280i, 1.0f), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36233i), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q, C6981a0.f23513a);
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
            c25550s0M31919a0.f87827d = new C8460q(interfaceC4280i, c1852h, i10, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m10970b(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-617835447);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C23880C1.m30274a(C5550O0.m8152j(InterfaceC4280i.a.f14547a, C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_horizontal_padding), 0.0f, 0.0f, 0.0f, 14), C0953M.m1665f(c25613qMo31819i, R.dimen.horizontal_divider_thickness), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36167G, c25613qMo31819i, 0, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C8459p(i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0148  */
    /* JADX WARN: Code duplicated, block: B:102:0x014b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0150  */
    /* JADX WARN: Code duplicated, block: B:106:0x0153  */
    /* JADX WARN: Code duplicated, block: B:109:0x0158  */
    /* JADX WARN: Code duplicated, block: B:110:0x015b  */
    /* JADX WARN: Code duplicated, block: B:112:0x015f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0162  */
    /* JADX WARN: Code duplicated, block: B:115:0x0166  */
    /* JADX WARN: Code duplicated, block: B:116:0x0169  */
    /* JADX WARN: Code duplicated, block: B:119:0x016e  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:123:0x01be  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:127:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:131:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00be  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:79:0x0101  */
    /* JADX WARN: Code duplicated, block: B:81:0x0107  */
    /* JADX WARN: Code duplicated, block: B:82:0x010a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0111  */
    /* JADX WARN: Code duplicated, block: B:93:0x013b  */
    /* JADX WARN: Code duplicated, block: B:95:0x013f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0141  */
    /* JADX WARN: Code duplicated, block: B:99:0x0145  */
    /* JADX INFO: renamed from: c */
    public static final void m10971c(final String value, final InterfaceC21233l onValueChange, InterfaceC4280i.a aVar, InterfaceC4280i interfaceC4280i, String str, String str2, boolean z10, int i10, int i11, InterfaceC21222a interfaceC21222a, C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i12, final int i13, final int i14) {
        InterfaceC4280i interfaceC4280i2;
        int i15;
        String str3;
        int i16;
        String str4;
        int i17;
        boolean z11;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        InterfaceC4280i.a aVar2;
        InterfaceC4280i interfaceC4280i3;
        String str5;
        boolean z12;
        int i30;
        int i31;
        InterfaceC21222a interfaceC21222a2;
        C20956E.a aVar3;
        boolean z13;
        String str6;
        final String str7;
        final boolean z14;
        final int i32;
        final int i33;
        final InterfaceC21222a interfaceC21222a3;
        final C1852h c1852h2;
        final String str8;
        final InterfaceC4280i.a aVar4;
        final InterfaceC4280i interfaceC4280i4;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(value, "value");
        C19981l.m26525g(onValueChange, "onValueChange");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1927214888);
        int i34 = i12 | (c25613qMo31819i.mo31809O(value) ? 4 : 2) | (c25613qMo31819i.mo31797C(onValueChange) ? 32 : 16);
        int i35 = i34 | C13449BR.showDescription;
        int i36 = i14 & 8;
        if (i36 != 0) {
            i15 = i34 | 3456;
            interfaceC4280i2 = interfaceC4280i;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i15 = i35 | (c25613qMo31819i.mo31809O(interfaceC4280i2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i37 = i14 & 16;
        if (i37 != 0) {
            i16 = i15 | 24576;
            str3 = str;
        } else {
            str3 = str;
            i16 = i15 | (c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        }
        int i38 = i14 & 32;
        if (i38 != 0) {
            i17 = i16 | 196608;
            str4 = str2;
        } else {
            str4 = str2;
            i17 = i16 | (c25613qMo31819i.mo31809O(str4) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        }
        int i39 = i14 & 64;
        if (i39 == 0) {
            if ((i12 & 1572864) == 0) {
                z11 = z10;
                i17 |= c25613qMo31819i.mo31813c(z11) ? 1048576 : 524288;
            }
            i18 = i14 & 128;
            if (i18 != 0) {
                i17 |= 12582912;
                i19 = i10;
            } else {
                i19 = i10;
                if ((i12 & 12582912) == 0) {
                    if (c25613qMo31819i.mo31815e(i19)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i17 |= i20;
                }
            }
            i21 = i14 & 256;
            if (i21 != 0) {
                i17 |= 100663296;
            } else if ((i12 & 100663296) == 0) {
                if (c25613qMo31819i.mo31815e(i11)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i17 |= i22;
            }
            i23 = i14 & 512;
            if (i23 != 0) {
                i25 = i17 | C16311C.ENCODING_PCM_32BIT;
            } else {
                if (c25613qMo31819i.mo31797C(interfaceC21222a)) {
                    i24 = 536870912;
                } else {
                    i24 = 268435456;
                }
                i25 = i17 | i24;
            }
            i26 = i25;
            i27 = i14 & 1024;
            if (i27 != 0) {
                i28 = 6;
            } else if ((i13 & 6) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h)) {
                    i29 = 4;
                } else {
                    i29 = 2;
                }
                i28 = i13 | i29;
            } else {
                i28 = i13;
            }
            if ((i26 & 306783379) != 306783378 && (i28 & 3) == 2 && c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.mo31803I();
                interfaceC21222a3 = interfaceC21222a;
                i32 = i19;
                str8 = str3;
                str7 = str4;
                z14 = z11;
                i33 = i11;
                c1852h2 = c1852h;
                interfaceC4280i4 = interfaceC4280i2;
                aVar4 = aVar;
            } else {
                aVar2 = InterfaceC4280i.a.f14547a;
                if (i36 != 0) {
                    interfaceC4280i3 = aVar2;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i37 != 0) {
                    str3 = null;
                }
                if (i38 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i39 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (i18 != 0) {
                    i30 = 1;
                } else {
                    i30 = i19;
                }
                if (i21 != 0) {
                    i31 = 6;
                } else {
                    i31 = i11;
                }
                if (i23 != 0) {
                    interfaceC21222a2 = null;
                } else {
                    interfaceC21222a2 = interfaceC21222a;
                }
                C1852h c1852h3 = i27 == 0 ? c1852h : null;
                InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C5589f1.m8197h(C5589f1.m8194e(aVar2, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.preference_view_height), 0.0f, 2), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_horizontal_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_vertical_padding));
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar3 = InterfaceC21000g.a.f68441b;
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
                c25613qMo31819i.mo31810P(-103460593);
                if (str3 == null) {
                    z13 = false;
                    str6 = str3;
                } else {
                    String str9 = str3;
                    z13 = false;
                    C23995S5.m30325b(str9, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131066);
                    str6 = str9;
                    c25613qMo31819i = c25613qMo31819i;
                    C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.smaller_margin_4)), c25613qMo31819i);
                }
                c25613qMo31819i.m31917Y(z13);
                int i40 = i26 << 3;
                C1852h c1852h4 = c1852h3;
                String str10 = str5;
                boolean z15 = z12;
                int i41 = i30;
                int i42 = i31;
                InterfaceC21222a interfaceC21222a4 = interfaceC21222a2;
                C7789m.m10249a(C5589f1.m8194e(interfaceC4280i3, 1.0f), value, onValueChange, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), 0, str10, null, false, true, z15, i41, i42, interfaceC21222a4, c1852h4, null, c25613qMo31819i, (i40 & 896) | (i40 & 112) | 100663296 | (i26 & 458752) | ((i26 << 9) & 1879048192), ((i26 >> 21) & 1022) | ((i28 << 9) & 7168), 16592);
                c25613qMo31819i.m31917Y(true);
                str7 = str10;
                z14 = z15;
                i32 = i41;
                i33 = i42;
                interfaceC21222a3 = interfaceC21222a4;
                c1852h2 = c1852h4;
                str8 = str6;
                aVar4 = aVar2;
                interfaceC4280i4 = interfaceC4280i3;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: a9.r
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i12 | 1);
                        int iM16738m2 = C13017o.m16738m(i13);
                        C1852h c1852h5 = c1852h2;
                        int i43 = i14;
                        C8462s.m10971c(value, onValueChange, aVar4, interfaceC4280i4, str8, str7, z14, i32, i33, interfaceC21222a3, c1852h5, (InterfaceC25604n) obj, iM16738m, iM16738m2, i43);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i17 |= 1572864;
        z11 = z10;
        i18 = i14 & 128;
        if (i18 != 0) {
            i17 |= 12582912;
            i19 = i10;
        } else {
            i19 = i10;
            if ((i12 & 12582912) == 0) {
                if (c25613qMo31819i.mo31815e(i19)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i17 |= i20;
            }
        }
        i21 = i14 & 256;
        if (i21 != 0) {
            i17 |= 100663296;
        } else if ((i12 & 100663296) == 0) {
            if (c25613qMo31819i.mo31815e(i11)) {
                i22 = 67108864;
            } else {
                i22 = 33554432;
            }
            i17 |= i22;
        }
        i23 = i14 & 512;
        if (i23 != 0) {
            i25 = i17 | C16311C.ENCODING_PCM_32BIT;
        } else {
            if (c25613qMo31819i.mo31797C(interfaceC21222a)) {
                i24 = 536870912;
            } else {
                i24 = 268435456;
            }
            i25 = i17 | i24;
        }
        i26 = i25;
        i27 = i14 & 1024;
        if (i27 != 0) {
            i28 = 6;
        } else if ((i13 & 6) == 0) {
            if (c25613qMo31819i.mo31797C(c1852h)) {
                i29 = 4;
            } else {
                i29 = 2;
            }
            i28 = i13 | i29;
        } else {
            i28 = i13;
        }
        if ((i26 & 306783379) != 306783378) {
            aVar2 = InterfaceC4280i.a.f14547a;
            if (i36 != 0) {
                interfaceC4280i3 = aVar2;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i37 != 0) {
                str3 = null;
            }
            if (i38 != 0) {
                str5 = null;
            } else {
                str5 = str4;
            }
            if (i39 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (i18 != 0) {
                i30 = 1;
            } else {
                i30 = i19;
            }
            if (i21 != 0) {
                i31 = 6;
            } else {
                i31 = i11;
            }
            if (i23 != 0) {
                interfaceC21222a2 = null;
            } else {
                interfaceC21222a2 = interfaceC21222a;
            }
            if (i27 == 0) {
            }
            InterfaceC4280i interfaceC4280iM8149g2 = C5550O0.m8149g(C5589f1.m8197h(C5589f1.m8194e(aVar2, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.preference_view_height), 0.0f, 2), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_horizontal_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_vertical_padding));
            C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8149g2, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-103460593);
            if (str3 == null) {
                z13 = false;
                str6 = str3;
            } else {
                String str11 = str3;
                z13 = false;
                C23995S5.m30325b(str11, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131066);
                str6 = str11;
                c25613qMo31819i = c25613qMo31819i;
                C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.smaller_margin_4)), c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(z13);
            int i43 = i26 << 3;
            C1852h c1852h5 = c1852h3;
            String str12 = str5;
            boolean z16 = z12;
            int i44 = i30;
            int i45 = i31;
            InterfaceC21222a interfaceC21222a5 = interfaceC21222a2;
            C7789m.m10249a(C5589f1.m8194e(interfaceC4280i3, 1.0f), value, onValueChange, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), 0, str12, null, false, true, z16, i44, i45, interfaceC21222a5, c1852h5, null, c25613qMo31819i, (i43 & 896) | (i43 & 112) | 100663296 | (i26 & 458752) | ((i26 << 9) & 1879048192), ((i26 >> 21) & 1022) | ((i28 << 9) & 7168), 16592);
            c25613qMo31819i.m31917Y(true);
            str7 = str12;
            z14 = z16;
            i32 = i44;
            i33 = i45;
            interfaceC21222a3 = interfaceC21222a5;
            c1852h2 = c1852h5;
            str8 = str6;
            aVar4 = aVar2;
            interfaceC4280i4 = interfaceC4280i3;
        } else {
            aVar2 = InterfaceC4280i.a.f14547a;
            if (i36 != 0) {
                interfaceC4280i3 = aVar2;
            } else {
                interfaceC4280i3 = interfaceC4280i2;
            }
            if (i37 != 0) {
                str3 = null;
            }
            if (i38 != 0) {
                str5 = null;
            } else {
                str5 = str4;
            }
            if (i39 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (i18 != 0) {
                i30 = 1;
            } else {
                i30 = i19;
            }
            if (i21 != 0) {
                i31 = 6;
            } else {
                i31 = i11;
            }
            if (i23 != 0) {
                interfaceC21222a2 = null;
            } else {
                interfaceC21222a2 = interfaceC21222a;
            }
            if (i27 == 0) {
            }
            InterfaceC4280i interfaceC4280iM8149g3 = C5550O0.m8149g(C5589f1.m8197h(C5589f1.m8194e(aVar2, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.preference_view_height), 0.0f, 2), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_horizontal_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_vertical_padding));
            C5647z c5647zM8244a3 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8149g3, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-103460593);
            if (str3 == null) {
                z13 = false;
                str6 = str3;
            } else {
                String str13 = str3;
                z13 = false;
                C23995S5.m30325b(str13, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131066);
                str6 = str13;
                c25613qMo31819i = c25613qMo31819i;
                C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.smaller_margin_4)), c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(z13);
            int i46 = i26 << 3;
            C1852h c1852h6 = c1852h3;
            String str14 = str5;
            boolean z17 = z12;
            int i47 = i30;
            int i48 = i31;
            InterfaceC21222a interfaceC21222a6 = interfaceC21222a2;
            C7789m.m10249a(C5589f1.m8194e(interfaceC4280i3, 1.0f), value, onValueChange, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), 0, str14, null, false, true, z17, i47, i48, interfaceC21222a6, c1852h6, null, c25613qMo31819i, (i46 & 896) | (i46 & 112) | 100663296 | (i26 & 458752) | ((i26 << 9) & 1879048192), ((i26 >> 21) & 1022) | ((i28 << 9) & 7168), 16592);
            c25613qMo31819i.m31917Y(true);
            str7 = str14;
            z14 = z17;
            i32 = i47;
            i33 = i48;
            interfaceC21222a3 = interfaceC21222a6;
            c1852h2 = c1852h6;
            str8 = str6;
            aVar4 = aVar2;
            interfaceC4280i4 = interfaceC4280i3;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: a9.r
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i12 | 1);
                    int iM16738m2 = C13017o.m16738m(i13);
                    C1852h c1852h7 = c1852h2;
                    int i49 = i14;
                    C8462s.m10971c(value, onValueChange, aVar4, interfaceC4280i4, str8, str7, z14, i32, i33, interfaceC21222a3, c1852h7, (InterfaceC25604n) obj, iM16738m, iM16738m2, i49);
                    return Unit.f64582a;
                }
            };
        }
    }
}
