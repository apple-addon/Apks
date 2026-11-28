package p573c2;

import java.util.ArrayList;
import p439V1.C7020b;
import p439V1.C7022d;
import p439V1.C7025g;

/* JADX INFO: renamed from: c2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10108b {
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
    /* JADX INFO: renamed from: a */
    public static void m14500a(C10112f c10112f, C7022d c7022d, ArrayList<C10111e> arrayList, int i10) {
        int i11;
        C10109c[] c10109cArr;
        int i12;
        int i13;
        float f10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        C10110d[] c10110dArr;
        int i14;
        C10109c[] c10109cArr2;
        C10111e c10111e;
        C7022d c7022d2;
        C7025g c7025g;
        C10110d c10110d;
        C7025g c7025g2;
        int i15;
        C10110d c10110d2;
        C7025g c7025g3;
        C10111e c10111e2;
        int i16;
        C10110d[] c10110dArr2;
        int i17;
        C10110d c10110d3;
        C10110d c10110d4;
        C7025g c7025g4;
        C10110d c10110d5;
        C7025g c7025g5;
        int size;
        ArrayList<C10111e> arrayList2;
        float f11;
        C7025g c7025g6;
        C7025g c7025g7;
        C7025g c7025g8;
        C7025g c7025g9;
        C7020b c7020bM9511l;
        float f12;
        boolean z14;
        C10110d c10110d6;
        C10111e c10111e3;
        int i18;
        int i19;
        int i20;
        C10111e c10111e4;
        float f13;
        C10112f c10112f2 = c10112f;
        if (i10 == 0) {
            i11 = c10112f2.f37044E0;
            c10109cArr = c10112f2.f37047H0;
            i12 = 0;
        } else {
            i11 = c10112f2.f37045F0;
            c10109cArr = c10112f2.f37046G0;
            i12 = 2;
        }
        int i21 = i11;
        C10109c[] c10109cArr3 = c10109cArr;
        int i22 = 0;
        while (i22 < i21) {
            C10109c c10109c = c10109cArr3[i22];
            boolean z15 = c10109c.f36956q;
            C10111e c10111e5 = c10109c.f36940a;
            int i23 = 8;
            if (z15) {
                i13 = i22;
                f10 = 0.0f;
            } else {
                int i24 = c10109c.f36951l;
                int i25 = i24 * 2;
                C10111e c10111e6 = c10111e5;
                C10111e c10111e7 = c10111e6;
                boolean z16 = false;
                f10 = 0.0f;
                while (!z16) {
                    c10109c.f36948i++;
                    c10111e6.f37025q0[i24] = null;
                    c10111e6.f37023p0[i24] = null;
                    int i26 = c10111e6.f37011j0;
                    C10110d[] c10110dArr3 = c10111e6.f36984S;
                    if (i26 != i23) {
                        c10111e6.m14546o(i24);
                        C10111e.b bVar = C10111e.b.MATCH_CONSTRAINT;
                        c10110dArr3[i25].m14505e();
                        int i27 = i25 + 1;
                        c10110dArr3[i27].m14505e();
                        c10110dArr3[i25].m14505e();
                        c10110dArr3[i27].m14505e();
                        if (c10109c.f36941b == null) {
                            c10109c.f36941b = c10111e6;
                        }
                        c10109c.f36943d = c10111e6;
                        C10111e.b bVar2 = c10111e6.f36987V[i24];
                        if (bVar2 == bVar) {
                            i19 = i22;
                            int i28 = c10111e6.f37032u[i24];
                            i20 = i24;
                            if (i28 == 0 || i28 == 3 || i28 == 2) {
                                c10109c.f36949j++;
                                float f14 = c10111e6.f37021o0[i20];
                                if (f14 > 0.0f) {
                                    f13 = f14;
                                    c10109c.f36950k += f13;
                                } else {
                                    f13 = f14;
                                }
                                if (c10111e6.f37011j0 != 8 && bVar2 == bVar && (i28 == 0 || i28 == 3)) {
                                    if (f13 < 0.0f) {
                                        c10109c.f36953n = true;
                                    } else {
                                        c10109c.f36954o = true;
                                    }
                                    if (c10109c.f36947h == null) {
                                        c10109c.f36947h = new ArrayList<>();
                                    }
                                    c10109c.f36947h.add(c10111e6);
                                }
                                if (c10109c.f36945f == null) {
                                    c10109c.f36945f = c10111e6;
                                }
                                C10111e c10111e8 = c10109c.f36946g;
                                if (c10111e8 != null) {
                                    c10111e8.f37023p0[i20] = c10111e6;
                                }
                                c10109c.f36946g = c10111e6;
                            }
                            if (i20 == 0) {
                                if (c10111e6.f37028s == 0 && c10111e6.f37034v == 0) {
                                    int i29 = c10111e6.f37035w;
                                }
                            } else if (c10111e6.f37030t == 0 && c10111e6.f37037y == 0) {
                                int i30 = c10111e6.f37038z;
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
                    if (c10111e7 != c10111e6) {
                        c10111e7.f37025q0[i20] = c10111e6;
                    }
                    C10110d c10110d7 = c10110dArr3[i25 + 1].f36962f;
                    if (c10110d7 != null) {
                        c10111e4 = c10110d7.f36960d;
                        C10110d c10110d8 = c10111e4.f36984S[i25].f36962f;
                        if (c10110d8 == null || c10110d8.f36960d != c10111e6) {
                            c10111e4 = null;
                        }
                    } else {
                        c10111e4 = null;
                    }
                    if (c10111e4 == null) {
                        c10111e4 = c10111e6;
                        z16 = true;
                    }
                    c10111e7 = c10111e6;
                    i24 = i20;
                    i25 = i25;
                    i23 = 8;
                    c10111e6 = c10111e4;
                    i22 = i19;
                }
                i13 = i22;
                int i31 = i24;
                int i32 = i25;
                C10111e c10111e9 = c10109c.f36941b;
                if (c10111e9 != null) {
                    c10111e9.f36984S[i32].m14505e();
                }
                C10111e c10111e10 = c10109c.f36943d;
                if (c10111e10 != null) {
                    c10111e10.f36984S[i32 + 1].m14505e();
                }
                c10109c.f36942c = c10111e6;
                if (i31 == 0 && c10109c.f36952m) {
                    c10109c.f36944e = c10111e6;
                } else {
                    c10109c.f36944e = c10111e5;
                }
                c10109c.f36955p = c10109c.f36954o && c10109c.f36953n;
            }
            c10109c.f36956q = true;
            if (arrayList == 0 || arrayList.contains(c10111e5)) {
                C10111e c10111e11 = c10109c.f36942c;
                C10111e c10111e12 = c10109c.f36941b;
                C10111e c10111e13 = c10109c.f36943d;
                C10111e c10111e14 = c10109c.f36944e;
                float f15 = c10109c.f36950k;
                boolean z17 = c10112f2.f36987V[i10] == C10111e.b.WRAP_CONTENT;
                if (i10 == 0) {
                    int i33 = c10111e14.f37017m0;
                    boolean z18 = i33 == 0;
                    boolean z19 = i33 == 1;
                    z10 = i33 == 2;
                    z12 = z19;
                    z11 = z18;
                    z13 = false;
                } else {
                    int i34 = c10111e14.f37019n0;
                    boolean z20 = i34 == 0;
                    boolean z21 = i34 == 1;
                    z10 = i34 == 2;
                    z11 = z20;
                    z12 = z21;
                    z13 = false;
                }
                while (true) {
                    c10110dArr = c10112f2.f36984S;
                    if (z13) {
                        break;
                    }
                    C10110d c10110d9 = c10111e5.f36984S[i12];
                    int i35 = z10 ? 1 : 4;
                    int iM14505e = c10110d9.m14505e();
                    boolean z22 = z10;
                    C10111e.b bVar3 = c10111e5.f36987V[i10];
                    boolean z23 = z13;
                    C10111e.b bVar4 = C10111e.b.MATCH_CONSTRAINT;
                    boolean z24 = bVar3 == bVar4 && c10111e5.f37032u[i10] == 0;
                    C10110d c10110d10 = c10110d9.f36962f;
                    if (c10110d10 != null && c10111e5 != c10111e5) {
                        iM14505e = c10110d10.m14505e() + iM14505e;
                    }
                    int i36 = iM14505e;
                    if (z22 && c10111e5 != c10111e5 && c10111e5 != c10111e12) {
                        i35 = 8;
                    }
                    C10110d c10110d11 = c10110d9.f36962f;
                    if (c10110d11 != null) {
                        if (c10111e5 == c10111e12) {
                            c7022d.m9505f(c10110d9.f36965i, c10110d11.f36965i, i36, 6);
                        } else {
                            c7022d.m9505f(c10110d9.f36965i, c10110d11.f36965i, i36, 8);
                        }
                        if (z24 && !z22) {
                            i35 = 5;
                        }
                        c7022d.m9504e(c10110d9.f36965i, c10110d9.f36962f.f36965i, i36, (c10111e5 == c10111e12 && z22 && c10111e5.f36986U[i10]) ? 5 : i35);
                    } else {
                        i21 = i21;
                        c10109cArr3 = c10109cArr3;
                    }
                    C10110d[] c10110dArr4 = c10111e5.f36984S;
                    if (z17) {
                        if (c10111e5.f37011j0 == 8 || c10111e5.f36987V[i10] != bVar4) {
                            i18 = 0;
                        } else {
                            i18 = 0;
                            c7022d.m9505f(c10110dArr4[i12 + 1].f36965i, c10110dArr4[i12].f36965i, 0, 5);
                        }
                        c7022d.m9505f(c10110dArr4[i12].f36965i, c10110dArr[i12].f36965i, i18, 8);
                    }
                    C10110d c10110d12 = c10110dArr4[i12 + 1].f36962f;
                    if (c10110d12 != null) {
                        c10111e3 = c10110d12.f36960d;
                        C10110d c10110d13 = c10111e3.f36984S[i12].f36962f;
                        if (c10110d13 == null || c10110d13.f36960d != c10111e5) {
                            c10111e3 = null;
                        }
                    } else {
                        c10111e3 = null;
                    }
                    if (c10111e3 != null) {
                        c10111e5 = c10111e3;
                        z13 = z23;
                    } else {
                        z13 = true;
                    }
                    i21 = i21;
                    z10 = z22;
                    c10109cArr3 = c10109cArr3;
                }
                boolean z25 = z10;
                i14 = i21;
                c10109cArr2 = c10109cArr3;
                if (c10111e13 != null) {
                    int i37 = i12 + 1;
                    if (c10111e11.f36984S[i37].f36962f != null) {
                        C10110d c10110d14 = c10111e13.f36984S[i37];
                        if (c10111e13.f36987V[i10] == C10111e.b.MATCH_CONSTRAINT && c10111e13.f37032u[i10] == 0 && !z25) {
                            C10110d c10110d15 = c10110d14.f36962f;
                            if (c10110d15.f36960d == c10112f2) {
                                c7022d.m9504e(c10110d14.f36965i, c10110d15.f36965i, -c10110d14.m14505e(), 5);
                            } else if (z25) {
                                c10110d6 = c10110d14.f36962f;
                                if (c10110d6.f36960d == c10112f2) {
                                    c7022d.m9504e(c10110d14.f36965i, c10110d6.f36965i, -c10110d14.m14505e(), 4);
                                }
                            }
                        } else if (z25) {
                            c10110d6 = c10110d14.f36962f;
                            if (c10110d6.f36960d == c10112f2) {
                                c7022d.m9504e(c10110d14.f36965i, c10110d6.f36965i, -c10110d14.m14505e(), 4);
                            }
                        }
                        c7022d.m9506g(c10110d14.f36965i, c10111e11.f36984S[i37].f36962f.f36965i, -c10110d14.m14505e(), 6);
                    }
                }
                if (z17 != 0) {
                    int i38 = i12 + 1;
                    C7025g c7025g10 = c10110dArr[i38].f36965i;
                    C10110d c10110d16 = c10111e11.f36984S[i38];
                    c7022d.m9505f(c7025g10, c10110d16.f36965i, c10110d16.m14505e(), 8);
                }
                ArrayList<C10111e> arrayList3 = c10109c.f36947h;
                if (arrayList3 != null && (size = arrayList3.size()) > 1) {
                    if (c10109c.f36953n && !c10109c.f36955p) {
                        f15 = c10109c.f36949j;
                    }
                    C10111e c10111e15 = null;
                    float f16 = f10;
                    int i39 = 0;
                    while (i39 < size) {
                        C10111e c10111e16 = arrayList3.get(i39);
                        float f17 = c10111e16.f37021o0[i10];
                        C10110d[] c10110dArr5 = c10111e16.f36984S;
                        if (f17 >= f10) {
                            arrayList2 = arrayList3;
                            if (f17 == f10) {
                                z14 = false;
                                c7022d.m9504e(c10110dArr5[i12 + 1].f36965i, c10110dArr5[i12].f36965i, 0, 8);
                                size = size;
                                i39 = i39;
                                f11 = f10;
                            } else {
                                if (c10111e15 != null) {
                                    C10110d[] c10110dArr6 = c10111e15.f36984S;
                                    c7025g6 = c10110dArr6[i12].f36965i;
                                    int i40 = i12 + 1;
                                    c7025g7 = c10110dArr6[i40].f36965i;
                                    c7025g8 = c10110dArr5[i12].f36965i;
                                    c7025g9 = c10110dArr5[i40].f36965i;
                                    c7020bM9511l = c7022d.m9511l();
                                    f12 = f10;
                                    c7020bM9511l.f23627b = f12;
                                    f11 = f12;
                                    if (f15 != f12 || f16 == f17) {
                                        c7020bM9511l.f23629d.mo9488j(c7025g6, 1.0f);
                                        c7020bM9511l.f23629d.mo9488j(c7025g7, -1.0f);
                                        c7020bM9511l.f23629d.mo9488j(c7025g9, 1.0f);
                                        c7020bM9511l.f23629d.mo9488j(c7025g8, -1.0f);
                                    } else if (f16 == f11) {
                                        c7020bM9511l.f23629d.mo9488j(c7025g6, 1.0f);
                                        c7020bM9511l.f23629d.mo9488j(c7025g7, -1.0f);
                                    } else if (f17 == f10) {
                                        c7020bM9511l.f23629d.mo9488j(c7025g8, 1.0f);
                                        c7020bM9511l.f23629d.mo9488j(c7025g9, -1.0f);
                                    } else {
                                        float f18 = (f16 / f15) / (f17 / f15);
                                        c7020bM9511l.f23629d.mo9488j(c7025g6, 1.0f);
                                        c7020bM9511l.f23629d.mo9488j(c7025g7, -1.0f);
                                        c7020bM9511l.f23629d.mo9488j(c7025g9, f18);
                                        c7020bM9511l.f23629d.mo9488j(c7025g8, -f18);
                                    }
                                    c7022d.m9502c(c7020bM9511l);
                                } else {
                                    f11 = f10;
                                    f17 = f17;
                                }
                                f16 = f17;
                                c10111e15 = c10111e16;
                            }
                        } else {
                            if (c10109c.f36955p) {
                                arrayList2 = arrayList3;
                                z14 = false;
                                c7022d.m9504e(c10110dArr5[i12 + 1].f36965i, c10110dArr5[i12].f36965i, 0, 4);
                            } else {
                                f17 = 1.0f;
                                arrayList2 = arrayList3;
                                if (f17 == f10) {
                                    z14 = false;
                                    c7022d.m9504e(c10110dArr5[i12 + 1].f36965i, c10110dArr5[i12].f36965i, 0, 8);
                                } else {
                                    if (c10111e15 != null) {
                                        C10110d[] c10110dArr7 = c10111e15.f36984S;
                                        c7025g6 = c10110dArr7[i12].f36965i;
                                        int i41 = i12 + 1;
                                        c7025g7 = c10110dArr7[i41].f36965i;
                                        c7025g8 = c10110dArr5[i12].f36965i;
                                        c7025g9 = c10110dArr5[i41].f36965i;
                                        c7020bM9511l = c7022d.m9511l();
                                        f12 = f10;
                                        c7020bM9511l.f23627b = f12;
                                        f11 = f12;
                                        if (f15 != f12) {
                                            c7020bM9511l.f23629d.mo9488j(c7025g6, 1.0f);
                                            c7020bM9511l.f23629d.mo9488j(c7025g7, -1.0f);
                                            c7020bM9511l.f23629d.mo9488j(c7025g9, 1.0f);
                                            c7020bM9511l.f23629d.mo9488j(c7025g8, -1.0f);
                                        } else {
                                            c7020bM9511l.f23629d.mo9488j(c7025g6, 1.0f);
                                            c7020bM9511l.f23629d.mo9488j(c7025g7, -1.0f);
                                            c7020bM9511l.f23629d.mo9488j(c7025g9, 1.0f);
                                            c7020bM9511l.f23629d.mo9488j(c7025g8, -1.0f);
                                        }
                                        c7022d.m9502c(c7020bM9511l);
                                    } else {
                                        f11 = f10;
                                        f17 = f17;
                                    }
                                    f16 = f17;
                                    c10111e15 = c10111e16;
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
                if (c10111e12 == null || !(c10111e12 == c10111e13 || z25)) {
                    c10111e = c10111e13;
                    if (!z11 || c10111e12 == null) {
                        if (z12 && c10111e12 != null) {
                            int i42 = c10109c.f36949j;
                            boolean z26 = i42 > 0 && c10109c.f36948i == i42;
                            C10111e c10111e17 = c10111e12;
                            C10111e c10111e18 = c10111e17;
                            while (c10111e17 != null) {
                                C10111e c10111e19 = c10111e17.f37025q0[i10];
                                while (c10111e19 != null && c10111e19.f37011j0 == 8) {
                                    c10111e19 = c10111e19.f37025q0[i10];
                                }
                                if (c10111e17 != c10111e12 && c10111e17 != c10111e && c10111e19 != null) {
                                    if (c10111e19 == c10111e) {
                                        c10111e19 = null;
                                    }
                                    C10110d[] c10110dArr8 = c10111e17.f36984S;
                                    C10110d c10110d17 = c10110dArr8[i12];
                                    C7025g c7025g11 = c10110d17.f36965i;
                                    int i43 = i12 + 1;
                                    C7025g c7025g12 = c10111e18.f36984S[i43].f36965i;
                                    int iM14505e2 = c10110d17.m14505e();
                                    int iM14505e3 = c10110dArr8[i43].m14505e();
                                    if (c10111e19 != null) {
                                        c10110d = c10111e19.f36984S[i12];
                                        c7025g2 = c10110d.f36965i;
                                        C10110d c10110d18 = c10110d.f36962f;
                                        c7025g = c10110d18 != null ? c10110d18.f36965i : null;
                                    } else {
                                        C10110d c10110d19 = c10111e.f36984S[i12];
                                        C7025g c7025g13 = c10110d19 != null ? c10110d19.f36965i : null;
                                        c7025g = c10110dArr8[i43].f36965i;
                                        c10110d = c10110d19;
                                        c7025g2 = c7025g13;
                                    }
                                    if (c10110d != null) {
                                        iM14505e3 += c10110d.m14505e();
                                    }
                                    int iM14505e4 = c10111e18.f36984S[i43].m14505e() + iM14505e2;
                                    C7025g c7025g14 = c7025g2;
                                    int i44 = iM14505e3;
                                    C7025g c7025g15 = c7025g;
                                    int i45 = z26 ? 8 : 4;
                                    if (c7025g11 != null && c7025g12 != null && c7025g14 != null && c7025g15 != null) {
                                        c7022d.m9501b(c7025g11, c7025g12, iM14505e4, 0.5f, c7025g14, c7025g15, i44, i45);
                                    }
                                    c10111e19 = c10111e19;
                                }
                                if (c10111e17.f37011j0 != 8) {
                                    c10111e18 = c10111e17;
                                }
                                c10111e17 = c10111e19;
                            }
                            C10110d c10110d20 = c10111e12.f36984S[i12];
                            C10110d c10110d21 = c10111e5.f36984S[i12].f36962f;
                            int i46 = i12 + 1;
                            C10110d c10110d22 = c10111e.f36984S[i46];
                            C10110d c10110d23 = c10111e11.f36984S[i46].f36962f;
                            if (c10110d21 == null) {
                                c7022d2 = c7022d;
                            } else {
                                if (c10111e12 != c10111e) {
                                    c7022d.m9504e(c10110d20.f36965i, c10110d21.f36965i, c10110d20.m14505e(), 5);
                                } else if (c10110d23 != null) {
                                    c7022d2 = c7022d;
                                    c7022d2.m9501b(c10110d20.f36965i, c10110d21.f36965i, c10110d20.m14505e(), 0.5f, c10110d22.f36965i, c10110d23.f36965i, c10110d22.m14505e(), 5);
                                }
                                c7022d2 = c7022d;
                            }
                            if (c10110d23 != null && c10111e12 != c10111e) {
                                c7022d2.m9504e(c10110d22.f36965i, c10110d23.f36965i, -c10110d22.m14505e(), 5);
                            }
                        }
                        if ((z11 || z12) && c10111e12 != null && c10111e12 != c10111e) {
                            c10110dArr2 = c10111e12.f36984S;
                            C10110d c10110d24 = c10110dArr2[i12];
                            if (c10111e == null) {
                                c10111e = c10111e12;
                            }
                            i17 = i12 + 1;
                            C10110d[] c10110dArr9 = c10111e.f36984S;
                            c10110d3 = c10110dArr9[i17];
                            c10110d4 = c10110d24.f36962f;
                            if (c10110d4 != null) {
                                c7025g4 = c10110d4.f36965i;
                            } else {
                                c7025g4 = null;
                            }
                            c10110d5 = c10110d3.f36962f;
                            if (c10110d5 != null) {
                                c7025g5 = c10110d5.f36965i;
                            } else {
                                c7025g5 = null;
                            }
                            if (c10111e11 != c10111e) {
                                C10110d c10110d25 = c10111e11.f36984S[i17].f36962f;
                                c7025g5 = c10110d25 != null ? c10110d25.f36965i : null;
                            }
                            if (c10111e12 == c10111e) {
                                c10110d3 = c10110dArr2[i17];
                            }
                            if (c7025g4 == null && c7025g5 != null) {
                                c7022d2.m9501b(c10110d24.f36965i, c7025g4, c10110d24.m14505e(), 0.5f, c7025g5, c10110d3.f36965i, c10110dArr9[i17].m14505e(), 5);
                            }
                        }
                    } else {
                        int i47 = c10109c.f36949j;
                        boolean z27 = i47 > 0 && c10109c.f36948i == i47;
                        C10111e c10111e20 = c10111e12;
                        C10111e c10111e21 = c10111e20;
                        while (c10111e20 != null) {
                            C10111e c10111e22 = c10111e20.f37025q0[i10];
                            while (true) {
                                if (c10111e22 == null) {
                                    i15 = 8;
                                    break;
                                }
                                i15 = 8;
                                if (c10111e22.f37011j0 != 8) {
                                    break;
                                } else {
                                    c10111e22 = c10111e22.f37025q0[i10];
                                }
                            }
                            if (c10111e22 != null || c10111e20 == c10111e) {
                                C10110d[] c10110dArr10 = c10111e20.f36984S;
                                C10110d c10110d26 = c10110dArr10[i12];
                                C7025g c7025g16 = c10110d26.f36965i;
                                C10110d c10110d27 = c10110d26.f36962f;
                                C7025g c7025g17 = c10110d27 != null ? c10110d27.f36965i : null;
                                if (c10111e21 != c10111e20) {
                                    c7025g17 = c10111e21.f36984S[i12 + 1].f36965i;
                                } else if (c10111e20 == c10111e12) {
                                    C10110d c10110d28 = c10111e5.f36984S[i12].f36962f;
                                    c7025g17 = c10110d28 != null ? c10110d28.f36965i : null;
                                }
                                int iM14505e5 = c10110d26.m14505e();
                                int i48 = i12 + 1;
                                int iM14505e6 = c10110dArr10[i48].m14505e();
                                if (c10111e22 != null) {
                                    c10110d2 = c10111e22.f36984S[i12];
                                    c7025g3 = c10110d2.f36965i;
                                } else {
                                    c10110d2 = c10111e11.f36984S[i48].f36962f;
                                    c7025g3 = c10110d2 != null ? c10110d2.f36965i : null;
                                }
                                C7025g c7025g18 = c10110dArr10[i48].f36965i;
                                if (c10110d2 != null) {
                                    iM14505e6 += c10110d2.m14505e();
                                }
                                int iM14505e7 = c10111e21.f36984S[i48].m14505e() + iM14505e5;
                                if (c7025g16 == null || c7025g17 == null || c7025g3 == null || c7025g18 == null) {
                                    c10111e2 = c10111e5;
                                    i16 = 8;
                                } else {
                                    if (c10111e20 == c10111e12) {
                                        iM14505e7 = c10111e12.f36984S[i12].m14505e();
                                    }
                                    if (c10111e20 == c10111e) {
                                        iM14505e6 = c10111e.f36984S[i48].m14505e();
                                    }
                                    c10111e2 = c10111e5;
                                    i16 = 8;
                                    c7022d.m9501b(c7025g16, c7025g17, iM14505e7, 0.5f, c7025g3, c7025g18, iM14505e6, z27 ? 8 : 5);
                                }
                            } else {
                                c10111e2 = c10111e5;
                                i16 = i15;
                            }
                            if (c10111e20.f37011j0 != i16) {
                                c10111e21 = c10111e20;
                            }
                            c10111e20 = c10111e22;
                            c10111e21 = c10111e21;
                            c10111e5 = c10111e2;
                        }
                    }
                } else {
                    C10110d c10110d29 = c10111e5.f36984S[i12];
                    int i49 = i12 + 1;
                    C10110d c10110d30 = c10111e11.f36984S[i49];
                    C10110d c10110d31 = c10110d29.f36962f;
                    C7025g c7025g19 = c10110d31 != null ? c10110d31.f36965i : null;
                    C10110d c10110d32 = c10110d30.f36962f;
                    C7025g c7025g20 = c10110d32 != null ? c10110d32.f36965i : null;
                    C10110d c10110d33 = c10111e12.f36984S[i12];
                    if (c10111e13 != null) {
                        c10110d30 = c10111e13.f36984S[i49];
                    }
                    if (c7025g19 == null || c7025g20 == null) {
                        c10111e = c10111e13;
                    } else {
                        float f19 = i10 == 0 ? c10111e14.f37005g0 : c10111e14.f37007h0;
                        int iM14505e8 = c10110d33.m14505e();
                        int iM14505e9 = c10110d30.m14505e();
                        C7025g c7025g21 = c10110d33.f36965i;
                        C7025g c7025g22 = c10110d30.f36965i;
                        C7025g c7025g23 = c7025g19;
                        c10111e = c10111e13;
                        c7022d.m9501b(c7025g21, c7025g23, iM14505e8, f19, c7025g20, c7025g22, iM14505e9, 7);
                    }
                }
                c7022d2 = c7022d;
                if (z11) {
                    c10110dArr2 = c10111e12.f36984S;
                    C10110d c10110d210 = c10110dArr2[i12];
                    if (c10111e == null) {
                        c10111e = c10111e12;
                    }
                    i17 = i12 + 1;
                    C10110d[] c10110dArr11 = c10111e.f36984S;
                    c10110d3 = c10110dArr11[i17];
                    c10110d4 = c10110d210.f36962f;
                    if (c10110d4 != null) {
                        c7025g4 = c10110d4.f36965i;
                    } else {
                        c7025g4 = null;
                    }
                    c10110d5 = c10110d3.f36962f;
                    if (c10110d5 != null) {
                        c7025g5 = c10110d5.f36965i;
                    } else {
                        c7025g5 = null;
                    }
                    if (c10111e11 != c10111e) {
                        C10110d c10110d211 = c10111e11.f36984S[i17].f36962f;
                        c7025g5 = c10110d211 != null ? c10110d211.f36965i : null;
                    }
                    if (c10111e12 == c10111e) {
                        c10110d3 = c10110dArr2[i17];
                    }
                    if (c7025g4 == null) {
                    }
                } else {
                    c10110dArr2 = c10111e12.f36984S;
                    C10110d c10110d212 = c10110dArr2[i12];
                    if (c10111e == null) {
                        c10111e = c10111e12;
                    }
                    i17 = i12 + 1;
                    C10110d[] c10110dArr12 = c10111e.f36984S;
                    c10110d3 = c10110dArr12[i17];
                    c10110d4 = c10110d212.f36962f;
                    if (c10110d4 != null) {
                        c7025g4 = c10110d4.f36965i;
                    } else {
                        c7025g4 = null;
                    }
                    c10110d5 = c10110d3.f36962f;
                    if (c10110d5 != null) {
                        c7025g5 = c10110d5.f36965i;
                    } else {
                        c7025g5 = null;
                    }
                    if (c10111e11 != c10111e) {
                        C10110d c10110d213 = c10111e11.f36984S[i17].f36962f;
                        c7025g5 = c10110d213 != null ? c10110d213.f36965i : null;
                    }
                    if (c10111e12 == c10111e) {
                        c10110d3 = c10110dArr2[i17];
                    }
                    if (c7025g4 == null) {
                    }
                }
            } else {
                i14 = i21;
                c10109cArr2 = c10109cArr3;
            }
            i22 = i13 + 1;
            c10112f2 = c10112f;
            i21 = i14;
            c10109cArr3 = c10109cArr2;
        }
    }
}
