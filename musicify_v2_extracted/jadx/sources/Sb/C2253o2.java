package Sb;

import U.C2403c;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p268mh.C5525w;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;

/* JADX INFO: renamed from: Sb.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2253o2 {
    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ea A[PHI: r0 r5 r6 r8 r10 r14
      0x00ea: PHI (r0v34 int) = (r0v11 int), (r0v35 int) binds: [B:73:0x010b, B:62:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r5v4 java.util.List) = (r5v2 java.util.List), (r5v5 java.util.List) binds: [B:73:0x010b, B:62:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r6v19 O2.e) = (r6v16 O2.e), (r6v20 O2.e) binds: [B:73:0x010b, B:62:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r8v5 float) = (r8v2 float), (r8v6 float) binds: [B:73:0x010b, B:62:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r10v3 O0.i) = (r10v1 O0.i), (r10v4 O0.i) binds: [B:73:0x010b, B:62:0x00de] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r14v8 H0.h) = (r14v4 H0.h), (r14v3 H0.h) binds: [B:73:0x010b, B:62:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x0103  */
    /* JADX WARN: Code duplicated, block: B:74:0x010d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0127  */
    /* JADX WARN: Code duplicated, block: B:78:0x0129  */
    /* JADX WARN: Code duplicated, block: B:81:0x0157  */
    /* JADX WARN: Code duplicated, block: B:82:0x0159  */
    /* JADX WARN: Code duplicated, block: B:85:0x0167  */
    /* JADX WARN: Code duplicated, block: B:86:0x0169  */
    /* JADX WARN: Code duplicated, block: B:89:0x0187  */
    /* JADX WARN: Code duplicated, block: B:90:0x0189  */
    /* JADX WARN: Code duplicated, block: B:93:0x0191  */
    /* JADX WARN: Code duplicated, block: B:95:0x0195  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e4  */
    public static final void a(final List items, final p202ja.E0 preferencesManager, O0.i iVar, O2.e eVar, final String str, float f10, List list, H0.h hVar, H0.h hVar2, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        O2.e eVar2;
        int i12;
        List list2;
        int i13;
        H0.h hVar3;
        int i14;
        H0.h hVar4;
        int i15;
        final O2.e eVar3;
        int i16;
        O0.i iVar2;
        final List list3;
        final float f11;
        final H0.h hVar5;
        final H0.h hVar6;
        boolean z10;
        int i17;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Object objA;
        C6994q c6994q;
        final H0.h hVar7;
        final List list4;
        final O2.e eVar4;
        final float f12;
        final H0.h hVar8;
        p506z0.S0 s0A0;
        kotlin.jvm.internal.l.g(items, "items");
        kotlin.jvm.internal.l.g(preferencesManager, "preferencesManager");
        C6994q c6994qI = interfaceC6988n.i(-237233999);
        int i18 = i10 | (c6994qI.C(items) ? 4 : 2) | (c6994qI.C(preferencesManager) ? 32 : 16);
        int i19 = i18 | BR.showDescription;
        int i20 = i11 & 8;
        if (i20 != 0) {
            i12 = i18 | 3456;
            eVar2 = eVar;
        } else {
            eVar2 = eVar;
            i12 = i19 | (c6994qI.C(eVar2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i21 = i12 | (c6994qI.O(str) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        int i22 = 65536 | i21;
        int i23 = i11 & 64;
        if (i23 != 0) {
            i13 = i21 | 1638400;
            list2 = list;
        } else {
            list2 = list;
            i13 = i22 | (c6994qI.C(list2) ? 1048576 : 524288);
        }
        int i24 = i11 & 128;
        if (i24 == 0) {
            if ((i10 & 12582912) == 0) {
                hVar3 = hVar;
                i13 |= c6994qI.C(hVar3) ? 8388608 : 4194304;
            }
            i14 = i11 & 256;
            if (i14 != 0) {
                i13 |= 100663296;
                hVar4 = hVar2;
            } else {
                hVar4 = hVar2;
                if ((i10 & 100663296) == 0) {
                    if (c6994qI.C(hVar4)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i13 |= i15;
                }
            }
            if ((i13 & 38347923) == 38347922 || !c6994qI.j()) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    O0.i.a aVar = O0.i.a.f14365a;
                    if (i20 != 0) {
                        eVar2 = null;
                    }
                    float f13 = E1.M.f(c6994qI, R.dimen.default_padding);
                    int i25 = i13 & (-458753);
                    if (i23 != 0) {
                        list2 = null;
                    }
                    if (i24 != 0) {
                        hVar3 = null;
                    }
                    eVar3 = eVar2;
                    i16 = i25;
                    iVar2 = aVar;
                    list3 = list2;
                    f11 = f13;
                    if (i14 != 0) {
                        hVar5 = hVar3;
                        hVar6 = null;
                    }
                    c6994qI.Z();
                    U.L lA = U.O.a(0, c6994qI, 3);
                    C5525w c5525wM = Gj.f.m(c6994qI);
                    O0.i iVarK = Gj.f.k(iVar2, c5525wM, 0.0f, 6);
                    C2298v c2298v = C2298v.f20504a;
                    if (str == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    c2298v.getClass();
                    i17 = i16;
                    S.T0 t0J = O2.j.j(C2298v.e(z10, 0.0f, c6994qI, BR.showDescription, 2), S.O0.a(((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 2), c6994qI);
                    c6994qI.P(1835976159);
                    if ((i17 & 57344) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean zC = z11 | c6994qI.C(list3);
                    if ((i17 & 29360128) == 8388608) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zC2 = zC | z12 | c6994qI.C(items) | c6994qI.C(eVar3) | c6994qI.C(preferencesManager) | c6994qI.d(f11);
                    if ((i17 & 234881024) == 67108864) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zC2 | z13;
                    objA = c6994qI.A();
                    if (z14 || objA == InterfaceC6988n.a.f86081a) {
                        p308oi.l lVar = new p308oi.l() { // from class: Sb.c2
                            @Override // p308oi.l
                            public final Object invoke(Object obj) {
                                U.E LazyColumn = (U.E) obj;
                                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                                String str2 = str;
                                if (str2 != null) {
                                    U.E.f(LazyColumn, null, new H0.h(776109537, new C2183e2(str2, list3), true), 3);
                                }
                                H0.h hVar9 = hVar5;
                                if (hVar9 != null) {
                                    U.E.f(LazyColumn, null, new H0.h(477213592, new C2190f2(hVar9, 0), true), 3);
                                }
                                for (com.apple.android.music.settings2.model.b bVar : items) {
                                    boolean z15 = bVar instanceof com.apple.android.music.settings2.model.b.a;
                                    O2.e eVar5 = eVar3;
                                    p202ja.E0 e10 = preferencesManager;
                                    if (z15) {
                                        com.apple.android.music.settings2.model.b.a aVar2 = (com.apple.android.music.settings2.model.b.a) bVar;
                                        U.E.f(LazyColumn, null, new H0.h(717048838, new C2197g2(aVar2), true), 3);
                                        com.apple.android.music.settings2.model.b.a aVar3 = (com.apple.android.music.settings2.model.b.a) bVar;
                                        U.E.d(LazyColumn, aVar3.f49937c.size(), new K.n1(aVar2, 1), new H0.h(724352989, new C2204h2(aVar2, eVar5, e10), true), 4);
                                        CharSequence charSequence = aVar3.f49938d;
                                        if (charSequence != null) {
                                            if (charSequence instanceof C7015c) {
                                                U.E.f(LazyColumn, null, new H0.h(886960080, new C2211i2(charSequence), true), 3);
                                            } else {
                                                U.E.f(LazyColumn, null, new H0.h(-783768089, new C2218j2(charSequence), true), 3);
                                            }
                                        }
                                        U.E.f(LazyColumn, null, new H0.h(-1046091601, new C2225k2(f11), true), 3);
                                    } else {
                                        if (!(bVar instanceof com.apple.android.music.settings2.model.b.AbstractC0601b)) {
                                            throw new p020ai.n();
                                        }
                                        U.E.f(LazyColumn, null, new H0.h(-1119669443, new C2232l2((com.apple.android.music.settings2.model.b.AbstractC0601b) bVar, eVar5, e10), true), 3);
                                    }
                                }
                                H0.h hVar10 = hVar6;
                                if (hVar10 != null) {
                                    U.E.f(LazyColumn, null, new H0.h(-1328289703, new C2239m2(hVar10, 0), true), 3);
                                }
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(lVar);
                        objA = lVar;
                    }
                    c6994qI.Y(false);
                    C2403c.a(iVarK, lA, t0J, null, null, null, false, null, (p308oi.l) objA, c6994qI, 0, 504);
                    c6994q = c6994qI;
                    p506z0.F.a(Rb.n.f17007b.b(c5525wM), H0.i.c(-223576719, true, new C2246n2(list3), c6994q), c6994q, 56);
                    hVar7 = hVar6;
                    list4 = list3;
                    eVar4 = eVar3;
                    f12 = f11;
                    hVar8 = hVar5;
                } else {
                    c6994qI.I();
                    int i26 = i13 & (-458753);
                    iVar2 = iVar;
                    f11 = f10;
                    eVar3 = eVar2;
                    i16 = i26;
                    list3 = list2;
                }
                hVar6 = hVar4;
                hVar5 = hVar3;
                c6994qI.Z();
                U.L lA2 = U.O.a(0, c6994qI, 3);
                C5525w c5525wM2 = Gj.f.m(c6994qI);
                O0.i iVarK2 = Gj.f.k(iVar2, c5525wM2, 0.0f, 6);
                C2298v c2298v2 = C2298v.f20504a;
                if (str == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                c2298v2.getClass();
                i17 = i16;
                S.T0 t0J2 = O2.j.j(C2298v.e(z10, 0.0f, c6994qI, BR.showDescription, 2), S.O0.a(((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 2), c6994qI);
                c6994qI.P(1835976159);
                if ((i17 & 57344) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean zC3 = z11 | c6994qI.C(list3);
                if ((i17 & 29360128) == 8388608) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zC4 = zC3 | z12 | c6994qI.C(items) | c6994qI.C(eVar3) | c6994qI.C(preferencesManager) | c6994qI.d(f11);
                if ((i17 & 234881024) == 67108864) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zC4 | z13;
                objA = c6994qI.A();
                if (z14) {
                    p308oi.l lVar2 = new p308oi.l() { // from class: Sb.c2
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            U.E LazyColumn = (U.E) obj;
                            kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                            String str2 = str;
                            if (str2 != null) {
                                U.E.f(LazyColumn, null, new H0.h(776109537, new C2183e2(str2, list3), true), 3);
                            }
                            H0.h hVar9 = hVar5;
                            if (hVar9 != null) {
                                U.E.f(LazyColumn, null, new H0.h(477213592, new C2190f2(hVar9, 0), true), 3);
                            }
                            for (com.apple.android.music.settings2.model.b bVar : items) {
                                boolean z15 = bVar instanceof com.apple.android.music.settings2.model.b.a;
                                O2.e eVar5 = eVar3;
                                p202ja.E0 e10 = preferencesManager;
                                if (z15) {
                                    com.apple.android.music.settings2.model.b.a aVar2 = (com.apple.android.music.settings2.model.b.a) bVar;
                                    U.E.f(LazyColumn, null, new H0.h(717048838, new C2197g2(aVar2), true), 3);
                                    com.apple.android.music.settings2.model.b.a aVar3 = (com.apple.android.music.settings2.model.b.a) bVar;
                                    U.E.d(LazyColumn, aVar3.f49937c.size(), new K.n1(aVar2, 1), new H0.h(724352989, new C2204h2(aVar2, eVar5, e10), true), 4);
                                    CharSequence charSequence = aVar3.f49938d;
                                    if (charSequence != null) {
                                        if (charSequence instanceof C7015c) {
                                            U.E.f(LazyColumn, null, new H0.h(886960080, new C2211i2(charSequence), true), 3);
                                        } else {
                                            U.E.f(LazyColumn, null, new H0.h(-783768089, new C2218j2(charSequence), true), 3);
                                        }
                                    }
                                    U.E.f(LazyColumn, null, new H0.h(-1046091601, new C2225k2(f11), true), 3);
                                } else {
                                    if (!(bVar instanceof com.apple.android.music.settings2.model.b.AbstractC0601b)) {
                                        throw new p020ai.n();
                                    }
                                    U.E.f(LazyColumn, null, new H0.h(-1119669443, new C2232l2((com.apple.android.music.settings2.model.b.AbstractC0601b) bVar, eVar5, e10), true), 3);
                                }
                            }
                            H0.h hVar10 = hVar6;
                            if (hVar10 != null) {
                                U.E.f(LazyColumn, null, new H0.h(-1328289703, new C2239m2(hVar10, 0), true), 3);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(lVar2);
                    objA = lVar2;
                } else {
                    p308oi.l lVar3 = new p308oi.l() { // from class: Sb.c2
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            U.E LazyColumn = (U.E) obj;
                            kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                            String str2 = str;
                            if (str2 != null) {
                                U.E.f(LazyColumn, null, new H0.h(776109537, new C2183e2(str2, list3), true), 3);
                            }
                            H0.h hVar9 = hVar5;
                            if (hVar9 != null) {
                                U.E.f(LazyColumn, null, new H0.h(477213592, new C2190f2(hVar9, 0), true), 3);
                            }
                            for (com.apple.android.music.settings2.model.b bVar : items) {
                                boolean z15 = bVar instanceof com.apple.android.music.settings2.model.b.a;
                                O2.e eVar5 = eVar3;
                                p202ja.E0 e10 = preferencesManager;
                                if (z15) {
                                    com.apple.android.music.settings2.model.b.a aVar2 = (com.apple.android.music.settings2.model.b.a) bVar;
                                    U.E.f(LazyColumn, null, new H0.h(717048838, new C2197g2(aVar2), true), 3);
                                    com.apple.android.music.settings2.model.b.a aVar3 = (com.apple.android.music.settings2.model.b.a) bVar;
                                    U.E.d(LazyColumn, aVar3.f49937c.size(), new K.n1(aVar2, 1), new H0.h(724352989, new C2204h2(aVar2, eVar5, e10), true), 4);
                                    CharSequence charSequence = aVar3.f49938d;
                                    if (charSequence != null) {
                                        if (charSequence instanceof C7015c) {
                                            U.E.f(LazyColumn, null, new H0.h(886960080, new C2211i2(charSequence), true), 3);
                                        } else {
                                            U.E.f(LazyColumn, null, new H0.h(-783768089, new C2218j2(charSequence), true), 3);
                                        }
                                    }
                                    U.E.f(LazyColumn, null, new H0.h(-1046091601, new C2225k2(f11), true), 3);
                                } else {
                                    if (!(bVar instanceof com.apple.android.music.settings2.model.b.AbstractC0601b)) {
                                        throw new p020ai.n();
                                    }
                                    U.E.f(LazyColumn, null, new H0.h(-1119669443, new C2232l2((com.apple.android.music.settings2.model.b.AbstractC0601b) bVar, eVar5, e10), true), 3);
                                }
                            }
                            H0.h hVar10 = hVar6;
                            if (hVar10 != null) {
                                U.E.f(LazyColumn, null, new H0.h(-1328289703, new C2239m2(hVar10, 0), true), 3);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(lVar3);
                    objA = lVar3;
                }
                c6994qI.Y(false);
                C2403c.a(iVarK2, lA2, t0J2, null, null, null, false, null, (p308oi.l) objA, c6994qI, 0, 504);
                c6994q = c6994qI;
                p506z0.F.a(Rb.n.f17007b.b(c5525wM2), H0.i.c(-223576719, true, new C2246n2(list3), c6994q), c6994q, 56);
                hVar7 = hVar6;
                list4 = list3;
                eVar4 = eVar3;
                f12 = f11;
                hVar8 = hVar5;
            } else {
                c6994qI.I();
                iVar2 = iVar;
                f12 = f10;
                eVar4 = eVar2;
                list4 = list2;
                c6994q = c6994qI;
                hVar7 = hVar4;
                hVar8 = hVar3;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                final O0.i iVar3 = iVar2;
                s0A0.f85921d = new p308oi.p() { // from class: Sb.d2
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H0.h hVar9 = hVar7;
                        C2253o2.a(items, preferencesManager, iVar3, eVar4, str, f12, list4, hVar8, hVar9, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 12582912;
        hVar3 = hVar;
        i14 = i11 & 256;
        if (i14 != 0) {
            i13 |= 100663296;
            hVar4 = hVar2;
        } else {
            hVar4 = hVar2;
            if ((i10 & 100663296) == 0) {
                if (c6994qI.C(hVar4)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i13 |= i15;
            }
        }
        if ((i13 & 38347923) == 38347922) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                O0.i.a aVar2 = O0.i.a.f14365a;
                if (i20 != 0) {
                    eVar2 = null;
                }
                float f14 = E1.M.f(c6994qI, R.dimen.default_padding);
                int i27 = i13 & (-458753);
                if (i23 != 0) {
                    list2 = null;
                }
                if (i24 != 0) {
                    hVar3 = null;
                }
                eVar3 = eVar2;
                i16 = i27;
                iVar2 = aVar2;
                list3 = list2;
                f11 = f14;
                if (i14 != 0) {
                    hVar5 = hVar3;
                    hVar6 = null;
                } else {
                    hVar6 = hVar4;
                    hVar5 = hVar3;
                }
            } else {
                O0.i.a aVar3 = O0.i.a.f14365a;
                if (i20 != 0) {
                    eVar2 = null;
                }
                float f15 = E1.M.f(c6994qI, R.dimen.default_padding);
                int i28 = i13 & (-458753);
                if (i23 != 0) {
                    list2 = null;
                }
                if (i24 != 0) {
                    hVar3 = null;
                }
                eVar3 = eVar2;
                i16 = i28;
                iVar2 = aVar3;
                list3 = list2;
                f11 = f15;
                if (i14 != 0) {
                    hVar5 = hVar3;
                    hVar6 = null;
                } else {
                    hVar6 = hVar4;
                    hVar5 = hVar3;
                }
            }
            c6994qI.Z();
            U.L lA3 = U.O.a(0, c6994qI, 3);
            C5525w c5525wM3 = Gj.f.m(c6994qI);
            O0.i iVarK3 = Gj.f.k(iVar2, c5525wM3, 0.0f, 6);
            C2298v c2298v3 = C2298v.f20504a;
            if (str == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            c2298v3.getClass();
            i17 = i16;
            S.T0 t0J3 = O2.j.j(C2298v.e(z10, 0.0f, c6994qI, BR.showDescription, 2), S.O0.a(((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 2), c6994qI);
            c6994qI.P(1835976159);
            if ((i17 & 57344) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean zC5 = z11 | c6994qI.C(list3);
            if ((i17 & 29360128) == 8388608) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zC6 = zC5 | z12 | c6994qI.C(items) | c6994qI.C(eVar3) | c6994qI.C(preferencesManager) | c6994qI.d(f11);
            if ((i17 & 234881024) == 67108864) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zC6 | z13;
            objA = c6994qI.A();
            if (z14) {
                p308oi.l lVar4 = new p308oi.l() { // from class: Sb.c2
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        U.E LazyColumn = (U.E) obj;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        String str2 = str;
                        if (str2 != null) {
                            U.E.f(LazyColumn, null, new H0.h(776109537, new C2183e2(str2, list3), true), 3);
                        }
                        H0.h hVar9 = hVar5;
                        if (hVar9 != null) {
                            U.E.f(LazyColumn, null, new H0.h(477213592, new C2190f2(hVar9, 0), true), 3);
                        }
                        for (com.apple.android.music.settings2.model.b bVar : items) {
                            boolean z15 = bVar instanceof com.apple.android.music.settings2.model.b.a;
                            O2.e eVar5 = eVar3;
                            p202ja.E0 e10 = preferencesManager;
                            if (z15) {
                                com.apple.android.music.settings2.model.b.a aVar4 = (com.apple.android.music.settings2.model.b.a) bVar;
                                U.E.f(LazyColumn, null, new H0.h(717048838, new C2197g2(aVar4), true), 3);
                                com.apple.android.music.settings2.model.b.a aVar5 = (com.apple.android.music.settings2.model.b.a) bVar;
                                U.E.d(LazyColumn, aVar5.f49937c.size(), new K.n1(aVar4, 1), new H0.h(724352989, new C2204h2(aVar4, eVar5, e10), true), 4);
                                CharSequence charSequence = aVar5.f49938d;
                                if (charSequence != null) {
                                    if (charSequence instanceof C7015c) {
                                        U.E.f(LazyColumn, null, new H0.h(886960080, new C2211i2(charSequence), true), 3);
                                    } else {
                                        U.E.f(LazyColumn, null, new H0.h(-783768089, new C2218j2(charSequence), true), 3);
                                    }
                                }
                                U.E.f(LazyColumn, null, new H0.h(-1046091601, new C2225k2(f11), true), 3);
                            } else {
                                if (!(bVar instanceof com.apple.android.music.settings2.model.b.AbstractC0601b)) {
                                    throw new p020ai.n();
                                }
                                U.E.f(LazyColumn, null, new H0.h(-1119669443, new C2232l2((com.apple.android.music.settings2.model.b.AbstractC0601b) bVar, eVar5, e10), true), 3);
                            }
                        }
                        H0.h hVar10 = hVar6;
                        if (hVar10 != null) {
                            U.E.f(LazyColumn, null, new H0.h(-1328289703, new C2239m2(hVar10, 0), true), 3);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar4);
                objA = lVar4;
            } else {
                p308oi.l lVar5 = new p308oi.l() { // from class: Sb.c2
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        U.E LazyColumn = (U.E) obj;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        String str2 = str;
                        if (str2 != null) {
                            U.E.f(LazyColumn, null, new H0.h(776109537, new C2183e2(str2, list3), true), 3);
                        }
                        H0.h hVar9 = hVar5;
                        if (hVar9 != null) {
                            U.E.f(LazyColumn, null, new H0.h(477213592, new C2190f2(hVar9, 0), true), 3);
                        }
                        for (com.apple.android.music.settings2.model.b bVar : items) {
                            boolean z15 = bVar instanceof com.apple.android.music.settings2.model.b.a;
                            O2.e eVar5 = eVar3;
                            p202ja.E0 e10 = preferencesManager;
                            if (z15) {
                                com.apple.android.music.settings2.model.b.a aVar4 = (com.apple.android.music.settings2.model.b.a) bVar;
                                U.E.f(LazyColumn, null, new H0.h(717048838, new C2197g2(aVar4), true), 3);
                                com.apple.android.music.settings2.model.b.a aVar5 = (com.apple.android.music.settings2.model.b.a) bVar;
                                U.E.d(LazyColumn, aVar5.f49937c.size(), new K.n1(aVar4, 1), new H0.h(724352989, new C2204h2(aVar4, eVar5, e10), true), 4);
                                CharSequence charSequence = aVar5.f49938d;
                                if (charSequence != null) {
                                    if (charSequence instanceof C7015c) {
                                        U.E.f(LazyColumn, null, new H0.h(886960080, new C2211i2(charSequence), true), 3);
                                    } else {
                                        U.E.f(LazyColumn, null, new H0.h(-783768089, new C2218j2(charSequence), true), 3);
                                    }
                                }
                                U.E.f(LazyColumn, null, new H0.h(-1046091601, new C2225k2(f11), true), 3);
                            } else {
                                if (!(bVar instanceof com.apple.android.music.settings2.model.b.AbstractC0601b)) {
                                    throw new p020ai.n();
                                }
                                U.E.f(LazyColumn, null, new H0.h(-1119669443, new C2232l2((com.apple.android.music.settings2.model.b.AbstractC0601b) bVar, eVar5, e10), true), 3);
                            }
                        }
                        H0.h hVar10 = hVar6;
                        if (hVar10 != null) {
                            U.E.f(LazyColumn, null, new H0.h(-1328289703, new C2239m2(hVar10, 0), true), 3);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar5);
                objA = lVar5;
            }
            c6994qI.Y(false);
            C2403c.a(iVarK3, lA3, t0J3, null, null, null, false, null, (p308oi.l) objA, c6994qI, 0, 504);
            c6994q = c6994qI;
            p506z0.F.a(Rb.n.f17007b.b(c5525wM3), H0.i.c(-223576719, true, new C2246n2(list3), c6994q), c6994q, 56);
            hVar7 = hVar6;
            list4 = list3;
            eVar4 = eVar3;
            f12 = f11;
            hVar8 = hVar5;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                O0.i.a aVar4 = O0.i.a.f14365a;
                if (i20 != 0) {
                    eVar2 = null;
                }
                float f16 = E1.M.f(c6994qI, R.dimen.default_padding);
                int i29 = i13 & (-458753);
                if (i23 != 0) {
                    list2 = null;
                }
                if (i24 != 0) {
                    hVar3 = null;
                }
                eVar3 = eVar2;
                i16 = i29;
                iVar2 = aVar4;
                list3 = list2;
                f11 = f16;
                if (i14 != 0) {
                    hVar5 = hVar3;
                    hVar6 = null;
                } else {
                    hVar6 = hVar4;
                    hVar5 = hVar3;
                }
            } else {
                O0.i.a aVar5 = O0.i.a.f14365a;
                if (i20 != 0) {
                    eVar2 = null;
                }
                float f17 = E1.M.f(c6994qI, R.dimen.default_padding);
                int i210 = i13 & (-458753);
                if (i23 != 0) {
                    list2 = null;
                }
                if (i24 != 0) {
                    hVar3 = null;
                }
                eVar3 = eVar2;
                i16 = i210;
                iVar2 = aVar5;
                list3 = list2;
                f11 = f17;
                if (i14 != 0) {
                    hVar5 = hVar3;
                    hVar6 = null;
                } else {
                    hVar6 = hVar4;
                    hVar5 = hVar3;
                }
            }
            c6994qI.Z();
            U.L lA4 = U.O.a(0, c6994qI, 3);
            C5525w c5525wM4 = Gj.f.m(c6994qI);
            O0.i iVarK4 = Gj.f.k(iVar2, c5525wM4, 0.0f, 6);
            C2298v c2298v4 = C2298v.f20504a;
            if (str == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            c2298v4.getClass();
            i17 = i16;
            S.T0 t0J4 = O2.j.j(C2298v.e(z10, 0.0f, c6994qI, BR.showDescription, 2), S.O0.a(((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 2), c6994qI);
            c6994qI.P(1835976159);
            if ((i17 & 57344) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean zC7 = z11 | c6994qI.C(list3);
            if ((i17 & 29360128) == 8388608) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zC8 = zC7 | z12 | c6994qI.C(items) | c6994qI.C(eVar3) | c6994qI.C(preferencesManager) | c6994qI.d(f11);
            if ((i17 & 234881024) == 67108864) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zC8 | z13;
            objA = c6994qI.A();
            if (z14) {
                p308oi.l lVar6 = new p308oi.l() { // from class: Sb.c2
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        U.E LazyColumn = (U.E) obj;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        String str2 = str;
                        if (str2 != null) {
                            U.E.f(LazyColumn, null, new H0.h(776109537, new C2183e2(str2, list3), true), 3);
                        }
                        H0.h hVar9 = hVar5;
                        if (hVar9 != null) {
                            U.E.f(LazyColumn, null, new H0.h(477213592, new C2190f2(hVar9, 0), true), 3);
                        }
                        for (com.apple.android.music.settings2.model.b bVar : items) {
                            boolean z15 = bVar instanceof com.apple.android.music.settings2.model.b.a;
                            O2.e eVar5 = eVar3;
                            p202ja.E0 e10 = preferencesManager;
                            if (z15) {
                                com.apple.android.music.settings2.model.b.a aVar6 = (com.apple.android.music.settings2.model.b.a) bVar;
                                U.E.f(LazyColumn, null, new H0.h(717048838, new C2197g2(aVar6), true), 3);
                                com.apple.android.music.settings2.model.b.a aVar7 = (com.apple.android.music.settings2.model.b.a) bVar;
                                U.E.d(LazyColumn, aVar7.f49937c.size(), new K.n1(aVar6, 1), new H0.h(724352989, new C2204h2(aVar6, eVar5, e10), true), 4);
                                CharSequence charSequence = aVar7.f49938d;
                                if (charSequence != null) {
                                    if (charSequence instanceof C7015c) {
                                        U.E.f(LazyColumn, null, new H0.h(886960080, new C2211i2(charSequence), true), 3);
                                    } else {
                                        U.E.f(LazyColumn, null, new H0.h(-783768089, new C2218j2(charSequence), true), 3);
                                    }
                                }
                                U.E.f(LazyColumn, null, new H0.h(-1046091601, new C2225k2(f11), true), 3);
                            } else {
                                if (!(bVar instanceof com.apple.android.music.settings2.model.b.AbstractC0601b)) {
                                    throw new p020ai.n();
                                }
                                U.E.f(LazyColumn, null, new H0.h(-1119669443, new C2232l2((com.apple.android.music.settings2.model.b.AbstractC0601b) bVar, eVar5, e10), true), 3);
                            }
                        }
                        H0.h hVar10 = hVar6;
                        if (hVar10 != null) {
                            U.E.f(LazyColumn, null, new H0.h(-1328289703, new C2239m2(hVar10, 0), true), 3);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar6);
                objA = lVar6;
            } else {
                p308oi.l lVar7 = new p308oi.l() { // from class: Sb.c2
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        U.E LazyColumn = (U.E) obj;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        String str2 = str;
                        if (str2 != null) {
                            U.E.f(LazyColumn, null, new H0.h(776109537, new C2183e2(str2, list3), true), 3);
                        }
                        H0.h hVar9 = hVar5;
                        if (hVar9 != null) {
                            U.E.f(LazyColumn, null, new H0.h(477213592, new C2190f2(hVar9, 0), true), 3);
                        }
                        for (com.apple.android.music.settings2.model.b bVar : items) {
                            boolean z15 = bVar instanceof com.apple.android.music.settings2.model.b.a;
                            O2.e eVar5 = eVar3;
                            p202ja.E0 e10 = preferencesManager;
                            if (z15) {
                                com.apple.android.music.settings2.model.b.a aVar6 = (com.apple.android.music.settings2.model.b.a) bVar;
                                U.E.f(LazyColumn, null, new H0.h(717048838, new C2197g2(aVar6), true), 3);
                                com.apple.android.music.settings2.model.b.a aVar7 = (com.apple.android.music.settings2.model.b.a) bVar;
                                U.E.d(LazyColumn, aVar7.f49937c.size(), new K.n1(aVar6, 1), new H0.h(724352989, new C2204h2(aVar6, eVar5, e10), true), 4);
                                CharSequence charSequence = aVar7.f49938d;
                                if (charSequence != null) {
                                    if (charSequence instanceof C7015c) {
                                        U.E.f(LazyColumn, null, new H0.h(886960080, new C2211i2(charSequence), true), 3);
                                    } else {
                                        U.E.f(LazyColumn, null, new H0.h(-783768089, new C2218j2(charSequence), true), 3);
                                    }
                                }
                                U.E.f(LazyColumn, null, new H0.h(-1046091601, new C2225k2(f11), true), 3);
                            } else {
                                if (!(bVar instanceof com.apple.android.music.settings2.model.b.AbstractC0601b)) {
                                    throw new p020ai.n();
                                }
                                U.E.f(LazyColumn, null, new H0.h(-1119669443, new C2232l2((com.apple.android.music.settings2.model.b.AbstractC0601b) bVar, eVar5, e10), true), 3);
                            }
                        }
                        H0.h hVar10 = hVar6;
                        if (hVar10 != null) {
                            U.E.f(LazyColumn, null, new H0.h(-1328289703, new C2239m2(hVar10, 0), true), 3);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar7);
                objA = lVar7;
            }
            c6994qI.Y(false);
            C2403c.a(iVarK4, lA4, t0J4, null, null, null, false, null, (p308oi.l) objA, c6994qI, 0, 504);
            c6994q = c6994qI;
            p506z0.F.a(Rb.n.f17007b.b(c5525wM4), H0.i.c(-223576719, true, new C2246n2(list3), c6994q), c6994q, 56);
            hVar7 = hVar6;
            list4 = list3;
            eVar4 = eVar3;
            f12 = f11;
            hVar8 = hVar5;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final O0.i iVar4 = iVar2;
            s0A0.f85921d = new p308oi.p() { // from class: Sb.d2
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar9 = hVar7;
                    C2253o2.a(items, preferencesManager, iVar4, eVar4, str, f12, list4, hVar8, hVar9, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
