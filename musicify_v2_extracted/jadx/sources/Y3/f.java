package Y3;

import C3.I;
import C3.K;
import C3.d0;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList<e.a> a(K k10) {
        char c10;
        ArrayList<e.a> arrayList;
        boolean z10;
        int i10;
        Object aVar;
        K k11 = k10;
        ArrayList<e.a> arrayList2 = null;
        arrayList2 = null;
        arrayList2 = null;
        if (k11.A() == 0) {
            char c11 = 7;
            k11.O(7);
            int iM = k11.m();
            boolean z11 = true;
            if (iM == 1684433976) {
                K k12 = new K();
                Inflater inflater = new Inflater(true);
                try {
                    if (!d0.G(k11, k12, inflater)) {
                        inflater.end();
                        return null;
                    }
                    inflater.end();
                    k11 = k12;
                } catch (Throwable th2) {
                    inflater.end();
                    throw th2;
                }
            } else if (iM == 1918990112) {
            }
            ArrayList<e.a> arrayList3 = new ArrayList<>();
            int i11 = k11.f1639b;
            int i12 = k11.f1640c;
            while (i11 < i12) {
                int iM2 = k11.m() + i11;
                if (iM2 > i11 && iM2 <= i12) {
                    if (k11.m() == 1835365224) {
                        int iM3 = k11.m();
                        if (iM3 > 10000) {
                            c10 = c11;
                            ArrayList<e.a> arrayList4 = arrayList2;
                            arrayList = arrayList4;
                            z10 = z11;
                            i10 = i12;
                            aVar = arrayList4;
                        } else {
                            float[] fArr = new float[iM3];
                            for (int i13 = 0; i13 < iM3; i13++) {
                                fArr[i13] = Float.intBitsToFloat(k11.m());
                            }
                            int iM4 = k11.m();
                            if (iM4 > 32000) {
                                c10 = c11;
                                ArrayList<e.a> arrayList5 = arrayList2;
                                arrayList = arrayList5;
                                z10 = z11;
                                i10 = i12;
                                aVar = arrayList5;
                            } else {
                                double dLog = Math.log(2.0d);
                                c10 = c11;
                                ArrayList<e.a> arrayList6 = arrayList2;
                                int iCeil = (int) Math.ceil(Math.log(((double) iM3) * 2.0d) / dLog);
                                z10 = z11;
                                byte[] bArr = k11.f1638a;
                                I i14 = new I(bArr, bArr.length);
                                i14.m(k11.f1639b * 8);
                                float[] fArr2 = new float[iM4 * 5];
                                int i15 = 5;
                                int[] iArr = new int[5];
                                ArrayList<e.a> arrayList7 = arrayList6;
                                int i16 = 0;
                                int i17 = 0;
                                while (true) {
                                    if (i16 < iM4) {
                                        int i18 = 0;
                                        while (true) {
                                            if (i18 < i15) {
                                                int i19 = iArr[i18];
                                                int iG = i14.g(iCeil);
                                                int i20 = ((iG >> 1) ^ (-(iG & 1))) + i19;
                                                if (i20 < iM3 && i20 >= 0) {
                                                    fArr2[i17] = fArr[i20];
                                                    iArr[i18] = i20;
                                                    i18++;
                                                    i17++;
                                                    i15 = 5;
                                                }
                                            } else {
                                                i16++;
                                                i15 = 5;
                                            }
                                        }
                                    } else {
                                        i14.m((i14.e() + 7) & (-8));
                                        int i21 = 32;
                                        int iG2 = i14.g(32);
                                        e.b[] bVarArr = new e.b[iG2];
                                        int i22 = 0;
                                        while (true) {
                                            if (i22 < iG2) {
                                                int iG3 = i14.g(8);
                                                int iG4 = i14.g(8);
                                                int iG5 = i14.g(i21);
                                                if (iG5 <= 128000) {
                                                    int i23 = iG2;
                                                    float[] fArr3 = fArr2;
                                                    int iCeil2 = (int) Math.ceil(Math.log(((double) iM4) * 2.0d) / dLog);
                                                    float[] fArr4 = new float[iG5 * 3];
                                                    float[] fArr5 = new float[iG5 * 2];
                                                    i10 = i12;
                                                    int i24 = 0;
                                                    int i25 = 0;
                                                    while (true) {
                                                        if (i24 < iG5) {
                                                            int iG6 = i14.g(iCeil2);
                                                            I i26 = i14;
                                                            int i27 = ((iG6 >> 1) ^ (-(iG6 & 1))) + i25;
                                                            if (i27 >= 0 && i27 < iM4) {
                                                                int i28 = i24 * 3;
                                                                int i29 = i27 * 5;
                                                                fArr4[i28] = fArr3[i29];
                                                                fArr4[i28 + 1] = fArr3[i29 + 1];
                                                                fArr4[i28 + 2] = fArr3[i29 + 2];
                                                                int i30 = i24 * 2;
                                                                fArr5[i30] = fArr3[i29 + 3];
                                                                fArr5[i30 + 1] = fArr3[i29 + 4];
                                                                i24++;
                                                                i25 = i27;
                                                                i14 = i26;
                                                            }
                                                        } else {
                                                            bVarArr[i22] = new e.b(iG3, fArr4, fArr5, iG4);
                                                            i22++;
                                                            iG2 = i23;
                                                            fArr2 = fArr3;
                                                            i12 = i10;
                                                            i14 = i14;
                                                            i21 = 32;
                                                        }
                                                    }
                                                }
                                                aVar = arrayList7;
                                                arrayList = arrayList7;
                                            } else {
                                                i10 = i12;
                                                aVar = new e.a(bVarArr);
                                                arrayList = arrayList7;
                                            }
                                        }
                                    }
                                    i10 = i12;
                                    aVar = arrayList7;
                                    arrayList = arrayList7;
                                }
                            }
                        }
                        if (aVar == null) {
                            return arrayList;
                        }
                        arrayList3.add(aVar);
                    } else {
                        c10 = c11;
                        arrayList = arrayList2;
                        z10 = z11;
                        i10 = i12;
                    }
                    k11.N(iM2);
                    i11 = iM2;
                    c11 = c10;
                    z11 = z10;
                    arrayList2 = arrayList;
                    i12 = i10;
                }
            }
            return arrayList3;
        }
        return arrayList2;
    }
}
