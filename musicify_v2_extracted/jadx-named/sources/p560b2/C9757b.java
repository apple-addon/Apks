package p560b2;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import p439V1.C7022d;
import p573c2.C10110d;
import p573c2.C10111e;
import p573c2.C10112f;
import p573c2.C10119m;

/* JADX INFO: renamed from: b2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9757b extends C10119m {

    /* JADX INFO: renamed from: I0 */
    public C10112f f35524I0;

    /* JADX INFO: renamed from: J0 */
    public C10111e[] f35525J0;

    /* JADX INFO: renamed from: L0 */
    public int f35527L0;

    /* JADX INFO: renamed from: M0 */
    public int f35528M0;

    /* JADX INFO: renamed from: N0 */
    public int f35529N0;

    /* JADX INFO: renamed from: O0 */
    public int f35530O0;

    /* JADX INFO: renamed from: P0 */
    public float f35531P0;

    /* JADX INFO: renamed from: Q0 */
    public float f35532Q0;

    /* JADX INFO: renamed from: R0 */
    public String f35533R0;

    /* JADX INFO: renamed from: S0 */
    public String f35534S0;

    /* JADX INFO: renamed from: T0 */
    public String f35535T0;

    /* JADX INFO: renamed from: U0 */
    public String f35536U0;

    /* JADX INFO: renamed from: V0 */
    public int f35537V0;

    /* JADX INFO: renamed from: W0 */
    public int f35538W0;

    /* JADX INFO: renamed from: X0 */
    public boolean[][] f35539X0;

    /* JADX INFO: renamed from: Z0 */
    public int[][] f35541Z0;

    /* JADX INFO: renamed from: a1 */
    public int f35542a1;

    /* JADX INFO: renamed from: b1 */
    public int[][] f35543b1;

    /* JADX INFO: renamed from: K0 */
    public boolean f35526K0 = false;

    /* JADX INFO: renamed from: Y0 */
    public final HashSet f35540Y0 = new HashSet();

    /* JADX INFO: renamed from: c1 */
    public int f35544c1 = 0;

    public C9757b() {
        int[][] iArrM14078k0;
        int[][] iArrM14078k1;
        boolean[][] zArr;
        this.f35538W0 = 0;
        m14079m0();
        int[][] iArr = this.f35541Z0;
        boolean z10 = iArr != null && iArr.length == this.f37112w0 && (zArr = this.f35539X0) != null && zArr.length == this.f35527L0 && zArr[0].length == this.f35529N0;
        if (!z10) {
            m14076i0();
        }
        if (z10) {
            for (int i10 = 0; i10 < this.f35539X0.length; i10++) {
                int i11 = 0;
                while (true) {
                    boolean[][] zArr2 = this.f35539X0;
                    if (i11 < zArr2[0].length) {
                        zArr2[i10][i11] = true;
                        i11++;
                    }
                }
            }
            for (int i12 = 0; i12 < this.f35541Z0.length; i12++) {
                int i13 = 0;
                while (true) {
                    int[][] iArr2 = this.f35541Z0;
                    if (i13 < iArr2[0].length) {
                        iArr2[i12][i13] = -1;
                        i13++;
                    }
                }
            }
        }
        this.f35538W0 = 0;
        String str = this.f35536U0;
        if (str != null && !str.trim().isEmpty() && (iArrM14078k1 = m14078k0(this.f35536U0, false)) != null) {
            m14074g0(iArrM14078k1);
        }
        String str2 = this.f35535T0;
        if (str2 == null || str2.trim().isEmpty() || (iArrM14078k0 = m14078k0(this.f35535T0, true)) == null) {
            return;
        }
        m14075h0(iArrM14078k0);
    }

    /* JADX INFO: renamed from: c0 */
    public static void m14067c0(C10111e c10111e) {
        c10111e.f37021o0[1] = -1.0f;
        c10111e.f36977L.m14510j();
        c10111e.f36979N.m14510j();
        c10111e.f36980O.m14510j();
    }

    /* JADX INFO: renamed from: l0 */
    public static float[] m14068l0(int i10, String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        float[] fArr = new float[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 < strArrSplit.length) {
                try {
                    fArr[i11] = Float.parseFloat(strArrSplit[i11]);
                } catch (Exception e10) {
                    System.err.println("Error parsing `" + strArrSplit[i11] + "`: " + e10.getMessage());
                    fArr[i11] = 1.0f;
                }
            } else {
                fArr[i11] = 1.0f;
            }
        }
        return fArr;
    }

    @Override // p573c2.C10119m
    /* JADX INFO: renamed from: a0 */
    public final void mo14069a0(int i10, int i11, int i12, int i13) {
        int[][] iArrM14078k0;
        this.f35524I0 = (C10112f) this.f36988W;
        if (this.f35527L0 >= 1 && this.f35529N0 >= 1) {
            this.f35538W0 = 0;
            String str = this.f35536U0;
            if (str != null && !str.trim().isEmpty() && (iArrM14078k0 = m14078k0(this.f35536U0, false)) != null) {
                m14074g0(iArrM14078k0);
            }
            String str2 = this.f35535T0;
            if (str2 != null && !str2.trim().isEmpty()) {
                this.f35543b1 = m14078k0(this.f35535T0, true);
            }
            int iMax = Math.max(this.f35527L0, this.f35529N0);
            C10111e[] c10111eArr = this.f35525J0;
            if (c10111eArr == null) {
                this.f35525J0 = new C10111e[iMax];
                int i14 = 0;
                while (true) {
                    C10111e[] c10111eArr2 = this.f35525J0;
                    if (i14 >= c10111eArr2.length) {
                        break;
                    }
                    C10111e c10111e = new C10111e();
                    C10111e.b[] bVarArr = c10111e.f36987V;
                    C10111e.b bVar = C10111e.b.MATCH_CONSTRAINT;
                    bVarArr[0] = bVar;
                    bVarArr[1] = bVar;
                    c10111e.f37012k = String.valueOf(c10111e.hashCode());
                    c10111eArr2[i14] = c10111e;
                    i14++;
                }
            } else if (iMax != c10111eArr.length) {
                C10111e[] c10111eArr3 = new C10111e[iMax];
                for (int i15 = 0; i15 < iMax; i15++) {
                    C10111e[] c10111eArr4 = this.f35525J0;
                    if (i15 < c10111eArr4.length) {
                        c10111eArr3[i15] = c10111eArr4[i15];
                    } else {
                        C10111e c10111e2 = new C10111e();
                        C10111e.b[] bVarArr2 = c10111e2.f36987V;
                        C10111e.b bVar2 = C10111e.b.MATCH_CONSTRAINT;
                        bVarArr2[0] = bVar2;
                        bVarArr2[1] = bVar2;
                        c10111e2.f37012k = String.valueOf(c10111e2.hashCode());
                        c10111eArr3[i15] = c10111e2;
                    }
                }
                while (true) {
                    C10111e[] c10111eArr5 = this.f35525J0;
                    if (iMax >= c10111eArr5.length) {
                        break;
                    }
                    C10111e c10111e3 = c10111eArr5[iMax];
                    this.f35524I0.f37125v0.remove(c10111e3);
                    c10111e3.mo14522H();
                    iMax++;
                }
                this.f35525J0 = c10111eArr3;
            }
            int[][] iArr = this.f35543b1;
            if (iArr != null) {
                m14075h0(iArr);
            }
        }
        C10112f c10112f = this.f35524I0;
        C10111e[] c10111eArr6 = this.f35525J0;
        c10112f.getClass();
        for (C10111e c10111e4 : c10111eArr6) {
            c10112f.m14580a(c10111e4);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m14070d0(C10111e c10111e, int i10, int i11, int i12, int i13) {
        c10111e.f36976K.m14501a(this.f35525J0[i11].f36976K, 0);
        c10111e.f36977L.m14501a(this.f35525J0[i10].f36977L, 0);
        c10111e.f36978M.m14501a(this.f35525J0[(i11 + i13) - 1].f36978M, 0);
        c10111e.f36979N.m14501a(this.f35525J0[(i10 + i12) - 1].f36979N, 0);
    }

    /* JADX INFO: renamed from: e0 */
    public final int m14071e0(int i10) {
        return this.f35537V0 == 1 ? i10 / this.f35527L0 : i10 % this.f35529N0;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x014a  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c1  */
    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: f */
    public final void mo14072f(C7022d c7022d, boolean z10) {
        int i10;
        int i11;
        C9757b c9757b;
        int[][] iArr;
        int i12;
        super.mo14072f(c7022d, z10);
        int iMax = Math.max(this.f35527L0, this.f35529N0);
        C10111e c10111e = this.f35525J0[0];
        float[] fArrM14068l0 = m14068l0(this.f35527L0, this.f35533R0);
        int i13 = this.f35527L0;
        C10110d c10110d = this.f36979N;
        C10110d c10110d2 = this.f36977L;
        if (i13 == 1) {
            m14067c0(c10111e);
            c10111e.f36977L.m14501a(c10110d2, 0);
            c10111e.f36979N.m14501a(c10110d, 0);
        } else {
            int i14 = 0;
            while (true) {
                i10 = this.f35527L0;
                if (i14 >= i10) {
                    break;
                }
                C10111e c10111e2 = this.f35525J0[i14];
                m14067c0(c10111e2);
                if (fArrM14068l0 != null) {
                    c10111e2.f37021o0[1] = fArrM14068l0[i14];
                }
                C10110d c10110d3 = c10111e2.f36977L;
                if (i14 > 0) {
                    c10110d3.m14501a(this.f35525J0[i14 - 1].f36979N, 0);
                } else {
                    c10110d3.m14501a(c10110d2, 0);
                }
                int i15 = this.f35527L0 - 1;
                C10110d c10110d4 = c10111e2.f36979N;
                if (i14 < i15) {
                    c10110d4.m14501a(this.f35525J0[i14 + 1].f36977L, 0);
                } else {
                    c10110d4.m14501a(c10110d, 0);
                }
                if (i14 > 0) {
                    c10110d3.f36963g = (int) this.f35532Q0;
                }
                i14++;
            }
            while (i10 < iMax) {
                C10111e c10111e3 = this.f35525J0[i10];
                m14067c0(c10111e3);
                c10111e3.f36977L.m14501a(c10110d2, 0);
                c10111e3.f36979N.m14501a(c10110d, 0);
                i10++;
            }
        }
        int iMax2 = Math.max(this.f35527L0, this.f35529N0);
        C10111e c10111e4 = this.f35525J0[0];
        float[] fArrM14068l1 = m14068l0(this.f35529N0, this.f35534S0);
        int i16 = this.f35529N0;
        C10110d c10110d5 = this.f36978M;
        C10110d c10110d6 = this.f36976K;
        if (i16 == 1) {
            c10111e4.f37021o0[0] = -1.0f;
            c10111e4.f36976K.m14510j();
            c10111e4.f36978M.m14510j();
            c10111e4.f36976K.m14501a(c10110d6, 0);
            c10111e4.f36978M.m14501a(c10110d5, 0);
        } else {
            int i17 = 0;
            while (true) {
                i11 = this.f35529N0;
                if (i17 >= i11) {
                    break;
                }
                C10111e c10111e5 = this.f35525J0[i17];
                c10111e5.f37021o0[0] = -1.0f;
                c10111e5.f36976K.m14510j();
                c10111e5.f36978M.m14510j();
                if (fArrM14068l1 != null) {
                    c10111e5.f37021o0[0] = fArrM14068l1[i17];
                }
                C10110d c10110d7 = c10111e5.f36976K;
                if (i17 > 0) {
                    c10110d7.m14501a(this.f35525J0[i17 - 1].f36978M, 0);
                } else {
                    c10110d7.m14501a(c10110d6, 0);
                }
                int i18 = this.f35529N0 - 1;
                C10110d c10110d8 = c10111e5.f36978M;
                if (i17 < i18) {
                    c10110d8.m14501a(this.f35525J0[i17 + 1].f36976K, 0);
                } else {
                    c10110d8.m14501a(c10110d5, 0);
                }
                if (i17 > 0) {
                    c10110d7.f36963g = (int) this.f35531P0;
                }
                i17++;
            }
            while (i11 < iMax2) {
                C10111e c10111e6 = this.f35525J0[i11];
                c10111e6.f37021o0[0] = -1.0f;
                c10111e6.f36976K.m14510j();
                c10111e6.f36978M.m14510j();
                c10111e6.f36976K.m14501a(c10110d6, 0);
                c10111e6.f36978M.m14501a(c10110d5, 0);
                i11++;
            }
        }
        int i19 = 0;
        while (i19 < this.f37112w0) {
            if (this.f35540Y0.contains(this.f37111v0[i19].f37012k)) {
                c9757b = this;
            } else {
                boolean z11 = false;
                int i20 = 0;
                while (!z11) {
                    i20 = this.f35538W0;
                    if (i20 >= this.f35527L0 * this.f35529N0) {
                        i20 = -1;
                        break;
                    }
                    int iM14073f0 = this.m14073f0(i20);
                    int iM14071e0 = this.m14071e0(this.f35538W0);
                    boolean[] zArr = this.f35539X0[iM14073f0];
                    if (zArr[iM14071e0]) {
                        zArr[iM14071e0] = false;
                        z11 = true;
                    }
                    this.f35538W0++;
                }
                int iM14073f1 = this.m14073f0(i20);
                int iM14071e1 = this.m14071e0(i20);
                if (i20 == -1) {
                    return;
                }
                if ((this.f35542a1 & 2) <= 0 || (iArr = this.f35543b1) == null || (i12 = this.f35544c1) >= iArr.length) {
                    c9757b = this;
                    c9757b.m14070d0(c9757b.f37111v0[i19], iM14073f1, iM14071e1, 1, 1);
                } else {
                    int[] iArr2 = iArr[i12];
                    if (iArr2[0] == i20) {
                        this.f35539X0[iM14073f1][iM14071e1] = true;
                        if (this.m14077j0(iM14073f1, iM14071e1, iArr2[1], iArr2[2])) {
                            C10111e c10111e7 = this.f37111v0[i19];
                            int[] iArr3 = this.f35543b1[this.f35544c1];
                            c9757b = this;
                            c9757b.m14070d0(c10111e7, iM14073f1, iM14071e1, iArr3[1], iArr3[2]);
                            c9757b.f35544c1++;
                        } else {
                            c9757b = this;
                        }
                    } else {
                        c9757b = this;
                        c9757b.m14070d0(c9757b.f37111v0[i19], iM14073f1, iM14071e1, 1, 1);
                    }
                }
            }
            i19++;
            this = c9757b;
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final int m14073f0(int i10) {
        return this.f35537V0 == 1 ? i10 % this.f35527L0 : i10 / this.f35529N0;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m14074g0(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            if (!m14077j0(m14073f0(iArr2[0]), m14071e0(iArr2[0]), iArr2[1], iArr2[2])) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m14075h0(int[][] iArr) {
        if ((this.f35542a1 & 2) > 0) {
            return;
        }
        int i10 = 0;
        while (i10 < iArr.length) {
            int iM14073f0 = this.m14073f0(iArr[i10][0]);
            int iM14071e0 = this.m14071e0(iArr[i10][0]);
            int[] iArr2 = iArr[i10];
            if (!this.m14077j0(iM14073f0, iM14071e0, iArr2[1], iArr2[2])) {
                return;
            }
            C10111e c10111e = this.f37111v0[i10];
            int[] iArr3 = iArr[i10];
            C9757b c9757b = this;
            c9757b.m14070d0(c10111e, iM14073f0, iM14071e0, iArr3[1], iArr3[2]);
            c9757b.f35540Y0.add(c9757b.f37111v0[i10].f37012k);
            i10++;
            this = c9757b;
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m14076i0() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.f35527L0, this.f35529N0);
        this.f35539X0 = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
        int i10 = this.f37112w0;
        if (i10 > 0) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, 4);
            this.f35541Z0 = iArr;
            for (int[] iArr2 : iArr) {
                Arrays.fill(iArr2, -1);
            }
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m14077j0(int i10, int i11, int i12, int i13) {
        for (int i14 = i10; i14 < i10 + i12; i14++) {
            for (int i15 = i11; i15 < i11 + i13; i15++) {
                boolean[][] zArr = this.f35539X0;
                if (i14 < zArr.length && i15 < zArr[0].length) {
                    boolean[] zArr2 = zArr[i14];
                    if (zArr2[i15]) {
                        zArr2[i15] = false;
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k0 */
    public final int[][] m14078k0(String str, boolean z10) {
        int i10;
        int i11;
        try {
            String[] strArrSplit = str.split(",");
            Arrays.sort(strArrSplit, new C9756a());
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, strArrSplit.length, 3);
            if (this.f35527L0 != 1 && this.f35529N0 != 1) {
                for (int i12 = 0; i12 < strArrSplit.length; i12++) {
                    String[] strArrSplit2 = strArrSplit[i12].trim().split(":");
                    String[] strArrSplit3 = strArrSplit2[1].split("x");
                    iArr[i12][0] = Integer.parseInt(strArrSplit2[0]);
                    if ((this.f35542a1 & 1) > 0) {
                        iArr[i12][1] = Integer.parseInt(strArrSplit3[1]);
                        iArr[i12][2] = Integer.parseInt(strArrSplit3[0]);
                    } else {
                        iArr[i12][1] = Integer.parseInt(strArrSplit3[0]);
                        iArr[i12][2] = Integer.parseInt(strArrSplit3[1]);
                    }
                }
                return iArr;
            }
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < strArrSplit.length; i15++) {
                String[] strArrSplit4 = strArrSplit[i15].trim().split(":");
                iArr[i15][0] = Integer.parseInt(strArrSplit4[0]);
                int[] iArr2 = iArr[i15];
                iArr2[1] = 1;
                iArr2[2] = 1;
                if (this.f35529N0 == 1) {
                    iArr2[1] = Integer.parseInt(strArrSplit4[1]);
                    i13 += iArr[i15][1];
                    if (z10) {
                        i13--;
                    }
                }
                if (this.f35527L0 == 1) {
                    iArr[i15][2] = Integer.parseInt(strArrSplit4[1]);
                    i14 += iArr[i15][2];
                    if (z10) {
                        i14--;
                    }
                }
            }
            if (i13 != 0 && !this.f35526K0 && (i11 = this.f35527L0 + i13) <= 50 && this.f35528M0 != i11) {
                this.f35528M0 = i11;
                m14079m0();
                m14076i0();
            }
            if (i14 != 0 && !this.f35526K0 && (i10 = this.f35529N0 + i14) <= 50 && this.f35530O0 != i10) {
                this.f35530O0 = i10;
                m14079m0();
                m14076i0();
            }
            this.f35526K0 = true;
            return iArr;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m14079m0() {
        int i10;
        int i11 = this.f35528M0;
        if (i11 != 0 && (i10 = this.f35530O0) != 0) {
            this.f35527L0 = i11;
            this.f35529N0 = i10;
            return;
        }
        int i12 = this.f35530O0;
        if (i12 > 0) {
            this.f35529N0 = i12;
            this.f35527L0 = ((this.f37112w0 + i12) - 1) / i12;
        } else if (i11 > 0) {
            this.f35527L0 = i11;
            this.f35529N0 = ((this.f37112w0 + i11) - 1) / i11;
        } else {
            int iSqrt = (int) (Math.sqrt(this.f37112w0) + 1.5d);
            this.f35527L0 = iSqrt;
            this.f35529N0 = ((this.f37112w0 + iSqrt) - 1) / iSqrt;
        }
    }
}
