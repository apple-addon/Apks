package p026b2;

import V1.d;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import p048c2.e;
import p048c2.f;
import p048c2.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends m {

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public f f34980I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public e[] f34981J0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public int f34983L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public int f34984M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public int f34985N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public int f34986O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public float f34987P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public float f34988Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public String f34989R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public String f34990S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public String f34991T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public String f34992U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f34993V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f34994W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public boolean[][] f34995X0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public int[][] f34997Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public int f34998a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int[][] f34999b1;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f34982K0 = false;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final HashSet f34996Y0 = new HashSet();

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public int f35000c1 = 0;

    public b() {
        int[][] iArrK0;
        int[][] iArrK1;
        boolean[][] zArr;
        this.f34994W0 = 0;
        m0();
        int[][] iArr = this.f34997Z0;
        boolean z10 = iArr != null && iArr.length == this.f36544w0 && (zArr = this.f34995X0) != null && zArr.length == this.f34983L0 && zArr[0].length == this.f34985N0;
        if (!z10) {
            i0();
        }
        if (z10) {
            for (int i10 = 0; i10 < this.f34995X0.length; i10++) {
                int i11 = 0;
                while (true) {
                    boolean[][] zArr2 = this.f34995X0;
                    if (i11 < zArr2[0].length) {
                        zArr2[i10][i11] = true;
                        i11++;
                    }
                }
            }
            for (int i12 = 0; i12 < this.f34997Z0.length; i12++) {
                int i13 = 0;
                while (true) {
                    int[][] iArr2 = this.f34997Z0;
                    if (i13 < iArr2[0].length) {
                        iArr2[i12][i13] = -1;
                        i13++;
                    }
                }
            }
        }
        this.f34994W0 = 0;
        String str = this.f34992U0;
        if (str != null && !str.trim().isEmpty() && (iArrK1 = k0(this.f34992U0, false)) != null) {
            g0(iArrK1);
        }
        String str2 = this.f34991T0;
        if (str2 == null || str2.trim().isEmpty() || (iArrK0 = k0(this.f34991T0, true)) == null) {
            return;
        }
        h0(iArrK0);
    }

    public static void c0(e eVar) {
        eVar.f36455o0[1] = -1.0f;
        eVar.f36412L.j();
        eVar.f36414N.j();
        eVar.f36415O.j();
    }

    public static float[] l0(int i10, String str) {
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

    @Override // p048c2.m
    public final void a0(int i10, int i11, int i12, int i13) {
        int[][] iArrK0;
        this.f34980I0 = (f) this.f36423W;
        if (this.f34983L0 >= 1 && this.f34985N0 >= 1) {
            this.f34994W0 = 0;
            String str = this.f34992U0;
            if (str != null && !str.trim().isEmpty() && (iArrK0 = k0(this.f34992U0, false)) != null) {
                g0(iArrK0);
            }
            String str2 = this.f34991T0;
            if (str2 != null && !str2.trim().isEmpty()) {
                this.f34999b1 = k0(this.f34991T0, true);
            }
            int iMax = Math.max(this.f34983L0, this.f34985N0);
            e[] eVarArr = this.f34981J0;
            if (eVarArr == null) {
                this.f34981J0 = new e[iMax];
                int i14 = 0;
                while (true) {
                    e[] eVarArr2 = this.f34981J0;
                    if (i14 >= eVarArr2.length) {
                        break;
                    }
                    e eVar = new e();
                    e.b[] bVarArr = eVar.f36422V;
                    e.b bVar = e.b.MATCH_CONSTRAINT;
                    bVarArr[0] = bVar;
                    bVarArr[1] = bVar;
                    eVar.f36447k = String.valueOf(eVar.hashCode());
                    eVarArr2[i14] = eVar;
                    i14++;
                }
            } else if (iMax != eVarArr.length) {
                e[] eVarArr3 = new e[iMax];
                for (int i15 = 0; i15 < iMax; i15++) {
                    e[] eVarArr4 = this.f34981J0;
                    if (i15 < eVarArr4.length) {
                        eVarArr3[i15] = eVarArr4[i15];
                    } else {
                        e eVar2 = new e();
                        e.b[] bVarArr2 = eVar2.f36422V;
                        e.b bVar2 = e.b.MATCH_CONSTRAINT;
                        bVarArr2[0] = bVar2;
                        bVarArr2[1] = bVar2;
                        eVar2.f36447k = String.valueOf(eVar2.hashCode());
                        eVarArr3[i15] = eVar2;
                    }
                }
                while (true) {
                    e[] eVarArr5 = this.f34981J0;
                    if (iMax >= eVarArr5.length) {
                        break;
                    }
                    e eVar3 = eVarArr5[iMax];
                    this.f34980I0.f36557v0.remove(eVar3);
                    eVar3.H();
                    iMax++;
                }
                this.f34981J0 = eVarArr3;
            }
            int[][] iArr = this.f34999b1;
            if (iArr != null) {
                h0(iArr);
            }
        }
        f fVar = this.f34980I0;
        e[] eVarArr6 = this.f34981J0;
        fVar.getClass();
        for (e eVar4 : eVarArr6) {
            fVar.a(eVar4);
        }
    }

    public final void d0(e eVar, int i10, int i11, int i12, int i13) {
        eVar.f36411K.a(this.f34981J0[i11].f36411K, 0);
        eVar.f36412L.a(this.f34981J0[i10].f36412L, 0);
        eVar.f36413M.a(this.f34981J0[(i11 + i13) - 1].f36413M, 0);
        eVar.f36414N.a(this.f34981J0[(i10 + i12) - 1].f36414N, 0);
    }

    public final int e0(int i10) {
        return this.f34993V0 == 1 ? i10 / this.f34983L0 : i10 % this.f34985N0;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x014a  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c1  */
    @Override // p048c2.e
    public final void f(d dVar, boolean z10) {
        int i10;
        int i11;
        b bVar;
        int[][] iArr;
        int i12;
        super.f(dVar, z10);
        int iMax = Math.max(this.f34983L0, this.f34985N0);
        e eVar = this.f34981J0[0];
        float[] fArrL0 = l0(this.f34983L0, this.f34989R0);
        int i13 = this.f34983L0;
        p048c2.d dVar2 = this.f36414N;
        p048c2.d dVar3 = this.f36412L;
        if (i13 == 1) {
            c0(eVar);
            eVar.f36412L.a(dVar3, 0);
            eVar.f36414N.a(dVar2, 0);
        } else {
            int i14 = 0;
            while (true) {
                i10 = this.f34983L0;
                if (i14 >= i10) {
                    break;
                }
                e eVar2 = this.f34981J0[i14];
                c0(eVar2);
                if (fArrL0 != null) {
                    eVar2.f36455o0[1] = fArrL0[i14];
                }
                p048c2.d dVar4 = eVar2.f36412L;
                if (i14 > 0) {
                    dVar4.a(this.f34981J0[i14 - 1].f36414N, 0);
                } else {
                    dVar4.a(dVar3, 0);
                }
                int i15 = this.f34983L0 - 1;
                p048c2.d dVar5 = eVar2.f36414N;
                if (i14 < i15) {
                    dVar5.a(this.f34981J0[i14 + 1].f36412L, 0);
                } else {
                    dVar5.a(dVar2, 0);
                }
                if (i14 > 0) {
                    dVar4.f36398g = (int) this.f34988Q0;
                }
                i14++;
            }
            while (i10 < iMax) {
                e eVar3 = this.f34981J0[i10];
                c0(eVar3);
                eVar3.f36412L.a(dVar3, 0);
                eVar3.f36414N.a(dVar2, 0);
                i10++;
            }
        }
        int iMax2 = Math.max(this.f34983L0, this.f34985N0);
        e eVar4 = this.f34981J0[0];
        float[] fArrL1 = l0(this.f34985N0, this.f34990S0);
        int i16 = this.f34985N0;
        p048c2.d dVar6 = this.f36413M;
        p048c2.d dVar7 = this.f36411K;
        if (i16 == 1) {
            eVar4.f36455o0[0] = -1.0f;
            eVar4.f36411K.j();
            eVar4.f36413M.j();
            eVar4.f36411K.a(dVar7, 0);
            eVar4.f36413M.a(dVar6, 0);
        } else {
            int i17 = 0;
            while (true) {
                i11 = this.f34985N0;
                if (i17 >= i11) {
                    break;
                }
                e eVar5 = this.f34981J0[i17];
                eVar5.f36455o0[0] = -1.0f;
                eVar5.f36411K.j();
                eVar5.f36413M.j();
                if (fArrL1 != null) {
                    eVar5.f36455o0[0] = fArrL1[i17];
                }
                p048c2.d dVar8 = eVar5.f36411K;
                if (i17 > 0) {
                    dVar8.a(this.f34981J0[i17 - 1].f36413M, 0);
                } else {
                    dVar8.a(dVar7, 0);
                }
                int i18 = this.f34985N0 - 1;
                p048c2.d dVar9 = eVar5.f36413M;
                if (i17 < i18) {
                    dVar9.a(this.f34981J0[i17 + 1].f36411K, 0);
                } else {
                    dVar9.a(dVar6, 0);
                }
                if (i17 > 0) {
                    dVar8.f36398g = (int) this.f34987P0;
                }
                i17++;
            }
            while (i11 < iMax2) {
                e eVar6 = this.f34981J0[i11];
                eVar6.f36455o0[0] = -1.0f;
                eVar6.f36411K.j();
                eVar6.f36413M.j();
                eVar6.f36411K.a(dVar7, 0);
                eVar6.f36413M.a(dVar6, 0);
                i11++;
            }
        }
        int i19 = 0;
        while (i19 < this.f36544w0) {
            if (this.f34996Y0.contains(this.f36543v0[i19].f36447k)) {
                bVar = this;
            } else {
                boolean z11 = false;
                int i20 = 0;
                while (!z11) {
                    i20 = this.f34994W0;
                    if (i20 >= this.f34983L0 * this.f34985N0) {
                        i20 = -1;
                        break;
                    }
                    int iF0 = this.f0(i20);
                    int iE0 = this.e0(this.f34994W0);
                    boolean[] zArr = this.f34995X0[iF0];
                    if (zArr[iE0]) {
                        zArr[iE0] = false;
                        z11 = true;
                    }
                    this.f34994W0++;
                }
                int iF1 = this.f0(i20);
                int iE1 = this.e0(i20);
                if (i20 == -1) {
                    return;
                }
                if ((this.f34998a1 & 2) <= 0 || (iArr = this.f34999b1) == null || (i12 = this.f35000c1) >= iArr.length) {
                    bVar = this;
                    bVar.d0(bVar.f36543v0[i19], iF1, iE1, 1, 1);
                } else {
                    int[] iArr2 = iArr[i12];
                    if (iArr2[0] == i20) {
                        this.f34995X0[iF1][iE1] = true;
                        if (this.j0(iF1, iE1, iArr2[1], iArr2[2])) {
                            e eVar7 = this.f36543v0[i19];
                            int[] iArr3 = this.f34999b1[this.f35000c1];
                            bVar = this;
                            bVar.d0(eVar7, iF1, iE1, iArr3[1], iArr3[2]);
                            bVar.f35000c1++;
                        } else {
                            bVar = this;
                        }
                    } else {
                        bVar = this;
                        bVar.d0(bVar.f36543v0[i19], iF1, iE1, 1, 1);
                    }
                }
            }
            i19++;
            this = bVar;
        }
    }

    public final int f0(int i10) {
        return this.f34993V0 == 1 ? i10 % this.f34983L0 : i10 / this.f34985N0;
    }

    public final void g0(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            if (!j0(f0(iArr2[0]), e0(iArr2[0]), iArr2[1], iArr2[2])) {
                return;
            }
        }
    }

    public final void h0(int[][] iArr) {
        if ((this.f34998a1 & 2) > 0) {
            return;
        }
        int i10 = 0;
        while (i10 < iArr.length) {
            int iF0 = this.f0(iArr[i10][0]);
            int iE0 = this.e0(iArr[i10][0]);
            int[] iArr2 = iArr[i10];
            if (!this.j0(iF0, iE0, iArr2[1], iArr2[2])) {
                return;
            }
            e eVar = this.f36543v0[i10];
            int[] iArr3 = iArr[i10];
            b bVar = this;
            bVar.d0(eVar, iF0, iE0, iArr3[1], iArr3[2]);
            bVar.f34996Y0.add(bVar.f36543v0[i10].f36447k);
            i10++;
            this = bVar;
        }
    }

    public final void i0() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.f34983L0, this.f34985N0);
        this.f34995X0 = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
        int i10 = this.f36544w0;
        if (i10 > 0) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, 4);
            this.f34997Z0 = iArr;
            for (int[] iArr2 : iArr) {
                Arrays.fill(iArr2, -1);
            }
        }
    }

    public final boolean j0(int i10, int i11, int i12, int i13) {
        for (int i14 = i10; i14 < i10 + i12; i14++) {
            for (int i15 = i11; i15 < i11 + i13; i15++) {
                boolean[][] zArr = this.f34995X0;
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

    public final int[][] k0(String str, boolean z10) {
        int i10;
        int i11;
        try {
            String[] strArrSplit = str.split(",");
            Arrays.sort(strArrSplit, new a());
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, strArrSplit.length, 3);
            if (this.f34983L0 != 1 && this.f34985N0 != 1) {
                for (int i12 = 0; i12 < strArrSplit.length; i12++) {
                    String[] strArrSplit2 = strArrSplit[i12].trim().split(":");
                    String[] strArrSplit3 = strArrSplit2[1].split("x");
                    iArr[i12][0] = Integer.parseInt(strArrSplit2[0]);
                    if ((this.f34998a1 & 1) > 0) {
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
                if (this.f34985N0 == 1) {
                    iArr2[1] = Integer.parseInt(strArrSplit4[1]);
                    i13 += iArr[i15][1];
                    if (z10) {
                        i13--;
                    }
                }
                if (this.f34983L0 == 1) {
                    iArr[i15][2] = Integer.parseInt(strArrSplit4[1]);
                    i14 += iArr[i15][2];
                    if (z10) {
                        i14--;
                    }
                }
            }
            if (i13 != 0 && !this.f34982K0 && (i11 = this.f34983L0 + i13) <= 50 && this.f34984M0 != i11) {
                this.f34984M0 = i11;
                m0();
                i0();
            }
            if (i14 != 0 && !this.f34982K0 && (i10 = this.f34985N0 + i14) <= 50 && this.f34986O0 != i10) {
                this.f34986O0 = i10;
                m0();
                i0();
            }
            this.f34982K0 = true;
            return iArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void m0() {
        int i10;
        int i11 = this.f34984M0;
        if (i11 != 0 && (i10 = this.f34986O0) != 0) {
            this.f34983L0 = i11;
            this.f34985N0 = i10;
            return;
        }
        int i12 = this.f34986O0;
        if (i12 > 0) {
            this.f34985N0 = i12;
            this.f34983L0 = ((this.f36544w0 + i12) - 1) / i12;
        } else if (i11 > 0) {
            this.f34983L0 = i11;
            this.f34985N0 = ((this.f36544w0 + i11) - 1) / i11;
        } else {
            int iSqrt = (int) (Math.sqrt(this.f36544w0) + 1.5d);
            this.f34983L0 = iSqrt;
            this.f34985N0 = ((this.f36544w0 + iSqrt) - 1) / iSqrt;
        }
    }
}
