package p011a9;

import E1.M;
import H0.h;
import K.C1565w;
import Kf.f;
import O0.c;
import O0.i;
import Rb.n;
import S.B;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import V0.a0;
import Xb.m;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p036bc.a;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p446w0.C1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s {
    public static final void a(i iVar, h hVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(60462919);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        }
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i13 != 0) {
                iVar = i.a.f14365a;
            }
            i iVarB = C1565w.b(f.f(C2062f1.e(iVar, 1.0f), ((p036bc.f) c6994qI.y(n.f17011f)).f35684i), ((a) c6994qI.y(n.f17009d)).f35659q, a0.f23213a);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            hVar.invoke(B.f18549a, c6994qI, 54);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new q(iVar, hVar, i10, i11);
        }
    }

    public static final void b(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-617835447);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C1.a(O0.j(i.a.f14365a, M.f(c6994qI, R.dimen.settings_list_item_horizontal_padding), 0.0f, 0.0f, 0.0f, 14), M.f(c6994qI, R.dimen.horizontal_divider_thickness), ((a) c6994qI.y(n.f17009d)).f35620G, c6994qI, 0, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10);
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
    public static final void c(final String value, final l onValueChange, i.a aVar, i iVar, String str, String str2, boolean z10, int i10, int i11, p308oi.a aVar2, h hVar, InterfaceC6988n interfaceC6988n, final int i12, final int i13, final int i14) {
        i iVar2;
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
        i.a aVar3;
        i iVar3;
        String str5;
        boolean z12;
        int i30;
        int i31;
        p308oi.a aVar4;
        E.a aVar5;
        boolean z13;
        String str6;
        final String str7;
        final boolean z14;
        final int i32;
        final int i33;
        final p308oi.a aVar6;
        final h hVar2;
        final String str8;
        final i.a aVar7;
        final i iVar4;
        S0 s0A0;
        kotlin.jvm.internal.l.g(value, "value");
        kotlin.jvm.internal.l.g(onValueChange, "onValueChange");
        C6994q c6994qI = interfaceC6988n.i(-1927214888);
        int i34 = i12 | (c6994qI.O(value) ? 4 : 2) | (c6994qI.C(onValueChange) ? 32 : 16);
        int i35 = i34 | BR.showDescription;
        int i36 = i14 & 8;
        if (i36 != 0) {
            i15 = i34 | 3456;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            i15 = i35 | (c6994qI.O(iVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i37 = i14 & 16;
        if (i37 != 0) {
            i16 = i15 | 24576;
            str3 = str;
        } else {
            str3 = str;
            i16 = i15 | (c6994qI.O(str3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        }
        int i38 = i14 & 32;
        if (i38 != 0) {
            i17 = i16 | 196608;
            str4 = str2;
        } else {
            str4 = str2;
            i17 = i16 | (c6994qI.O(str4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE);
        }
        int i39 = i14 & 64;
        if (i39 == 0) {
            if ((i12 & 1572864) == 0) {
                z11 = z10;
                i17 |= c6994qI.c(z11) ? 1048576 : 524288;
            }
            i18 = i14 & 128;
            if (i18 != 0) {
                i17 |= 12582912;
                i19 = i10;
            } else {
                i19 = i10;
                if ((i12 & 12582912) == 0) {
                    if (c6994qI.e(i19)) {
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
                if (c6994qI.e(i11)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i17 |= i22;
            }
            i23 = i14 & 512;
            if (i23 != 0) {
                i25 = i17 | C.ENCODING_PCM_32BIT;
            } else {
                if (c6994qI.C(aVar2)) {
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
                if (c6994qI.C(hVar)) {
                    i29 = 4;
                } else {
                    i29 = 2;
                }
                i28 = i13 | i29;
            } else {
                i28 = i13;
            }
            if ((i26 & 306783379) != 306783378 && (i28 & 3) == 2 && c6994qI.j()) {
                c6994qI.I();
                aVar6 = aVar2;
                i32 = i19;
                str8 = str3;
                str7 = str4;
                z14 = z11;
                i33 = i11;
                hVar2 = hVar;
                iVar4 = iVar2;
                aVar7 = aVar;
            } else {
                aVar3 = i.a.f14365a;
                if (i36 != 0) {
                    iVar3 = aVar3;
                } else {
                    iVar3 = iVar2;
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
                    aVar4 = null;
                } else {
                    aVar4 = aVar2;
                }
                h hVar3 = i27 == 0 ? hVar : null;
                i iVarG = O0.g(C2062f1.h(C2062f1.e(aVar3, 1.0f), M.f(c6994qI, R.dimen.preference_view_height), 0.0f, 2), M.f(c6994qI, R.dimen.settings_list_item_horizontal_padding), M.f(c6994qI, R.dimen.settings_list_item_vertical_padding));
                C2103z c2103zA = C2099x.a(C2057e.f18735e, c.a.f14350m, c6994qI, 6);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                i iVarC = O0.h.c(iVarG, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar5 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar5);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                c6994qI.P(-103460593);
                if (str3 == null) {
                    z13 = false;
                    str6 = str3;
                } else {
                    String str9 = str3;
                    z13 = false;
                    S5.b(str9, null, ((a) c6994qI.y(n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).w.d(c6994qI), c6994qI, 0, 0, 131066);
                    str6 = str9;
                    c6994qI = c6994qI;
                    M.c(C2062f1.f(aVar3, M.f(c6994qI, R.dimen.smaller_margin_4)), c6994qI);
                }
                c6994qI.Y(z13);
                int i40 = i26 << 3;
                h hVar4 = hVar3;
                String str10 = str5;
                boolean z15 = z12;
                int i41 = i30;
                int i42 = i31;
                p308oi.a aVar8 = aVar4;
                m.a(C2062f1.e(iVar3, 1.0f), value, onValueChange, ((g) c6994qI.y(n.f17010e)).l.d(c6994qI), 0, str10, null, false, true, z15, i41, i42, aVar8, hVar4, null, c6994qI, (i40 & 896) | (i40 & 112) | 100663296 | (i26 & 458752) | ((i26 << 9) & 1879048192), ((i26 >> 21) & 1022) | ((i28 << 9) & 7168), 16592);
                c6994qI.Y(true);
                str7 = str10;
                z14 = z15;
                i32 = i41;
                i33 = i42;
                aVar6 = aVar8;
                hVar2 = hVar4;
                str8 = str6;
                aVar7 = aVar3;
                iVar4 = iVar3;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: a9.r
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i12 | 1);
                        int iM2 = o.m(i13);
                        h hVar5 = hVar2;
                        int i43 = i14;
                        s.c(value, onValueChange, aVar7, iVar4, str8, str7, z14, i32, i33, aVar6, hVar5, (InterfaceC6988n) obj, iM, iM2, i43);
                        return Unit.f62964a;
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
                if (c6994qI.e(i19)) {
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
            if (c6994qI.e(i11)) {
                i22 = 67108864;
            } else {
                i22 = 33554432;
            }
            i17 |= i22;
        }
        i23 = i14 & 512;
        if (i23 != 0) {
            i25 = i17 | C.ENCODING_PCM_32BIT;
        } else {
            if (c6994qI.C(aVar2)) {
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
            if (c6994qI.C(hVar)) {
                i29 = 4;
            } else {
                i29 = 2;
            }
            i28 = i13 | i29;
        } else {
            i28 = i13;
        }
        if ((i26 & 306783379) != 306783378) {
            aVar3 = i.a.f14365a;
            if (i36 != 0) {
                iVar3 = aVar3;
            } else {
                iVar3 = iVar2;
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
                aVar4 = null;
            } else {
                aVar4 = aVar2;
            }
            if (i27 == 0) {
            }
            i iVarG2 = O0.g(C2062f1.h(C2062f1.e(aVar3, 1.0f), M.f(c6994qI, R.dimen.preference_view_height), 0.0f, 2), M.f(c6994qI, R.dimen.settings_list_item_horizontal_padding), M.f(c6994qI, R.dimen.settings_list_item_vertical_padding));
            C2103z c2103zA2 = C2099x.a(C2057e.f18735e, c.a.f14350m, c6994qI, 6);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarG2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-103460593);
            if (str3 == null) {
                z13 = false;
                str6 = str3;
            } else {
                String str11 = str3;
                z13 = false;
                S5.b(str11, null, ((a) c6994qI.y(n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).w.d(c6994qI), c6994qI, 0, 0, 131066);
                str6 = str11;
                c6994qI = c6994qI;
                M.c(C2062f1.f(aVar3, M.f(c6994qI, R.dimen.smaller_margin_4)), c6994qI);
            }
            c6994qI.Y(z13);
            int i43 = i26 << 3;
            h hVar5 = hVar3;
            String str12 = str5;
            boolean z16 = z12;
            int i44 = i30;
            int i45 = i31;
            p308oi.a aVar9 = aVar4;
            m.a(C2062f1.e(iVar3, 1.0f), value, onValueChange, ((g) c6994qI.y(n.f17010e)).l.d(c6994qI), 0, str12, null, false, true, z16, i44, i45, aVar9, hVar5, null, c6994qI, (i43 & 896) | (i43 & 112) | 100663296 | (i26 & 458752) | ((i26 << 9) & 1879048192), ((i26 >> 21) & 1022) | ((i28 << 9) & 7168), 16592);
            c6994qI.Y(true);
            str7 = str12;
            z14 = z16;
            i32 = i44;
            i33 = i45;
            aVar6 = aVar9;
            hVar2 = hVar5;
            str8 = str6;
            aVar7 = aVar3;
            iVar4 = iVar3;
        } else {
            aVar3 = i.a.f14365a;
            if (i36 != 0) {
                iVar3 = aVar3;
            } else {
                iVar3 = iVar2;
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
                aVar4 = null;
            } else {
                aVar4 = aVar2;
            }
            if (i27 == 0) {
            }
            i iVarG3 = O0.g(C2062f1.h(C2062f1.e(aVar3, 1.0f), M.f(c6994qI, R.dimen.preference_view_height), 0.0f, 2), M.f(c6994qI, R.dimen.settings_list_item_horizontal_padding), M.f(c6994qI, R.dimen.settings_list_item_vertical_padding));
            C2103z c2103zA3 = C2099x.a(C2057e.f18735e, c.a.f14350m, c6994qI, 6);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = O0.h.c(iVarG3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA3, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-103460593);
            if (str3 == null) {
                z13 = false;
                str6 = str3;
            } else {
                String str13 = str3;
                z13 = false;
                S5.b(str13, null, ((a) c6994qI.y(n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).w.d(c6994qI), c6994qI, 0, 0, 131066);
                str6 = str13;
                c6994qI = c6994qI;
                M.c(C2062f1.f(aVar3, M.f(c6994qI, R.dimen.smaller_margin_4)), c6994qI);
            }
            c6994qI.Y(z13);
            int i46 = i26 << 3;
            h hVar6 = hVar3;
            String str14 = str5;
            boolean z17 = z12;
            int i47 = i30;
            int i48 = i31;
            p308oi.a aVar10 = aVar4;
            m.a(C2062f1.e(iVar3, 1.0f), value, onValueChange, ((g) c6994qI.y(n.f17010e)).l.d(c6994qI), 0, str14, null, false, true, z17, i47, i48, aVar10, hVar6, null, c6994qI, (i46 & 896) | (i46 & 112) | 100663296 | (i26 & 458752) | ((i26 << 9) & 1879048192), ((i26 >> 21) & 1022) | ((i28 << 9) & 7168), 16592);
            c6994qI.Y(true);
            str7 = str14;
            z14 = z17;
            i32 = i47;
            i33 = i48;
            aVar6 = aVar10;
            hVar2 = hVar6;
            str8 = str6;
            aVar7 = aVar3;
            iVar4 = iVar3;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: a9.r
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i12 | 1);
                    int iM2 = o.m(i13);
                    h hVar7 = hVar2;
                    int i49 = i14;
                    s.c(value, onValueChange, aVar7, iVar4, str8, str7, z14, i32, i33, aVar6, hVar7, (InterfaceC6988n) obj, iM, iM2, i49);
                    return Unit.f62964a;
                }
            };
        }
    }
}
