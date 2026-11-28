package Sb;

import U.C2403c;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class K3 {
    /* JADX WARN: Code duplicated, block: B:100:0x013f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0154  */
    /* JADX WARN: Code duplicated, block: B:104:0x0157  */
    /* JADX WARN: Code duplicated, block: B:107:0x016d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x016f  */
    /* JADX WARN: Code duplicated, block: B:113:0x018a  */
    /* JADX WARN: Code duplicated, block: B:114:0x018d  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:128:0x01db  */
    /* JADX WARN: Code duplicated, block: B:129:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:140:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:142:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:148:0x023e  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:89:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x011e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0123  */
    /* JADX WARN: Code duplicated, block: B:95:0x0126  */
    /* JADX WARN: Code duplicated, block: B:96:0x0128  */
    /* JADX WARN: Code duplicated, block: B:99:0x013d  */
    public static final void a(final O0.i iVar, final List entities, final p308oi.l lVar, String str, final boolean z10, boolean z11, final p308oi.q onLockupClicked, final p308oi.p onLockupLongClicked, boolean z12, final S.T0 t9, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        String str2;
        int i13;
        boolean z13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        final boolean z14;
        float f10;
        boolean z15;
        float f11;
        boolean z16;
        float f12;
        boolean z17;
        float f13;
        S.T0 t10;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        Object obj;
        final String str3;
        boolean z23;
        C6994q c6994q;
        final boolean z24;
        final boolean z25;
        final String str4;
        p506z0.S0 s0A0;
        int i19;
        int i20;
        int i21;
        int i22;
        kotlin.jvm.internal.l.g(entities, "entities");
        kotlin.jvm.internal.l.g(onLockupClicked, "onLockupClicked");
        kotlin.jvm.internal.l.g(onLockupLongClicked, "onLockupLongClicked");
        C6994q c6994qI = interfaceC6988n.i(1856410033);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(entities) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(lVar) ? 256 : 128;
        }
        int i23 = i11 & 8;
        if (i23 == 0) {
            if ((i10 & 3072) == 0) {
                str2 = str;
                i12 |= c6994qI.O(str2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i10 & 24576) == 0) {
                if (c6994qI.c(z10)) {
                    i22 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i22 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i22;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                i12 |= 196608;
                z13 = z11;
            } else {
                z13 = z11;
                if ((i10 & 196608) == 0) {
                    if (c6994qI.c(z13)) {
                        i14 = 131072;
                    } else {
                        i14 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i14;
                }
            }
            if ((i10 & 1572864) == 0) {
                if (c6994qI.C(onLockupClicked)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i12 |= i21;
            }
            if ((i10 & 12582912) == 0) {
                if (c6994qI.C(onLockupLongClicked)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i12 |= i20;
            }
            i15 = i11 & 256;
            i16 = i12;
            if (i15 != 0) {
                i16 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                if (c6994qI.c(z12)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i16 |= i17;
            }
            if ((i10 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
                if (c6994qI.O(t9)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i16 |= i19;
            }
            i18 = i16;
            if ((i18 & 306783379) == 306783378 || !c6994qI.j()) {
                if (i23 != 0) {
                    str2 = null;
                }
                if (i13 != 0) {
                    z13 = false;
                }
                if (i15 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                U.L lA = U.O.a(0, c6994qI, 3);
                c6994qI.P(1854726522);
                c6994qI.P(1854714299);
                if (lVar != null) {
                    f10 = 0;
                } else {
                    f10 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35823h;
                }
                c6994qI.Y(false);
                c6994qI.P(1854717339);
                if (lVar != null) {
                    z15 = false;
                    f11 = 0;
                } else {
                    z15 = false;
                    f11 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35823h;
                }
                c6994qI.Y(z15);
                c6994qI.P(1854720365);
                if (z10 && lVar == null) {
                    f12 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b;
                    z16 = false;
                } else {
                    z16 = false;
                    f12 = 0;
                }
                c6994qI.Y(z16);
                c6994qI.P(1854723864);
                if (z13) {
                    z17 = false;
                    f13 = 0;
                } else {
                    z17 = false;
                    f13 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b;
                }
                c6994qI.Y(z17);
                t10 = new S.T0(f12, f10, f13, f11);
                c6994qI.P(1854727508);
                if (t9 != null) {
                    t10 = O2.j.j(t10, t9, c6994qI);
                }
                S.T0 t11 = t10;
                c6994qI.Y(false);
                c6994qI.Y(false);
                c6994qI.P(1854736410);
                if ((i18 & 896) == 256) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean zC = z18 | c6994qI.C(entities);
                if ((i18 & 7168) == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z26 = zC | z19;
                if ((3670016 & i18) == 1048576) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean z27 = z26 | z20;
                if ((29360128 & i18) == 8388608) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                z22 = z27 | z21 | ((234881024 & i18) == 67108864);
                Object objA = c6994qI.A();
                if (!z22 || objA == InterfaceC6988n.a.f86081a) {
                    str3 = str2;
                    z23 = false;
                    obj = new p308oi.l() { // from class: Sb.H3
                        @Override // p308oi.l
                        public final Object invoke(Object obj2) {
                            U.E LazyColumn = (U.E) obj2;
                            kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                            p308oi.l lVar2 = lVar;
                            if (lVar2 != null) {
                                lVar2.invoke(LazyColumn);
                            }
                            List list = entities;
                            U.E.d(LazyColumn, list.size(), null, new H0.h(1608522067, new J3(list, str3, onLockupClicked, onLockupLongClicked, z14), true), 6);
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(obj);
                } else {
                    String str5 = str2;
                    z23 = false;
                    obj = objA;
                    str3 = str5;
                }
                c6994qI.Y(z23);
                c6994q = c6994qI;
                C2403c.a(iVar, lA, t11, null, null, null, false, null, (p308oi.l) obj, c6994q, i18 & 14, 504);
                boolean z28 = z13;
                z24 = z14;
                z25 = z28;
                str4 = str3;
            } else {
                c6994qI.I();
                c6994q = c6994qI;
                z25 = z13;
                str4 = str2;
                z24 = z12;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.I3
                    @Override // p308oi.p
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        S.T0 t12 = t9;
                        K3.a(iVar, entities, lVar, str4, z10, z25, onLockupClicked, onLockupLongClicked, z24, t12, (InterfaceC6988n) obj2, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 3072;
        str2 = str;
        if ((i10 & 24576) == 0) {
            if (c6994qI.c(z10)) {
                i22 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i22 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i22;
        }
        i13 = i11 & 32;
        if (i13 != 0) {
            i12 |= 196608;
            z13 = z11;
        } else {
            z13 = z11;
            if ((i10 & 196608) == 0) {
                if (c6994qI.c(z13)) {
                    i14 = 131072;
                } else {
                    i14 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i14;
            }
        }
        if ((i10 & 1572864) == 0) {
            if (c6994qI.C(onLockupClicked)) {
                i21 = 1048576;
            } else {
                i21 = 524288;
            }
            i12 |= i21;
        }
        if ((i10 & 12582912) == 0) {
            if (c6994qI.C(onLockupLongClicked)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i12 |= i20;
        }
        i15 = i11 & 256;
        i16 = i12;
        if (i15 != 0) {
            i16 |= 100663296;
        } else if ((i10 & 100663296) == 0) {
            if (c6994qI.c(z12)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i16 |= i17;
        }
        if ((i10 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
            if (c6994qI.O(t9)) {
                i19 = 536870912;
            } else {
                i19 = 268435456;
            }
            i16 |= i19;
        }
        i18 = i16;
        if ((i18 & 306783379) == 306783378) {
            if (i23 != 0) {
                str2 = null;
            }
            if (i13 != 0) {
                z13 = false;
            }
            if (i15 != 0) {
                z14 = false;
            } else {
                z14 = z12;
            }
            U.L lA2 = U.O.a(0, c6994qI, 3);
            c6994qI.P(1854726522);
            c6994qI.P(1854714299);
            if (lVar != null) {
                f10 = 0;
            } else {
                f10 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35823h;
            }
            c6994qI.Y(false);
            c6994qI.P(1854717339);
            if (lVar != null) {
                z15 = false;
                f11 = 0;
            } else {
                z15 = false;
                f11 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35823h;
            }
            c6994qI.Y(z15);
            c6994qI.P(1854720365);
            if (z10) {
                z16 = false;
                f12 = 0;
            } else {
                z16 = false;
                f12 = 0;
            }
            c6994qI.Y(z16);
            c6994qI.P(1854723864);
            if (z13) {
                z17 = false;
                f13 = 0;
            } else {
                z17 = false;
                f13 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b;
            }
            c6994qI.Y(z17);
            t10 = new S.T0(f12, f10, f13, f11);
            c6994qI.P(1854727508);
            if (t9 != null) {
                t10 = O2.j.j(t10, t9, c6994qI);
            }
            S.T0 t12 = t10;
            c6994qI.Y(false);
            c6994qI.Y(false);
            c6994qI.P(1854736410);
            if ((i18 & 896) == 256) {
                z18 = true;
            } else {
                z18 = false;
            }
            boolean zC2 = z18 | c6994qI.C(entities);
            if ((i18 & 7168) == 2048) {
                z19 = true;
            } else {
                z19 = false;
            }
            boolean z29 = zC2 | z19;
            if ((3670016 & i18) == 1048576) {
                z20 = true;
            } else {
                z20 = false;
            }
            boolean z210 = z29 | z20;
            if ((29360128 & i18) == 8388608) {
                z21 = true;
            } else {
                z21 = false;
            }
            z22 = z210 | z21 | ((234881024 & i18) == 67108864);
            Object objA2 = c6994qI.A();
            if (z22) {
                str3 = str2;
                z23 = false;
                obj = new p308oi.l() { // from class: Sb.H3
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        U.E LazyColumn = (U.E) obj2;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        p308oi.l lVar2 = lVar;
                        if (lVar2 != null) {
                            lVar2.invoke(LazyColumn);
                        }
                        List list = entities;
                        U.E.d(LazyColumn, list.size(), null, new H0.h(1608522067, new J3(list, str3, onLockupClicked, onLockupLongClicked, z14), true), 6);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(obj);
            } else {
                str3 = str2;
                z23 = false;
                obj = new p308oi.l() { // from class: Sb.H3
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        U.E LazyColumn = (U.E) obj2;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        p308oi.l lVar2 = lVar;
                        if (lVar2 != null) {
                            lVar2.invoke(LazyColumn);
                        }
                        List list = entities;
                        U.E.d(LazyColumn, list.size(), null, new H0.h(1608522067, new J3(list, str3, onLockupClicked, onLockupLongClicked, z14), true), 6);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(obj);
            }
            c6994qI.Y(z23);
            c6994q = c6994qI;
            C2403c.a(iVar, lA2, t12, null, null, null, false, null, (p308oi.l) obj, c6994q, i18 & 14, 504);
            boolean z211 = z13;
            z24 = z14;
            z25 = z211;
            str4 = str3;
        } else {
            if (i23 != 0) {
                str2 = null;
            }
            if (i13 != 0) {
                z13 = false;
            }
            if (i15 != 0) {
                z14 = false;
            } else {
                z14 = z12;
            }
            U.L lA3 = U.O.a(0, c6994qI, 3);
            c6994qI.P(1854726522);
            c6994qI.P(1854714299);
            if (lVar != null) {
                f10 = 0;
            } else {
                f10 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35823h;
            }
            c6994qI.Y(false);
            c6994qI.P(1854717339);
            if (lVar != null) {
                z15 = false;
                f11 = 0;
            } else {
                z15 = false;
                f11 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35823h;
            }
            c6994qI.Y(z15);
            c6994qI.P(1854720365);
            if (z10) {
                z16 = false;
                f12 = 0;
            } else {
                z16 = false;
                f12 = 0;
            }
            c6994qI.Y(z16);
            c6994qI.P(1854723864);
            if (z13) {
                z17 = false;
                f13 = 0;
            } else {
                z17 = false;
                f13 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b;
            }
            c6994qI.Y(z17);
            t10 = new S.T0(f12, f10, f13, f11);
            c6994qI.P(1854727508);
            if (t9 != null) {
                t10 = O2.j.j(t10, t9, c6994qI);
            }
            S.T0 t13 = t10;
            c6994qI.Y(false);
            c6994qI.Y(false);
            c6994qI.P(1854736410);
            if ((i18 & 896) == 256) {
                z18 = true;
            } else {
                z18 = false;
            }
            boolean zC3 = z18 | c6994qI.C(entities);
            if ((i18 & 7168) == 2048) {
                z19 = true;
            } else {
                z19 = false;
            }
            boolean z212 = zC3 | z19;
            if ((3670016 & i18) == 1048576) {
                z20 = true;
            } else {
                z20 = false;
            }
            boolean z213 = z212 | z20;
            if ((29360128 & i18) == 8388608) {
                z21 = true;
            } else {
                z21 = false;
            }
            z22 = z213 | z21 | ((234881024 & i18) == 67108864);
            Object objA3 = c6994qI.A();
            if (z22) {
                str3 = str2;
                z23 = false;
                obj = new p308oi.l() { // from class: Sb.H3
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        U.E LazyColumn = (U.E) obj2;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        p308oi.l lVar2 = lVar;
                        if (lVar2 != null) {
                            lVar2.invoke(LazyColumn);
                        }
                        List list = entities;
                        U.E.d(LazyColumn, list.size(), null, new H0.h(1608522067, new J3(list, str3, onLockupClicked, onLockupLongClicked, z14), true), 6);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(obj);
            } else {
                str3 = str2;
                z23 = false;
                obj = new p308oi.l() { // from class: Sb.H3
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        U.E LazyColumn = (U.E) obj2;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        p308oi.l lVar2 = lVar;
                        if (lVar2 != null) {
                            lVar2.invoke(LazyColumn);
                        }
                        List list = entities;
                        U.E.d(LazyColumn, list.size(), null, new H0.h(1608522067, new J3(list, str3, onLockupClicked, onLockupLongClicked, z14), true), 6);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(obj);
            }
            c6994qI.Y(z23);
            c6994q = c6994qI;
            C2403c.a(iVar, lA3, t13, null, null, null, false, null, (p308oi.l) obj, c6994q, i18 & 14, 504);
            boolean z214 = z13;
            z24 = z14;
            z25 = z214;
            str4 = str3;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.I3
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    S.T0 t14 = t9;
                    K3.a(iVar, entities, lVar, str4, z10, z25, onLockupClicked, onLockupLongClicked, z24, t14, (InterfaceC6988n) obj2, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
