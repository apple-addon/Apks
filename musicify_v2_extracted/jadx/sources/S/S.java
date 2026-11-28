package S;

import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p020ai.InterfaceC2824d;
import p252m1.C5452j0;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f18666a = 0;

    static {
        new F.c(O0.c.a.f14348j);
        new F.b(O0.c.a.f14350m);
    }

    @InterfaceC2824d
    public static final void a(final O0.i iVar, final C2057e.InterfaceC0196e interfaceC0196e, final C2057e.m mVar, final O0.c.InterfaceC0144c interfaceC0144c, final int i10, final C2049b0 c2049b0, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-1956591841);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.O(interfaceC0196e) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(mVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.O(interfaceC0144c) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.e(Log.LOG_LEVEL_OFF) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i12 |= c6994qI.e(i10) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c6994qI.O(c2049b0) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i12 |= c6994qI.C(hVar) ? 8388608 : 4194304;
        }
        int i13 = i12;
        if (c6994qI.s(i13 & 1, (i13 & 4793491) != 4793490)) {
            int i14 = i13 & 3670016;
            boolean z10 = i14 == 1048576;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10 || objA == c0912a) {
                c2049b0.getClass();
                objA = new W(c2049b0.f18668a);
                c6994qI.t(objA);
            }
            W w = (W) objA;
            int i15 = i13 >> 3;
            boolean zO = ((((i15 & 14) ^ 6) > 4 && c6994qI.O(interfaceC0196e)) || (i15 & 6) == 4) | ((((i15 & 112) ^ 48) > 32 && c6994qI.O(mVar)) || (i15 & 48) == 32) | ((((i15 & 896) ^ BR.showDescription) > 256 && c6994qI.O(interfaceC0144c)) || (i15 & BR.showDescription) == 256) | ((((i15 & 7168) ^ 3072) > 2048 && c6994qI.e(Log.LOG_LEVEL_OFF)) || (i15 & 3072) == 2048) | ((((57344 & i15) ^ 24576) > 16384 && c6994qI.e(i10)) || (i15 & 24576) == 16384) | c6994qI.O(w);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                C2046a0 c2046a0 = new C2046a0(interfaceC0196e, mVar, interfaceC0196e.a(), new F.c(interfaceC0144c), mVar.a(), i10, w);
                c6994qI.t(c2046a0);
                objA2 = c2046a0;
            }
            C2046a0 c2046a1 = (C2046a0) objA2;
            boolean z11 = (i14 == 1048576) | ((i13 & 29360128) == 8388608) | ((i13 & 458752) == 131072);
            Object objA3 = c6994qI.A();
            Object obj = objA3;
            if (z11 || objA3 == c0912a) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new H0.h(-1192950673, new O(hVar, 0), true));
                c2049b0.getClass();
                int i16 = T.b.f18669a[c2049b0.f18668a.ordinal()];
                c6994qI.t(arrayList);
                obj = arrayList;
            }
            H0.h hVar2 = new H0.h(1271844412, new p252m1.J((List) obj), true);
            boolean zO2 = c6994qI.O(c2046a1);
            Object objA4 = c6994qI.A();
            if (zO2 || objA4 == c0912a) {
                objA4 = new C5452j0(c2046a1);
                c6994qI.t(objA4);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA4;
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            I.B0.g(0, hVar2, c6994qI, true);
        } else {
            c6994qI.I();
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: S.P
                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    H0.h hVar3 = hVar;
                    S.a(iVar, interfaceC0196e, mVar, interfaceC0144c, i10, c2049b0, hVar3, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x011d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0130  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void b(O0.i iVar, C2057e.InterfaceC0196e interfaceC0196e, C2057e.m mVar, O0.e.b bVar, int i10, int i11, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i12, final int i13) {
        O0.i iVar2;
        int i14;
        C2057e.InterfaceC0196e interfaceC0196e2;
        int i15;
        C2057e.m mVar2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z10;
        C6994q c6994q;
        final O0.e.b bVar2;
        final O0.i iVar3;
        final int i23;
        final C2057e.InterfaceC0196e interfaceC0196e3;
        final C2057e.m mVar3;
        final int i24;
        p506z0.S0 s0A0;
        int i25;
        O0.i iVar4;
        C2057e.InterfaceC0196e interfaceC0196e4;
        int i26;
        O0.e.b bVar3;
        int i27;
        int i28;
        C6994q c6994qI = interfaceC6988n.i(-1303174015);
        int i29 = i13 & 1;
        if (i29 != 0) {
            i14 = i12 | 6;
            iVar2 = iVar;
        } else if ((i12 & 6) == 0) {
            iVar2 = iVar;
            i14 = (c6994qI.O(iVar2) ? 4 : 2) | i12;
        } else {
            iVar2 = iVar;
            i14 = i12;
        }
        int i30 = i13 & 2;
        if (i30 == 0) {
            if ((i12 & 48) == 0) {
                interfaceC0196e2 = interfaceC0196e;
                i14 |= c6994qI.O(interfaceC0196e2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 != 0) {
                if ((i12 & BR.showDescription) == 0) {
                    mVar2 = mVar;
                    if (c6994qI.O(mVar2)) {
                        i16 = 256;
                    } else {
                        i16 = 128;
                    }
                    i14 |= i16;
                }
                i17 = i13 & 8;
                if (i17 != 0) {
                    if ((i12 & 3072) == 0) {
                        if (c6994qI.O(bVar)) {
                            i18 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                        } else {
                            i18 = 1024;
                        }
                        i14 |= i18;
                    }
                    i19 = i14 | 24576;
                    i20 = i13 & 32;
                    if (i20 != 0) {
                        if ((196608 & i12) == 0) {
                            i21 = i11;
                            if (c6994qI.e(i21)) {
                                i22 = 131072;
                            } else {
                                i22 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i19 |= i22;
                        }
                        if ((i12 & 1572864) == 0) {
                            if (c6994qI.C(hVar)) {
                                i28 = 1048576;
                            } else {
                                i28 = 524288;
                            }
                            i19 |= i28;
                        }
                        if ((599187 & i19) != 599186) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (c6994qI.s(i19 & 1, z10)) {
                            if (i29 != 0) {
                                iVar4 = O0.i.a.f14365a;
                                i25 = i17;
                            } else {
                                i25 = i17;
                                iVar4 = iVar2;
                            }
                            if (i30 != 0) {
                                interfaceC0196e4 = C2057e.f18731a;
                            } else {
                                interfaceC0196e4 = interfaceC0196e2;
                            }
                            if (i15 != 0) {
                                mVar2 = C2057e.f18733c;
                            }
                            if (i25 != 0) {
                                bVar3 = O0.c.a.f14348j;
                                i26 = i20;
                            } else {
                                i26 = i20;
                                bVar3 = bVar;
                            }
                            if (i26 != 0) {
                                i27 = Integer.MAX_VALUE;
                            } else {
                                i27 = i21;
                            }
                            int i31 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                            c6994q = c6994qI;
                            C2057e.m mVar4 = mVar2;
                            a(iVar4, interfaceC0196e4, mVar4, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i31);
                            i24 = Integer.MAX_VALUE;
                            iVar3 = iVar4;
                            interfaceC0196e3 = interfaceC0196e4;
                            mVar3 = mVar4;
                            bVar2 = bVar3;
                            i23 = i27;
                        } else {
                            c6994q = c6994qI;
                            c6994q.I();
                            bVar2 = bVar;
                            iVar3 = iVar2;
                            i23 = i21;
                            interfaceC0196e3 = interfaceC0196e2;
                            mVar3 = mVar2;
                            i24 = i10;
                        }
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: S.N
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                                    H0.h hVar2 = hVar;
                                    S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i19 = 221184 | i14;
                    i21 = i11;
                    if ((i12 & 1572864) == 0) {
                        if (c6994qI.C(hVar)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i19 |= i28;
                    }
                    if ((599187 & i19) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i19 & 1, z10)) {
                        if (i29 != 0) {
                            iVar4 = O0.i.a.f14365a;
                            i25 = i17;
                        } else {
                            i25 = i17;
                            iVar4 = iVar2;
                        }
                        if (i30 != 0) {
                            interfaceC0196e4 = C2057e.f18731a;
                        } else {
                            interfaceC0196e4 = interfaceC0196e2;
                        }
                        if (i15 != 0) {
                            mVar2 = C2057e.f18733c;
                        }
                        if (i25 != 0) {
                            bVar3 = O0.c.a.f14348j;
                            i26 = i20;
                        } else {
                            i26 = i20;
                            bVar3 = bVar;
                        }
                        if (i26 != 0) {
                            i27 = Integer.MAX_VALUE;
                        } else {
                            i27 = i21;
                        }
                        int i32 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                        c6994q = c6994qI;
                        C2057e.m mVar5 = mVar2;
                        a(iVar4, interfaceC0196e4, mVar5, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i32);
                        i24 = Integer.MAX_VALUE;
                        iVar3 = iVar4;
                        interfaceC0196e3 = interfaceC0196e4;
                        mVar3 = mVar5;
                        bVar2 = bVar3;
                        i23 = i27;
                    } else {
                        c6994q = c6994qI;
                        c6994q.I();
                        bVar2 = bVar;
                        iVar3 = iVar2;
                        i23 = i21;
                        interfaceC0196e3 = interfaceC0196e2;
                        mVar3 = mVar2;
                        i24 = i10;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: S.N
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                                H0.h hVar2 = hVar;
                                S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i14 |= 3072;
                i19 = i14 | 24576;
                i20 = i13 & 32;
                if (i20 != 0) {
                    if ((196608 & i12) == 0) {
                        i21 = i11;
                        if (c6994qI.e(i21)) {
                            i22 = 131072;
                        } else {
                            i22 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i19 |= i22;
                    }
                    if ((i12 & 1572864) == 0) {
                        if (c6994qI.C(hVar)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i19 |= i28;
                    }
                    if ((599187 & i19) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i19 & 1, z10)) {
                        if (i29 != 0) {
                            iVar4 = O0.i.a.f14365a;
                            i25 = i17;
                        } else {
                            i25 = i17;
                            iVar4 = iVar2;
                        }
                        if (i30 != 0) {
                            interfaceC0196e4 = C2057e.f18731a;
                        } else {
                            interfaceC0196e4 = interfaceC0196e2;
                        }
                        if (i15 != 0) {
                            mVar2 = C2057e.f18733c;
                        }
                        if (i25 != 0) {
                            bVar3 = O0.c.a.f14348j;
                            i26 = i20;
                        } else {
                            i26 = i20;
                            bVar3 = bVar;
                        }
                        if (i26 != 0) {
                            i27 = Integer.MAX_VALUE;
                        } else {
                            i27 = i21;
                        }
                        int i33 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                        c6994q = c6994qI;
                        C2057e.m mVar6 = mVar2;
                        a(iVar4, interfaceC0196e4, mVar6, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i33);
                        i24 = Integer.MAX_VALUE;
                        iVar3 = iVar4;
                        interfaceC0196e3 = interfaceC0196e4;
                        mVar3 = mVar6;
                        bVar2 = bVar3;
                        i23 = i27;
                    } else {
                        c6994q = c6994qI;
                        c6994q.I();
                        bVar2 = bVar;
                        iVar3 = iVar2;
                        i23 = i21;
                        interfaceC0196e3 = interfaceC0196e2;
                        mVar3 = mVar2;
                        i24 = i10;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: S.N
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                                H0.h hVar2 = hVar;
                                S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i19 = 221184 | i14;
                i21 = i11;
                if ((i12 & 1572864) == 0) {
                    if (c6994qI.C(hVar)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i19 |= i28;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    if (i29 != 0) {
                        iVar4 = O0.i.a.f14365a;
                        i25 = i17;
                    } else {
                        i25 = i17;
                        iVar4 = iVar2;
                    }
                    if (i30 != 0) {
                        interfaceC0196e4 = C2057e.f18731a;
                    } else {
                        interfaceC0196e4 = interfaceC0196e2;
                    }
                    if (i15 != 0) {
                        mVar2 = C2057e.f18733c;
                    }
                    if (i25 != 0) {
                        bVar3 = O0.c.a.f14348j;
                        i26 = i20;
                    } else {
                        i26 = i20;
                        bVar3 = bVar;
                    }
                    if (i26 != 0) {
                        i27 = Integer.MAX_VALUE;
                    } else {
                        i27 = i21;
                    }
                    int i34 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                    c6994q = c6994qI;
                    C2057e.m mVar7 = mVar2;
                    a(iVar4, interfaceC0196e4, mVar7, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i34);
                    i24 = Integer.MAX_VALUE;
                    iVar3 = iVar4;
                    interfaceC0196e3 = interfaceC0196e4;
                    mVar3 = mVar7;
                    bVar2 = bVar3;
                    i23 = i27;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    bVar2 = bVar;
                    iVar3 = iVar2;
                    i23 = i21;
                    interfaceC0196e3 = interfaceC0196e2;
                    mVar3 = mVar2;
                    i24 = i10;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: S.N
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                            H0.h hVar2 = hVar;
                            S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i14 |= BR.showDescription;
            mVar2 = mVar;
            i17 = i13 & 8;
            if (i17 != 0) {
                if ((i12 & 3072) == 0) {
                    if (c6994qI.O(bVar)) {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i18 = 1024;
                    }
                    i14 |= i18;
                }
                i19 = i14 | 24576;
                i20 = i13 & 32;
                if (i20 != 0) {
                    if ((196608 & i12) == 0) {
                        i21 = i11;
                        if (c6994qI.e(i21)) {
                            i22 = 131072;
                        } else {
                            i22 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i19 |= i22;
                    }
                    if ((i12 & 1572864) == 0) {
                        if (c6994qI.C(hVar)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i19 |= i28;
                    }
                    if ((599187 & i19) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i19 & 1, z10)) {
                        if (i29 != 0) {
                            iVar4 = O0.i.a.f14365a;
                            i25 = i17;
                        } else {
                            i25 = i17;
                            iVar4 = iVar2;
                        }
                        if (i30 != 0) {
                            interfaceC0196e4 = C2057e.f18731a;
                        } else {
                            interfaceC0196e4 = interfaceC0196e2;
                        }
                        if (i15 != 0) {
                            mVar2 = C2057e.f18733c;
                        }
                        if (i25 != 0) {
                            bVar3 = O0.c.a.f14348j;
                            i26 = i20;
                        } else {
                            i26 = i20;
                            bVar3 = bVar;
                        }
                        if (i26 != 0) {
                            i27 = Integer.MAX_VALUE;
                        } else {
                            i27 = i21;
                        }
                        int i35 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                        c6994q = c6994qI;
                        C2057e.m mVar8 = mVar2;
                        a(iVar4, interfaceC0196e4, mVar8, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i35);
                        i24 = Integer.MAX_VALUE;
                        iVar3 = iVar4;
                        interfaceC0196e3 = interfaceC0196e4;
                        mVar3 = mVar8;
                        bVar2 = bVar3;
                        i23 = i27;
                    } else {
                        c6994q = c6994qI;
                        c6994q.I();
                        bVar2 = bVar;
                        iVar3 = iVar2;
                        i23 = i21;
                        interfaceC0196e3 = interfaceC0196e2;
                        mVar3 = mVar2;
                        i24 = i10;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: S.N
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                                H0.h hVar2 = hVar;
                                S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i19 = 221184 | i14;
                i21 = i11;
                if ((i12 & 1572864) == 0) {
                    if (c6994qI.C(hVar)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i19 |= i28;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    if (i29 != 0) {
                        iVar4 = O0.i.a.f14365a;
                        i25 = i17;
                    } else {
                        i25 = i17;
                        iVar4 = iVar2;
                    }
                    if (i30 != 0) {
                        interfaceC0196e4 = C2057e.f18731a;
                    } else {
                        interfaceC0196e4 = interfaceC0196e2;
                    }
                    if (i15 != 0) {
                        mVar2 = C2057e.f18733c;
                    }
                    if (i25 != 0) {
                        bVar3 = O0.c.a.f14348j;
                        i26 = i20;
                    } else {
                        i26 = i20;
                        bVar3 = bVar;
                    }
                    if (i26 != 0) {
                        i27 = Integer.MAX_VALUE;
                    } else {
                        i27 = i21;
                    }
                    int i36 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                    c6994q = c6994qI;
                    C2057e.m mVar9 = mVar2;
                    a(iVar4, interfaceC0196e4, mVar9, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i36);
                    i24 = Integer.MAX_VALUE;
                    iVar3 = iVar4;
                    interfaceC0196e3 = interfaceC0196e4;
                    mVar3 = mVar9;
                    bVar2 = bVar3;
                    i23 = i27;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    bVar2 = bVar;
                    iVar3 = iVar2;
                    i23 = i21;
                    interfaceC0196e3 = interfaceC0196e2;
                    mVar3 = mVar2;
                    i24 = i10;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: S.N
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                            H0.h hVar2 = hVar;
                            S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i14 |= 3072;
            i19 = i14 | 24576;
            i20 = i13 & 32;
            if (i20 != 0) {
                if ((196608 & i12) == 0) {
                    i21 = i11;
                    if (c6994qI.e(i21)) {
                        i22 = 131072;
                    } else {
                        i22 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i19 |= i22;
                }
                if ((i12 & 1572864) == 0) {
                    if (c6994qI.C(hVar)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i19 |= i28;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    if (i29 != 0) {
                        iVar4 = O0.i.a.f14365a;
                        i25 = i17;
                    } else {
                        i25 = i17;
                        iVar4 = iVar2;
                    }
                    if (i30 != 0) {
                        interfaceC0196e4 = C2057e.f18731a;
                    } else {
                        interfaceC0196e4 = interfaceC0196e2;
                    }
                    if (i15 != 0) {
                        mVar2 = C2057e.f18733c;
                    }
                    if (i25 != 0) {
                        bVar3 = O0.c.a.f14348j;
                        i26 = i20;
                    } else {
                        i26 = i20;
                        bVar3 = bVar;
                    }
                    if (i26 != 0) {
                        i27 = Integer.MAX_VALUE;
                    } else {
                        i27 = i21;
                    }
                    int i37 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                    c6994q = c6994qI;
                    C2057e.m mVar10 = mVar2;
                    a(iVar4, interfaceC0196e4, mVar10, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i37);
                    i24 = Integer.MAX_VALUE;
                    iVar3 = iVar4;
                    interfaceC0196e3 = interfaceC0196e4;
                    mVar3 = mVar10;
                    bVar2 = bVar3;
                    i23 = i27;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    bVar2 = bVar;
                    iVar3 = iVar2;
                    i23 = i21;
                    interfaceC0196e3 = interfaceC0196e2;
                    mVar3 = mVar2;
                    i24 = i10;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: S.N
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                            H0.h hVar2 = hVar;
                            S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i19 = 221184 | i14;
            i21 = i11;
            if ((i12 & 1572864) == 0) {
                if (c6994qI.C(hVar)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i19 |= i28;
            }
            if ((599187 & i19) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i19 & 1, z10)) {
                if (i29 != 0) {
                    iVar4 = O0.i.a.f14365a;
                    i25 = i17;
                } else {
                    i25 = i17;
                    iVar4 = iVar2;
                }
                if (i30 != 0) {
                    interfaceC0196e4 = C2057e.f18731a;
                } else {
                    interfaceC0196e4 = interfaceC0196e2;
                }
                if (i15 != 0) {
                    mVar2 = C2057e.f18733c;
                }
                if (i25 != 0) {
                    bVar3 = O0.c.a.f14348j;
                    i26 = i20;
                } else {
                    i26 = i20;
                    bVar3 = bVar;
                }
                if (i26 != 0) {
                    i27 = Integer.MAX_VALUE;
                } else {
                    i27 = i21;
                }
                int i38 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                c6994q = c6994qI;
                C2057e.m mVar11 = mVar2;
                a(iVar4, interfaceC0196e4, mVar11, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i38);
                i24 = Integer.MAX_VALUE;
                iVar3 = iVar4;
                interfaceC0196e3 = interfaceC0196e4;
                mVar3 = mVar11;
                bVar2 = bVar3;
                i23 = i27;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                bVar2 = bVar;
                iVar3 = iVar2;
                i23 = i21;
                interfaceC0196e3 = interfaceC0196e2;
                mVar3 = mVar2;
                i24 = i10;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: S.N
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                        H0.h hVar2 = hVar;
                        S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= 48;
        interfaceC0196e2 = interfaceC0196e;
        i15 = i13 & 4;
        if (i15 != 0) {
            if ((i12 & BR.showDescription) == 0) {
                mVar2 = mVar;
                if (c6994qI.O(mVar2)) {
                    i16 = 256;
                } else {
                    i16 = 128;
                }
                i14 |= i16;
            }
            i17 = i13 & 8;
            if (i17 != 0) {
                if ((i12 & 3072) == 0) {
                    if (c6994qI.O(bVar)) {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i18 = 1024;
                    }
                    i14 |= i18;
                }
                i19 = i14 | 24576;
                i20 = i13 & 32;
                if (i20 != 0) {
                    if ((196608 & i12) == 0) {
                        i21 = i11;
                        if (c6994qI.e(i21)) {
                            i22 = 131072;
                        } else {
                            i22 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i19 |= i22;
                    }
                    if ((i12 & 1572864) == 0) {
                        if (c6994qI.C(hVar)) {
                            i28 = 1048576;
                        } else {
                            i28 = 524288;
                        }
                        i19 |= i28;
                    }
                    if ((599187 & i19) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c6994qI.s(i19 & 1, z10)) {
                        if (i29 != 0) {
                            iVar4 = O0.i.a.f14365a;
                            i25 = i17;
                        } else {
                            i25 = i17;
                            iVar4 = iVar2;
                        }
                        if (i30 != 0) {
                            interfaceC0196e4 = C2057e.f18731a;
                        } else {
                            interfaceC0196e4 = interfaceC0196e2;
                        }
                        if (i15 != 0) {
                            mVar2 = C2057e.f18733c;
                        }
                        if (i25 != 0) {
                            bVar3 = O0.c.a.f14348j;
                            i26 = i20;
                        } else {
                            i26 = i20;
                            bVar3 = bVar;
                        }
                        if (i26 != 0) {
                            i27 = Integer.MAX_VALUE;
                        } else {
                            i27 = i21;
                        }
                        int i39 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                        c6994q = c6994qI;
                        C2057e.m mVar12 = mVar2;
                        a(iVar4, interfaceC0196e4, mVar12, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i39);
                        i24 = Integer.MAX_VALUE;
                        iVar3 = iVar4;
                        interfaceC0196e3 = interfaceC0196e4;
                        mVar3 = mVar12;
                        bVar2 = bVar3;
                        i23 = i27;
                    } else {
                        c6994q = c6994qI;
                        c6994q.I();
                        bVar2 = bVar;
                        iVar3 = iVar2;
                        i23 = i21;
                        interfaceC0196e3 = interfaceC0196e2;
                        mVar3 = mVar2;
                        i24 = i10;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: S.N
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                                H0.h hVar2 = hVar;
                                S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i19 = 221184 | i14;
                i21 = i11;
                if ((i12 & 1572864) == 0) {
                    if (c6994qI.C(hVar)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i19 |= i28;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    if (i29 != 0) {
                        iVar4 = O0.i.a.f14365a;
                        i25 = i17;
                    } else {
                        i25 = i17;
                        iVar4 = iVar2;
                    }
                    if (i30 != 0) {
                        interfaceC0196e4 = C2057e.f18731a;
                    } else {
                        interfaceC0196e4 = interfaceC0196e2;
                    }
                    if (i15 != 0) {
                        mVar2 = C2057e.f18733c;
                    }
                    if (i25 != 0) {
                        bVar3 = O0.c.a.f14348j;
                        i26 = i20;
                    } else {
                        i26 = i20;
                        bVar3 = bVar;
                    }
                    if (i26 != 0) {
                        i27 = Integer.MAX_VALUE;
                    } else {
                        i27 = i21;
                    }
                    int i310 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                    c6994q = c6994qI;
                    C2057e.m mVar13 = mVar2;
                    a(iVar4, interfaceC0196e4, mVar13, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i310);
                    i24 = Integer.MAX_VALUE;
                    iVar3 = iVar4;
                    interfaceC0196e3 = interfaceC0196e4;
                    mVar3 = mVar13;
                    bVar2 = bVar3;
                    i23 = i27;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    bVar2 = bVar;
                    iVar3 = iVar2;
                    i23 = i21;
                    interfaceC0196e3 = interfaceC0196e2;
                    mVar3 = mVar2;
                    i24 = i10;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: S.N
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                            H0.h hVar2 = hVar;
                            S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i14 |= 3072;
            i19 = i14 | 24576;
            i20 = i13 & 32;
            if (i20 != 0) {
                if ((196608 & i12) == 0) {
                    i21 = i11;
                    if (c6994qI.e(i21)) {
                        i22 = 131072;
                    } else {
                        i22 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i19 |= i22;
                }
                if ((i12 & 1572864) == 0) {
                    if (c6994qI.C(hVar)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i19 |= i28;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    if (i29 != 0) {
                        iVar4 = O0.i.a.f14365a;
                        i25 = i17;
                    } else {
                        i25 = i17;
                        iVar4 = iVar2;
                    }
                    if (i30 != 0) {
                        interfaceC0196e4 = C2057e.f18731a;
                    } else {
                        interfaceC0196e4 = interfaceC0196e2;
                    }
                    if (i15 != 0) {
                        mVar2 = C2057e.f18733c;
                    }
                    if (i25 != 0) {
                        bVar3 = O0.c.a.f14348j;
                        i26 = i20;
                    } else {
                        i26 = i20;
                        bVar3 = bVar;
                    }
                    if (i26 != 0) {
                        i27 = Integer.MAX_VALUE;
                    } else {
                        i27 = i21;
                    }
                    int i311 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                    c6994q = c6994qI;
                    C2057e.m mVar14 = mVar2;
                    a(iVar4, interfaceC0196e4, mVar14, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i311);
                    i24 = Integer.MAX_VALUE;
                    iVar3 = iVar4;
                    interfaceC0196e3 = interfaceC0196e4;
                    mVar3 = mVar14;
                    bVar2 = bVar3;
                    i23 = i27;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    bVar2 = bVar;
                    iVar3 = iVar2;
                    i23 = i21;
                    interfaceC0196e3 = interfaceC0196e2;
                    mVar3 = mVar2;
                    i24 = i10;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: S.N
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                            H0.h hVar2 = hVar;
                            S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i19 = 221184 | i14;
            i21 = i11;
            if ((i12 & 1572864) == 0) {
                if (c6994qI.C(hVar)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i19 |= i28;
            }
            if ((599187 & i19) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i19 & 1, z10)) {
                if (i29 != 0) {
                    iVar4 = O0.i.a.f14365a;
                    i25 = i17;
                } else {
                    i25 = i17;
                    iVar4 = iVar2;
                }
                if (i30 != 0) {
                    interfaceC0196e4 = C2057e.f18731a;
                } else {
                    interfaceC0196e4 = interfaceC0196e2;
                }
                if (i15 != 0) {
                    mVar2 = C2057e.f18733c;
                }
                if (i25 != 0) {
                    bVar3 = O0.c.a.f14348j;
                    i26 = i20;
                } else {
                    i26 = i20;
                    bVar3 = bVar;
                }
                if (i26 != 0) {
                    i27 = Integer.MAX_VALUE;
                } else {
                    i27 = i21;
                }
                int i312 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                c6994q = c6994qI;
                C2057e.m mVar15 = mVar2;
                a(iVar4, interfaceC0196e4, mVar15, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i312);
                i24 = Integer.MAX_VALUE;
                iVar3 = iVar4;
                interfaceC0196e3 = interfaceC0196e4;
                mVar3 = mVar15;
                bVar2 = bVar3;
                i23 = i27;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                bVar2 = bVar;
                iVar3 = iVar2;
                i23 = i21;
                interfaceC0196e3 = interfaceC0196e2;
                mVar3 = mVar2;
                i24 = i10;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: S.N
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                        H0.h hVar2 = hVar;
                        S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= BR.showDescription;
        mVar2 = mVar;
        i17 = i13 & 8;
        if (i17 != 0) {
            if ((i12 & 3072) == 0) {
                if (c6994qI.O(bVar)) {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i18 = 1024;
                }
                i14 |= i18;
            }
            i19 = i14 | 24576;
            i20 = i13 & 32;
            if (i20 != 0) {
                if ((196608 & i12) == 0) {
                    i21 = i11;
                    if (c6994qI.e(i21)) {
                        i22 = 131072;
                    } else {
                        i22 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i19 |= i22;
                }
                if ((i12 & 1572864) == 0) {
                    if (c6994qI.C(hVar)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i19 |= i28;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c6994qI.s(i19 & 1, z10)) {
                    if (i29 != 0) {
                        iVar4 = O0.i.a.f14365a;
                        i25 = i17;
                    } else {
                        i25 = i17;
                        iVar4 = iVar2;
                    }
                    if (i30 != 0) {
                        interfaceC0196e4 = C2057e.f18731a;
                    } else {
                        interfaceC0196e4 = interfaceC0196e2;
                    }
                    if (i15 != 0) {
                        mVar2 = C2057e.f18733c;
                    }
                    if (i25 != 0) {
                        bVar3 = O0.c.a.f14348j;
                        i26 = i20;
                    } else {
                        i26 = i20;
                        bVar3 = bVar;
                    }
                    if (i26 != 0) {
                        i27 = Integer.MAX_VALUE;
                    } else {
                        i27 = i21;
                    }
                    int i313 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                    c6994q = c6994qI;
                    C2057e.m mVar16 = mVar2;
                    a(iVar4, interfaceC0196e4, mVar16, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i313);
                    i24 = Integer.MAX_VALUE;
                    iVar3 = iVar4;
                    interfaceC0196e3 = interfaceC0196e4;
                    mVar3 = mVar16;
                    bVar2 = bVar3;
                    i23 = i27;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    bVar2 = bVar;
                    iVar3 = iVar2;
                    i23 = i21;
                    interfaceC0196e3 = interfaceC0196e2;
                    mVar3 = mVar2;
                    i24 = i10;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: S.N
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                            H0.h hVar2 = hVar;
                            S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i19 = 221184 | i14;
            i21 = i11;
            if ((i12 & 1572864) == 0) {
                if (c6994qI.C(hVar)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i19 |= i28;
            }
            if ((599187 & i19) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i19 & 1, z10)) {
                if (i29 != 0) {
                    iVar4 = O0.i.a.f14365a;
                    i25 = i17;
                } else {
                    i25 = i17;
                    iVar4 = iVar2;
                }
                if (i30 != 0) {
                    interfaceC0196e4 = C2057e.f18731a;
                } else {
                    interfaceC0196e4 = interfaceC0196e2;
                }
                if (i15 != 0) {
                    mVar2 = C2057e.f18733c;
                }
                if (i25 != 0) {
                    bVar3 = O0.c.a.f14348j;
                    i26 = i20;
                } else {
                    i26 = i20;
                    bVar3 = bVar;
                }
                if (i26 != 0) {
                    i27 = Integer.MAX_VALUE;
                } else {
                    i27 = i21;
                }
                int i314 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                c6994q = c6994qI;
                C2057e.m mVar17 = mVar2;
                a(iVar4, interfaceC0196e4, mVar17, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i314);
                i24 = Integer.MAX_VALUE;
                iVar3 = iVar4;
                interfaceC0196e3 = interfaceC0196e4;
                mVar3 = mVar17;
                bVar2 = bVar3;
                i23 = i27;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                bVar2 = bVar;
                iVar3 = iVar2;
                i23 = i21;
                interfaceC0196e3 = interfaceC0196e2;
                mVar3 = mVar2;
                i24 = i10;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: S.N
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                        H0.h hVar2 = hVar;
                        S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= 3072;
        i19 = i14 | 24576;
        i20 = i13 & 32;
        if (i20 != 0) {
            if ((196608 & i12) == 0) {
                i21 = i11;
                if (c6994qI.e(i21)) {
                    i22 = 131072;
                } else {
                    i22 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i19 |= i22;
            }
            if ((i12 & 1572864) == 0) {
                if (c6994qI.C(hVar)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i19 |= i28;
            }
            if ((599187 & i19) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i19 & 1, z10)) {
                if (i29 != 0) {
                    iVar4 = O0.i.a.f14365a;
                    i25 = i17;
                } else {
                    i25 = i17;
                    iVar4 = iVar2;
                }
                if (i30 != 0) {
                    interfaceC0196e4 = C2057e.f18731a;
                } else {
                    interfaceC0196e4 = interfaceC0196e2;
                }
                if (i15 != 0) {
                    mVar2 = C2057e.f18733c;
                }
                if (i25 != 0) {
                    bVar3 = O0.c.a.f14348j;
                    i26 = i20;
                } else {
                    i26 = i20;
                    bVar3 = bVar;
                }
                if (i26 != 0) {
                    i27 = Integer.MAX_VALUE;
                } else {
                    i27 = i21;
                }
                int i315 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
                c6994q = c6994qI;
                C2057e.m mVar18 = mVar2;
                a(iVar4, interfaceC0196e4, mVar18, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i315);
                i24 = Integer.MAX_VALUE;
                iVar3 = iVar4;
                interfaceC0196e3 = interfaceC0196e4;
                mVar3 = mVar18;
                bVar2 = bVar3;
                i23 = i27;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                bVar2 = bVar;
                iVar3 = iVar2;
                i23 = i21;
                interfaceC0196e3 = interfaceC0196e2;
                mVar3 = mVar2;
                i24 = i10;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: S.N
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                        H0.h hVar2 = hVar;
                        S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i19 = 221184 | i14;
        i21 = i11;
        if ((i12 & 1572864) == 0) {
            if (c6994qI.C(hVar)) {
                i28 = 1048576;
            } else {
                i28 = 524288;
            }
            i19 |= i28;
        }
        if ((599187 & i19) != 599186) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i19 & 1, z10)) {
            if (i29 != 0) {
                iVar4 = O0.i.a.f14365a;
                i25 = i17;
            } else {
                i25 = i17;
                iVar4 = iVar2;
            }
            if (i30 != 0) {
                interfaceC0196e4 = C2057e.f18731a;
            } else {
                interfaceC0196e4 = interfaceC0196e2;
            }
            if (i15 != 0) {
                mVar2 = C2057e.f18733c;
            }
            if (i25 != 0) {
                bVar3 = O0.c.a.f14348j;
                i26 = i20;
            } else {
                i26 = i20;
                bVar3 = bVar;
            }
            if (i26 != 0) {
                i27 = Integer.MAX_VALUE;
            } else {
                i27 = i21;
            }
            int i316 = (i19 & 14) | 1572864 | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | ((i19 << 3) & 29360128);
            c6994q = c6994qI;
            C2057e.m mVar19 = mVar2;
            a(iVar4, interfaceC0196e4, mVar19, bVar3, i27, C2049b0.f18725b, hVar, c6994q, i316);
            i24 = Integer.MAX_VALUE;
            iVar3 = iVar4;
            interfaceC0196e3 = interfaceC0196e4;
            mVar3 = mVar19;
            bVar2 = bVar3;
            i23 = i27;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            bVar2 = bVar;
            iVar3 = iVar2;
            i23 = i21;
            interfaceC0196e3 = interfaceC0196e2;
            mVar3 = mVar2;
            i24 = i10;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: S.N
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                    H0.h hVar2 = hVar;
                    S.b(iVar3, interfaceC0196e3, mVar3, bVar2, i24, i23, hVar2, (InterfaceC6988n) obj, iM, i13);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(p252m1.Z z10, C2046a0 c2046a0, long j10, p308oi.l lVar) {
        if (com.apple.android.music.library3.X0.e(com.apple.android.music.library3.X0.d(z10)) != 0.0f) {
            z10.o(z10.v(Log.LOG_LEVEL_OFF));
            return;
        }
        com.apple.android.music.library3.X0.d(z10);
        p252m1.y0 y0VarZ = z10.z(j10);
        lVar.invoke(y0VarZ);
        c2046a0.d(y0VarZ);
        c2046a0.a(y0VarZ);
    }

    public static final p252m1.Z d(Iterator<? extends p252m1.Z> it, D0.n nVar) {
        try {
            if (!(it instanceof E)) {
                return it.next();
            }
            kotlin.jvm.internal.l.d(nVar);
            throw null;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }
}
