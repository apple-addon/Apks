package p048c2;

import V1.d;
import V1.g;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:189:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:206:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:208:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:210:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:212:0x0319  */
    /* JADX WARN: Code duplicated, block: B:234:0x0383  */
    /* JADX WARN: Code duplicated, block: B:236:0x039d  */
    /* JADX WARN: Code duplicated, block: B:238:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:242:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:253:0x0431  */
    /* JADX WARN: Code duplicated, block: B:409:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:412:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:413:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:416:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:417:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:419:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:421:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:424:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:426:0x06d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:436:0x06f4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:74:0x0115  */
    public static void a(f fVar, d dVar, ArrayList<e> arrayList, int i10) {
        int i11;
        c[] cVarArr;
        int i12;
        int i13;
        float f10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        d[] dVarArr;
        int i14;
        c[] cVarArr2;
        e eVar;
        d dVar2;
        g gVar;
        d dVar3;
        g gVar2;
        int i15;
        d dVar4;
        g gVar3;
        e eVar2;
        int i16;
        d[] dVarArr2;
        int i17;
        d dVar5;
        d dVar6;
        g gVar4;
        d dVar7;
        g gVar5;
        int size;
        ArrayList<e> arrayList2;
        float f11;
        g gVar6;
        g gVar7;
        g gVar8;
        g gVar9;
        V1.b bVarL;
        float f12;
        boolean z14;
        d dVar8;
        e eVar3;
        int i18;
        int i19;
        int i20;
        e eVar4;
        float f13;
        f fVar2 = fVar;
        if (i10 == 0) {
            i11 = fVar2.f36477E0;
            cVarArr = fVar2.f36480H0;
            i12 = 0;
        } else {
            i11 = fVar2.f36478F0;
            cVarArr = fVar2.f36479G0;
            i12 = 2;
        }
        int i21 = i11;
        c[] cVarArr3 = cVarArr;
        int i22 = 0;
        while (i22 < i21) {
            c cVar = cVarArr3[i22];
            boolean z15 = cVar.f36391q;
            e eVar5 = cVar.f36376a;
            int i23 = 8;
            if (z15) {
                i13 = i22;
                f10 = 0.0f;
            } else {
                int i24 = cVar.l;
                int i25 = i24 * 2;
                e eVar6 = eVar5;
                e eVar7 = eVar6;
                boolean z16 = false;
                f10 = 0.0f;
                while (!z16) {
                    cVar.f36384i++;
                    eVar6.f36459q0[i24] = null;
                    eVar6.f36457p0[i24] = null;
                    int i26 = eVar6.f36446j0;
                    d[] dVarArr3 = eVar6.f36419S;
                    if (i26 != i23) {
                        eVar6.o(i24);
                        e.b bVar = e.b.MATCH_CONSTRAINT;
                        dVarArr3[i25].e();
                        int i27 = i25 + 1;
                        dVarArr3[i27].e();
                        dVarArr3[i25].e();
                        dVarArr3[i27].e();
                        if (cVar.f36377b == null) {
                            cVar.f36377b = eVar6;
                        }
                        cVar.f36379d = eVar6;
                        e.b bVar2 = eVar6.f36422V[i24];
                        if (bVar2 == bVar) {
                            i19 = i22;
                            int i28 = eVar6.f36466u[i24];
                            i20 = i24;
                            if (i28 == 0 || i28 == 3 || i28 == 2) {
                                cVar.f36385j++;
                                float f14 = eVar6.f36455o0[i20];
                                if (f14 > 0.0f) {
                                    f13 = f14;
                                    cVar.f36386k += f13;
                                } else {
                                    f13 = f14;
                                }
                                if (eVar6.f36446j0 != 8 && bVar2 == bVar && (i28 == 0 || i28 == 3)) {
                                    if (f13 < 0.0f) {
                                        cVar.f36388n = true;
                                    } else {
                                        cVar.f36389o = true;
                                    }
                                    if (cVar.f36383h == null) {
                                        cVar.f36383h = new ArrayList<>();
                                    }
                                    cVar.f36383h.add(eVar6);
                                }
                                if (cVar.f36381f == null) {
                                    cVar.f36381f = eVar6;
                                }
                                e eVar8 = cVar.f36382g;
                                if (eVar8 != null) {
                                    eVar8.f36457p0[i20] = eVar6;
                                }
                                cVar.f36382g = eVar6;
                            }
                            if (i20 == 0) {
                                if (eVar6.f36462s == 0 && eVar6.f36468v == 0) {
                                    int i29 = eVar6.w;
                                }
                            } else if (eVar6.f36464t == 0 && eVar6.f36470y == 0) {
                                int i30 = eVar6.f36471z;
                            }
                        } else {
                            i19 = i22;
                            i20 = i24;
                            i25 = i25;
                        }
                    } else {
                        i19 = i22;
                        i20 = i24;
                        i25 = i25;
                    }
                    if (eVar7 != eVar6) {
                        eVar7.f36459q0[i20] = eVar6;
                    }
                    d dVar9 = dVarArr3[i25 + 1].f36397f;
                    if (dVar9 != null) {
                        eVar4 = dVar9.f36395d;
                        d dVar10 = eVar4.f36419S[i25].f36397f;
                        if (dVar10 == null || dVar10.f36395d != eVar6) {
                            eVar4 = null;
                        }
                    } else {
                        eVar4 = null;
                    }
                    if (eVar4 == null) {
                        eVar4 = eVar6;
                        z16 = true;
                    }
                    eVar7 = eVar6;
                    i24 = i20;
                    i25 = i25;
                    i23 = 8;
                    eVar6 = eVar4;
                    i22 = i19;
                }
                i13 = i22;
                int i31 = i24;
                int i32 = i25;
                e eVar9 = cVar.f36377b;
                if (eVar9 != null) {
                    eVar9.f36419S[i32].e();
                }
                e eVar10 = cVar.f36379d;
                if (eVar10 != null) {
                    eVar10.f36419S[i32 + 1].e();
                }
                cVar.f36378c = eVar6;
                if (i31 == 0 && cVar.f36387m) {
                    cVar.f36380e = eVar6;
                } else {
                    cVar.f36380e = eVar5;
                }
                cVar.f36390p = cVar.f36389o && cVar.f36388n;
            }
            cVar.f36391q = true;
            if (arrayList == 0 || arrayList.contains(eVar5)) {
                e eVar11 = cVar.f36378c;
                e eVar12 = cVar.f36377b;
                e eVar13 = cVar.f36379d;
                e eVar14 = cVar.f36380e;
                float f15 = cVar.f36386k;
                boolean z17 = fVar2.f36422V[i10] == e.b.WRAP_CONTENT;
                if (i10 == 0) {
                    int i33 = eVar14.f36451m0;
                    boolean z18 = i33 == 0;
                    boolean z19 = i33 == 1;
                    z10 = i33 == 2;
                    z12 = z19;
                    z11 = z18;
                    z13 = false;
                } else {
                    int i34 = eVar14.f36453n0;
                    boolean z20 = i34 == 0;
                    boolean z21 = i34 == 1;
                    z10 = i34 == 2;
                    z11 = z20;
                    z12 = z21;
                    z13 = false;
                }
                while (true) {
                    dVarArr = fVar2.f36419S;
                    if (z13) {
                        break;
                    }
                    d dVar11 = eVar5.f36419S[i12];
                    int i35 = z10 ? 1 : 4;
                    int iE = dVar11.e();
                    boolean z22 = z10;
                    e.b bVar3 = eVar5.f36422V[i10];
                    boolean z23 = z13;
                    e.b bVar4 = e.b.MATCH_CONSTRAINT;
                    boolean z24 = bVar3 == bVar4 && eVar5.f36466u[i10] == 0;
                    d dVar12 = dVar11.f36397f;
                    if (dVar12 != null && eVar5 != eVar5) {
                        iE = dVar12.e() + iE;
                    }
                    int i36 = iE;
                    if (z22 && eVar5 != eVar5 && eVar5 != eVar12) {
                        i35 = 8;
                    }
                    d dVar13 = dVar11.f36397f;
                    if (dVar13 != null) {
                        if (eVar5 == eVar12) {
                            dVar.f(dVar11.f36400i, dVar13.f36400i, i36, 6);
                        } else {
                            dVar.f(dVar11.f36400i, dVar13.f36400i, i36, 8);
                        }
                        if (z24 && !z22) {
                            i35 = 5;
                        }
                        dVar.e(dVar11.f36400i, dVar11.f36397f.f36400i, i36, (eVar5 == eVar12 && z22 && eVar5.f36421U[i10]) ? 5 : i35);
                    } else {
                        i21 = i21;
                        cVarArr3 = cVarArr3;
                    }
                    d[] dVarArr4 = eVar5.f36419S;
                    if (z17) {
                        if (eVar5.f36446j0 == 8 || eVar5.f36422V[i10] != bVar4) {
                            i18 = 0;
                        } else {
                            i18 = 0;
                            dVar.f(dVarArr4[i12 + 1].f36400i, dVarArr4[i12].f36400i, 0, 5);
                        }
                        dVar.f(dVarArr4[i12].f36400i, dVarArr[i12].f36400i, i18, 8);
                    }
                    d dVar14 = dVarArr4[i12 + 1].f36397f;
                    if (dVar14 != null) {
                        eVar3 = dVar14.f36395d;
                        d dVar15 = eVar3.f36419S[i12].f36397f;
                        if (dVar15 == null || dVar15.f36395d != eVar5) {
                            eVar3 = null;
                        }
                    } else {
                        eVar3 = null;
                    }
                    if (eVar3 != null) {
                        eVar5 = eVar3;
                        z13 = z23;
                    } else {
                        z13 = true;
                    }
                    i21 = i21;
                    z10 = z22;
                    cVarArr3 = cVarArr3;
                }
                boolean z25 = z10;
                i14 = i21;
                cVarArr2 = cVarArr3;
                if (eVar13 != null) {
                    int i37 = i12 + 1;
                    if (eVar11.f36419S[i37].f36397f != null) {
                        d dVar16 = eVar13.f36419S[i37];
                        if (eVar13.f36422V[i10] == e.b.MATCH_CONSTRAINT && eVar13.f36466u[i10] == 0 && !z25) {
                            d dVar17 = dVar16.f36397f;
                            if (dVar17.f36395d == fVar2) {
                                dVar.e(dVar16.f36400i, dVar17.f36400i, -dVar16.e(), 5);
                            } else if (z25) {
                                dVar8 = dVar16.f36397f;
                                if (dVar8.f36395d == fVar2) {
                                    dVar.e(dVar16.f36400i, dVar8.f36400i, -dVar16.e(), 4);
                                }
                            }
                        } else if (z25) {
                            dVar8 = dVar16.f36397f;
                            if (dVar8.f36395d == fVar2) {
                                dVar.e(dVar16.f36400i, dVar8.f36400i, -dVar16.e(), 4);
                            }
                        }
                        dVar.g(dVar16.f36400i, eVar11.f36419S[i37].f36397f.f36400i, -dVar16.e(), 6);
                    }
                }
                if (z17 != 0) {
                    int i38 = i12 + 1;
                    g gVar10 = dVarArr[i38].f36400i;
                    d dVar18 = eVar11.f36419S[i38];
                    dVar.f(gVar10, dVar18.f36400i, dVar18.e(), 8);
                }
                ArrayList<e> arrayList3 = cVar.f36383h;
                if (arrayList3 != null && (size = arrayList3.size()) > 1) {
                    if (cVar.f36388n && !cVar.f36390p) {
                        f15 = cVar.f36385j;
                    }
                    e eVar15 = null;
                    float f16 = f10;
                    int i39 = 0;
                    while (i39 < size) {
                        e eVar16 = arrayList3.get(i39);
                        float f17 = eVar16.f36455o0[i10];
                        d[] dVarArr5 = eVar16.f36419S;
                        if (f17 >= f10) {
                            arrayList2 = arrayList3;
                            if (f17 == f10) {
                                z14 = false;
                                dVar.e(dVarArr5[i12 + 1].f36400i, dVarArr5[i12].f36400i, 0, 8);
                                size = size;
                                i39 = i39;
                                f11 = f10;
                            } else {
                                if (eVar15 != null) {
                                    d[] dVarArr6 = eVar15.f36419S;
                                    gVar6 = dVarArr6[i12].f36400i;
                                    int i40 = i12 + 1;
                                    gVar7 = dVarArr6[i40].f36400i;
                                    gVar8 = dVarArr5[i12].f36400i;
                                    gVar9 = dVarArr5[i40].f36400i;
                                    bVarL = dVar.l();
                                    f12 = f10;
                                    bVarL.f23326b = f12;
                                    f11 = f12;
                                    if (f15 != f12 || f16 == f17) {
                                        bVarL.f23328d.j(gVar6, 1.0f);
                                        bVarL.f23328d.j(gVar7, -1.0f);
                                        bVarL.f23328d.j(gVar9, 1.0f);
                                        bVarL.f23328d.j(gVar8, -1.0f);
                                    } else if (f16 == f11) {
                                        bVarL.f23328d.j(gVar6, 1.0f);
                                        bVarL.f23328d.j(gVar7, -1.0f);
                                    } else if (f17 == f10) {
                                        bVarL.f23328d.j(gVar8, 1.0f);
                                        bVarL.f23328d.j(gVar9, -1.0f);
                                    } else {
                                        float f18 = (f16 / f15) / (f17 / f15);
                                        bVarL.f23328d.j(gVar6, 1.0f);
                                        bVarL.f23328d.j(gVar7, -1.0f);
                                        bVarL.f23328d.j(gVar9, f18);
                                        bVarL.f23328d.j(gVar8, -f18);
                                    }
                                    dVar.c(bVarL);
                                } else {
                                    f11 = f10;
                                    f17 = f17;
                                }
                                f16 = f17;
                                eVar15 = eVar16;
                            }
                        } else {
                            if (cVar.f36390p) {
                                arrayList2 = arrayList3;
                                z14 = false;
                                dVar.e(dVarArr5[i12 + 1].f36400i, dVarArr5[i12].f36400i, 0, 4);
                            } else {
                                f17 = 1.0f;
                                arrayList2 = arrayList3;
                                if (f17 == f10) {
                                    z14 = false;
                                    dVar.e(dVarArr5[i12 + 1].f36400i, dVarArr5[i12].f36400i, 0, 8);
                                } else {
                                    if (eVar15 != null) {
                                        d[] dVarArr7 = eVar15.f36419S;
                                        gVar6 = dVarArr7[i12].f36400i;
                                        int i41 = i12 + 1;
                                        gVar7 = dVarArr7[i41].f36400i;
                                        gVar8 = dVarArr5[i12].f36400i;
                                        gVar9 = dVarArr5[i41].f36400i;
                                        bVarL = dVar.l();
                                        f12 = f10;
                                        bVarL.f23326b = f12;
                                        f11 = f12;
                                        if (f15 != f12) {
                                            bVarL.f23328d.j(gVar6, 1.0f);
                                            bVarL.f23328d.j(gVar7, -1.0f);
                                            bVarL.f23328d.j(gVar9, 1.0f);
                                            bVarL.f23328d.j(gVar8, -1.0f);
                                        } else {
                                            bVarL.f23328d.j(gVar6, 1.0f);
                                            bVarL.f23328d.j(gVar7, -1.0f);
                                            bVarL.f23328d.j(gVar9, 1.0f);
                                            bVarL.f23328d.j(gVar8, -1.0f);
                                        }
                                        dVar.c(bVarL);
                                    } else {
                                        f11 = f10;
                                        f17 = f17;
                                    }
                                    f16 = f17;
                                    eVar15 = eVar16;
                                }
                            }
                            size = size;
                            i39 = i39;
                            f11 = f10;
                        }
                        i39++;
                        arrayList3 = arrayList2;
                        size = size;
                        f10 = f11;
                    }
                }
                if (eVar12 == null || !(eVar12 == eVar13 || z25)) {
                    eVar = eVar13;
                    if (!z11 || eVar12 == null) {
                        if (z12 && eVar12 != null) {
                            int i42 = cVar.f36385j;
                            boolean z26 = i42 > 0 && cVar.f36384i == i42;
                            e eVar17 = eVar12;
                            e eVar18 = eVar17;
                            while (eVar17 != null) {
                                e eVar19 = eVar17.f36459q0[i10];
                                while (eVar19 != null && eVar19.f36446j0 == 8) {
                                    eVar19 = eVar19.f36459q0[i10];
                                }
                                if (eVar17 != eVar12 && eVar17 != eVar && eVar19 != null) {
                                    if (eVar19 == eVar) {
                                        eVar19 = null;
                                    }
                                    d[] dVarArr8 = eVar17.f36419S;
                                    d dVar19 = dVarArr8[i12];
                                    g gVar11 = dVar19.f36400i;
                                    int i43 = i12 + 1;
                                    g gVar12 = eVar18.f36419S[i43].f36400i;
                                    int iE2 = dVar19.e();
                                    int iE3 = dVarArr8[i43].e();
                                    if (eVar19 != null) {
                                        dVar3 = eVar19.f36419S[i12];
                                        gVar2 = dVar3.f36400i;
                                        d dVar20 = dVar3.f36397f;
                                        gVar = dVar20 != null ? dVar20.f36400i : null;
                                    } else {
                                        d dVar21 = eVar.f36419S[i12];
                                        g gVar13 = dVar21 != null ? dVar21.f36400i : null;
                                        gVar = dVarArr8[i43].f36400i;
                                        dVar3 = dVar21;
                                        gVar2 = gVar13;
                                    }
                                    if (dVar3 != null) {
                                        iE3 += dVar3.e();
                                    }
                                    int iE4 = eVar18.f36419S[i43].e() + iE2;
                                    g gVar14 = gVar2;
                                    int i44 = iE3;
                                    g gVar15 = gVar;
                                    int i45 = z26 ? 8 : 4;
                                    if (gVar11 != null && gVar12 != null && gVar14 != null && gVar15 != null) {
                                        dVar.b(gVar11, gVar12, iE4, 0.5f, gVar14, gVar15, i44, i45);
                                    }
                                    eVar19 = eVar19;
                                }
                                if (eVar17.f36446j0 != 8) {
                                    eVar18 = eVar17;
                                }
                                eVar17 = eVar19;
                            }
                            d dVar22 = eVar12.f36419S[i12];
                            d dVar23 = eVar5.f36419S[i12].f36397f;
                            int i46 = i12 + 1;
                            d dVar24 = eVar.f36419S[i46];
                            d dVar25 = eVar11.f36419S[i46].f36397f;
                            if (dVar23 == null) {
                                dVar2 = dVar;
                            } else {
                                if (eVar12 != eVar) {
                                    dVar.e(dVar22.f36400i, dVar23.f36400i, dVar22.e(), 5);
                                } else if (dVar25 != null) {
                                    dVar2 = dVar;
                                    dVar2.b(dVar22.f36400i, dVar23.f36400i, dVar22.e(), 0.5f, dVar24.f36400i, dVar25.f36400i, dVar24.e(), 5);
                                }
                                dVar2 = dVar;
                            }
                            if (dVar25 != null && eVar12 != eVar) {
                                dVar2.e(dVar24.f36400i, dVar25.f36400i, -dVar24.e(), 5);
                            }
                        }
                        if ((z11 || z12) && eVar12 != null && eVar12 != eVar) {
                            dVarArr2 = eVar12.f36419S;
                            d dVar26 = dVarArr2[i12];
                            if (eVar == null) {
                                eVar = eVar12;
                            }
                            i17 = i12 + 1;
                            d[] dVarArr9 = eVar.f36419S;
                            dVar5 = dVarArr9[i17];
                            dVar6 = dVar26.f36397f;
                            if (dVar6 != null) {
                                gVar4 = dVar6.f36400i;
                            } else {
                                gVar4 = null;
                            }
                            dVar7 = dVar5.f36397f;
                            if (dVar7 != null) {
                                gVar5 = dVar7.f36400i;
                            } else {
                                gVar5 = null;
                            }
                            if (eVar11 != eVar) {
                                d dVar27 = eVar11.f36419S[i17].f36397f;
                                gVar5 = dVar27 != null ? dVar27.f36400i : null;
                            }
                            if (eVar12 == eVar) {
                                dVar5 = dVarArr2[i17];
                            }
                            if (gVar4 == null && gVar5 != null) {
                                dVar2.b(dVar26.f36400i, gVar4, dVar26.e(), 0.5f, gVar5, dVar5.f36400i, dVarArr9[i17].e(), 5);
                            }
                        }
                    } else {
                        int i47 = cVar.f36385j;
                        boolean z27 = i47 > 0 && cVar.f36384i == i47;
                        e eVar20 = eVar12;
                        e eVar21 = eVar20;
                        while (eVar20 != null) {
                            e eVar22 = eVar20.f36459q0[i10];
                            while (true) {
                                if (eVar22 == null) {
                                    i15 = 8;
                                    break;
                                }
                                i15 = 8;
                                if (eVar22.f36446j0 != 8) {
                                    break;
                                } else {
                                    eVar22 = eVar22.f36459q0[i10];
                                }
                            }
                            if (eVar22 != null || eVar20 == eVar) {
                                d[] dVarArr10 = eVar20.f36419S;
                                d dVar28 = dVarArr10[i12];
                                g gVar16 = dVar28.f36400i;
                                d dVar29 = dVar28.f36397f;
                                g gVar17 = dVar29 != null ? dVar29.f36400i : null;
                                if (eVar21 != eVar20) {
                                    gVar17 = eVar21.f36419S[i12 + 1].f36400i;
                                } else if (eVar20 == eVar12) {
                                    d dVar30 = eVar5.f36419S[i12].f36397f;
                                    gVar17 = dVar30 != null ? dVar30.f36400i : null;
                                }
                                int iE5 = dVar28.e();
                                int i48 = i12 + 1;
                                int iE6 = dVarArr10[i48].e();
                                if (eVar22 != null) {
                                    dVar4 = eVar22.f36419S[i12];
                                    gVar3 = dVar4.f36400i;
                                } else {
                                    dVar4 = eVar11.f36419S[i48].f36397f;
                                    gVar3 = dVar4 != null ? dVar4.f36400i : null;
                                }
                                g gVar18 = dVarArr10[i48].f36400i;
                                if (dVar4 != null) {
                                    iE6 += dVar4.e();
                                }
                                int iE7 = eVar21.f36419S[i48].e() + iE5;
                                if (gVar16 == null || gVar17 == null || gVar3 == null || gVar18 == null) {
                                    eVar2 = eVar5;
                                    i16 = 8;
                                } else {
                                    if (eVar20 == eVar12) {
                                        iE7 = eVar12.f36419S[i12].e();
                                    }
                                    if (eVar20 == eVar) {
                                        iE6 = eVar.f36419S[i48].e();
                                    }
                                    eVar2 = eVar5;
                                    i16 = 8;
                                    dVar.b(gVar16, gVar17, iE7, 0.5f, gVar3, gVar18, iE6, z27 ? 8 : 5);
                                }
                            } else {
                                eVar2 = eVar5;
                                i16 = i15;
                            }
                            if (eVar20.f36446j0 != i16) {
                                eVar21 = eVar20;
                            }
                            eVar20 = eVar22;
                            eVar21 = eVar21;
                            eVar5 = eVar2;
                        }
                    }
                } else {
                    d dVar31 = eVar5.f36419S[i12];
                    int i49 = i12 + 1;
                    d dVar32 = eVar11.f36419S[i49];
                    d dVar33 = dVar31.f36397f;
                    g gVar19 = dVar33 != null ? dVar33.f36400i : null;
                    d dVar34 = dVar32.f36397f;
                    g gVar20 = dVar34 != null ? dVar34.f36400i : null;
                    d dVar35 = eVar12.f36419S[i12];
                    if (eVar13 != null) {
                        dVar32 = eVar13.f36419S[i49];
                    }
                    if (gVar19 == null || gVar20 == null) {
                        eVar = eVar13;
                    } else {
                        float f19 = i10 == 0 ? eVar14.f36440g0 : eVar14.f36442h0;
                        int iE8 = dVar35.e();
                        int iE9 = dVar32.e();
                        g gVar21 = dVar35.f36400i;
                        g gVar22 = dVar32.f36400i;
                        g gVar23 = gVar19;
                        eVar = eVar13;
                        dVar.b(gVar21, gVar23, iE8, f19, gVar20, gVar22, iE9, 7);
                    }
                }
                dVar2 = dVar;
                if (z11) {
                    dVarArr2 = eVar12.f36419S;
                    d dVar210 = dVarArr2[i12];
                    if (eVar == null) {
                        eVar = eVar12;
                    }
                    i17 = i12 + 1;
                    d[] dVarArr11 = eVar.f36419S;
                    dVar5 = dVarArr11[i17];
                    dVar6 = dVar210.f36397f;
                    if (dVar6 != null) {
                        gVar4 = dVar6.f36400i;
                    } else {
                        gVar4 = null;
                    }
                    dVar7 = dVar5.f36397f;
                    if (dVar7 != null) {
                        gVar5 = dVar7.f36400i;
                    } else {
                        gVar5 = null;
                    }
                    if (eVar11 != eVar) {
                        d dVar211 = eVar11.f36419S[i17].f36397f;
                        gVar5 = dVar211 != null ? dVar211.f36400i : null;
                    }
                    if (eVar12 == eVar) {
                        dVar5 = dVarArr2[i17];
                    }
                    if (gVar4 == null) {
                    }
                } else {
                    dVarArr2 = eVar12.f36419S;
                    d dVar212 = dVarArr2[i12];
                    if (eVar == null) {
                        eVar = eVar12;
                    }
                    i17 = i12 + 1;
                    d[] dVarArr12 = eVar.f36419S;
                    dVar5 = dVarArr12[i17];
                    dVar6 = dVar212.f36397f;
                    if (dVar6 != null) {
                        gVar4 = dVar6.f36400i;
                    } else {
                        gVar4 = null;
                    }
                    dVar7 = dVar5.f36397f;
                    if (dVar7 != null) {
                        gVar5 = dVar7.f36400i;
                    } else {
                        gVar5 = null;
                    }
                    if (eVar11 != eVar) {
                        d dVar213 = eVar11.f36419S[i17].f36397f;
                        gVar5 = dVar213 != null ? dVar213.f36400i : null;
                    }
                    if (eVar12 == eVar) {
                        dVar5 = dVarArr2[i17];
                    }
                    if (gVar4 == null) {
                    }
                }
            } else {
                i14 = i21;
                cVarArr2 = cVarArr3;
            }
            i22 = i13 + 1;
            fVar2 = fVar;
            i21 = i14;
            cVarArr3 = cVarArr2;
        }
    }
}
