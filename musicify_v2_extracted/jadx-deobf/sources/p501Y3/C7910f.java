package p501Y3;

import java.util.ArrayList;
import java.util.zip.Inflater;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0519d0;

/* JADX INFO: renamed from: Y3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7910f {
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static ArrayList<C7909e.a> m10372a(C0497K c0497k) {
        char c10;
        ArrayList<C7909e.a> arrayList;
        boolean z10;
        int i10;
        Object aVar;
        C0497K c0497k2 = c0497k;
        ArrayList<C7909e.a> arrayList2 = null;
        arrayList2 = null;
        arrayList2 = null;
        if (c0497k2.m870A() == 0) {
            char c11 = 7;
            c0497k2.m884O(7);
            int iM894m = c0497k2.m894m();
            boolean z11 = true;
            if (iM894m == 1684433976) {
                C0497K c0497k3 = new C0497K();
                Inflater inflater = new Inflater(true);
                try {
                    if (!C0519d0.m962G(c0497k2, c0497k3, inflater)) {
                        inflater.end();
                        return null;
                    }
                    inflater.end();
                    c0497k2 = c0497k3;
                } catch (Throwable th2) {
                    inflater.end();
                    throw th2;
                }
            } else if (iM894m == 1918990112) {
            }
            ArrayList<C7909e.a> arrayList3 = new ArrayList<>();
            int i11 = c0497k2.f1632b;
            int i12 = c0497k2.f1633c;
            while (i11 < i12) {
                int iM894m2 = c0497k2.m894m() + i11;
                if (iM894m2 > i11 && iM894m2 <= i12) {
                    if (c0497k2.m894m() == 1835365224) {
                        int iM894m3 = c0497k2.m894m();
                        if (iM894m3 > 10000) {
                            c10 = c11;
                            ArrayList<C7909e.a> arrayList4 = arrayList2;
                            arrayList = arrayList4;
                            z10 = z11;
                            i10 = i12;
                            aVar = arrayList4;
                        } else {
                            float[] fArr = new float[iM894m3];
                            for (int i13 = 0; i13 < iM894m3; i13++) {
                                fArr[i13] = Float.intBitsToFloat(c0497k2.m894m());
                            }
                            int iM894m4 = c0497k2.m894m();
                            if (iM894m4 > 32000) {
                                c10 = c11;
                                ArrayList<C7909e.a> arrayList5 = arrayList2;
                                arrayList = arrayList5;
                                z10 = z11;
                                i10 = i12;
                                aVar = arrayList5;
                            } else {
                                double dLog = Math.log(2.0d);
                                c10 = c11;
                                ArrayList<C7909e.a> arrayList6 = arrayList2;
                                int iCeil = (int) Math.ceil(Math.log(((double) iM894m3) * 2.0d) / dLog);
                                z10 = z11;
                                byte[] bArr = c0497k2.f1631a;
                                C0495I c0495i = new C0495I(bArr, bArr.length);
                                c0495i.m861m(c0497k2.f1632b * 8);
                                float[] fArr2 = new float[iM894m4 * 5];
                                int i14 = 5;
                                int[] iArr = new int[5];
                                ArrayList<C7909e.a> arrayList7 = arrayList6;
                                int i15 = 0;
                                int i16 = 0;
                                while (true) {
                                    if (i15 < iM894m4) {
                                        int i17 = 0;
                                        while (true) {
                                            if (i17 < i14) {
                                                int i18 = iArr[i17];
                                                int iM855g = c0495i.m855g(iCeil);
                                                int i19 = ((iM855g >> 1) ^ (-(iM855g & 1))) + i18;
                                                if (i19 < iM894m3 && i19 >= 0) {
                                                    fArr2[i16] = fArr[i19];
                                                    iArr[i17] = i19;
                                                    i17++;
                                                    i16++;
                                                    i14 = 5;
                                                }
                                            } else {
                                                i15++;
                                                i14 = 5;
                                            }
                                        }
                                    } else {
                                        c0495i.m861m((c0495i.m853e() + 7) & (-8));
                                        int i20 = 32;
                                        int iM855g2 = c0495i.m855g(32);
                                        C7909e.b[] bVarArr = new C7909e.b[iM855g2];
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < iM855g2) {
                                                int iM855g3 = c0495i.m855g(8);
                                                int iM855g4 = c0495i.m855g(8);
                                                int iM855g5 = c0495i.m855g(i20);
                                                if (iM855g5 <= 128000) {
                                                    int i22 = iM855g2;
                                                    float[] fArr3 = fArr2;
                                                    int iCeil2 = (int) Math.ceil(Math.log(((double) iM894m4) * 2.0d) / dLog);
                                                    float[] fArr4 = new float[iM855g5 * 3];
                                                    float[] fArr5 = new float[iM855g5 * 2];
                                                    i10 = i12;
                                                    int i23 = 0;
                                                    int i24 = 0;
                                                    while (true) {
                                                        if (i23 < iM855g5) {
                                                            int iM855g6 = c0495i.m855g(iCeil2);
                                                            C0495I c0495i2 = c0495i;
                                                            int i25 = ((iM855g6 >> 1) ^ (-(iM855g6 & 1))) + i24;
                                                            if (i25 >= 0 && i25 < iM894m4) {
                                                                int i26 = i23 * 3;
                                                                int i27 = i25 * 5;
                                                                fArr4[i26] = fArr3[i27];
                                                                fArr4[i26 + 1] = fArr3[i27 + 1];
                                                                fArr4[i26 + 2] = fArr3[i27 + 2];
                                                                int i28 = i23 * 2;
                                                                fArr5[i28] = fArr3[i27 + 3];
                                                                fArr5[i28 + 1] = fArr3[i27 + 4];
                                                                i23++;
                                                                i24 = i25;
                                                                c0495i = c0495i2;
                                                            }
                                                        } else {
                                                            bVarArr[i21] = new C7909e.b(iM855g3, fArr4, fArr5, iM855g4);
                                                            i21++;
                                                            iM855g2 = i22;
                                                            fArr2 = fArr3;
                                                            i12 = i10;
                                                            c0495i = c0495i;
                                                            i20 = 32;
                                                        }
                                                    }
                                                }
                                                aVar = arrayList7;
                                                arrayList = arrayList7;
                                            } else {
                                                i10 = i12;
                                                aVar = new C7909e.a(bVarArr);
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
                    c0497k2.m883N(iM894m2);
                    i11 = iM894m2;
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
