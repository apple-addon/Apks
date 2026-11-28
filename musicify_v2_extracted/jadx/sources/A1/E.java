package A1;

import android.graphics.RectF;
import android.text.Layout;
import java.text.Bidi;
import p507z1.C7013a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {
    public static final float a(float[] fArr, int i10, int i11) {
        return fArr[((i10 - i11) * 2) + 1];
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0266 A[EDGE_INSN: B:145:0x0266->B:172:0x02c2 BREAK  A[LOOP:5: B:155:0x0282->B:207:0x0282]] */
    public static final int b(D d10, Layout layout, o oVar, int i10, RectF rectF, B1.c cVar, C7013a c7013a, boolean z10) {
        o.a[] aVarArr;
        int i11;
        o.a[] aVarArr2;
        int i12;
        int iC;
        int i13;
        int i14;
        int iB;
        Bidi bidiCreateLineBidi;
        float fA;
        float fA2;
        float fA3;
        int lineTop = layout.getLineTop(i10);
        int lineBottom = layout.getLineBottom(i10);
        int lineStart = layout.getLineStart(i10);
        int lineEnd = layout.getLineEnd(i10);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i15 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i15];
        Layout layout2 = d10.f124f;
        int lineStart2 = layout2.getLineStart(i10);
        int iF = d10.f(i10);
        if (i15 < (iF - lineStart2) * 2) {
            F1.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        m mVar = new m(d10);
        boolean z11 = false;
        boolean z12 = layout2.getParagraphDirection(i10) == 1;
        int i16 = 0;
        while (lineStart2 < iF) {
            boolean zIsRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z12 && !zIsRtlCharAt) {
                fA = mVar.a(z11, z11, true, lineStart2);
                fA3 = mVar.a(true, true, true, lineStart2 + 1);
            } else if (z12 && zIsRtlCharAt) {
                fA3 = mVar.a(false, false, false, lineStart2);
                fA = mVar.a(true, true, false, lineStart2 + 1);
            } else {
                if (zIsRtlCharAt) {
                    fA2 = mVar.a(false, false, true, lineStart2);
                    fA = mVar.a(true, true, true, lineStart2 + 1);
                } else {
                    fA = mVar.a(false, false, false, lineStart2);
                    fA2 = mVar.a(true, true, false, lineStart2 + 1);
                }
                fA3 = fA2;
            }
            fArr[i16] = fA;
            fArr[i16 + 1] = fA3;
            i16 += 2;
            lineStart2++;
            z12 = z12;
            z11 = false;
        }
        Layout layout3 = oVar.f145a;
        int lineStart3 = layout3.getLineStart(i10);
        int lineEnd2 = layout3.getLineEnd(i10);
        int iD = oVar.d(lineStart3, false);
        int iE = oVar.e(iD);
        int i17 = lineStart3 - iE;
        int i18 = lineEnd2 - iE;
        Bidi bidiA = oVar.a(iD);
        if (bidiA == null || (bidiCreateLineBidi = bidiA.createLineBidi(i17, i18)) == null) {
            aVarArr = new o.a[]{new o.a(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            aVarArr = new o.a[runCount];
            int i19 = 0;
            while (i19 < runCount) {
                int i20 = runCount;
                aVarArr[i19] = new o.a(bidiCreateLineBidi.getRunStart(i19) + lineStart3, bidiCreateLineBidi.getRunLimit(i19) + lineStart3, bidiCreateLineBidi.getRunLevel(i19) % 2 == 1);
                i19++;
                runCount = i20;
            }
        }
        p425ui.d fVar = z10 ? new p425ui.f(0, aVarArr.length - 1, 1) : new p425ui.d(aVarArr.length - 1, 0, -1);
        int i21 = fVar.f76976a;
        int i22 = fVar.f76977b;
        int i23 = fVar.f76978c;
        if ((i23 <= 0 || i21 > i22) && (i23 >= 0 || i22 > i21)) {
            return -1;
        }
        while (true) {
            o.a aVar = aVarArr[i21];
            boolean z13 = aVar.f152c;
            int iA = aVar.f150a;
            int iD2 = aVar.f151b;
            float f10 = z13 ? fArr[((iD2 - 1) - lineStart) * 2] : fArr[(iA - lineStart) * 2];
            float fA4 = z13 ? a(fArr, iA, lineStart) : a(fArr, iD2 - 1, lineStart);
            boolean z14 = aVar.f152c;
            if (z10) {
                float f11 = rectF.left;
                if (fA4 >= f11) {
                    i11 = i23;
                    float f12 = rectF.right;
                    if (f10 <= f12) {
                        if ((z14 || f11 > f10) && (!z14 || f12 < fA4)) {
                            int i24 = iA;
                            int i25 = iD2;
                            while (true) {
                                i13 = i25;
                                if (i25 - i24 <= 1) {
                                    break;
                                }
                                int i26 = (i13 + i24) / 2;
                                float f13 = fArr[(i26 - lineStart) * 2];
                                if ((z14 || f13 <= rectF.left) && (!z14 || f13 >= rectF.right)) {
                                    i25 = i13;
                                    i24 = i26;
                                } else {
                                    i25 = i26;
                                }
                            }
                            i14 = z14 ? i13 : i24;
                        } else {
                            i14 = iA;
                        }
                        int iC2 = cVar.c(i14);
                        if (iC2 != -1 && (iB = cVar.b(iC2)) < iD2) {
                            if (iB >= iA) {
                                iA = iB;
                            }
                            if (iC2 > iD2) {
                                iC2 = iD2;
                            }
                            aVarArr2 = aVarArr;
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int iC3 = iC2;
                            while (true) {
                                rectF2.left = z14 ? fArr[((iC3 - 1) - lineStart) * 2] : fArr[(iA - lineStart) * 2];
                                rectF2.right = z14 ? a(fArr, iA, lineStart) : a(fArr, iC3 - 1, lineStart);
                                if (((Boolean) c7013a.invoke(rectF2, rectF)).booleanValue()) {
                                    break;
                                }
                                iA = cVar.a(iA);
                                if (iA != -1 && iA < iD2) {
                                    iC3 = cVar.c(iA);
                                    if (iC3 > iD2) {
                                        iC3 = iD2;
                                    }
                                }
                            }
                        }
                        iA = -1;
                        break;
                    }
                } else {
                    i11 = i23;
                }
                aVarArr2 = aVarArr;
                iA = -1;
                break;
            } else {
                i11 = i23;
                aVarArr2 = aVarArr;
                float f14 = rectF.left;
                if (fA4 < f14) {
                    iD2 = -1;
                    break;
                }
                float f15 = rectF.right;
                if (f10 <= f15) {
                    if ((z14 || f15 < fA4) && (!z14 || f14 > f10)) {
                        int i27 = iA;
                        int i28 = iD2;
                        while (i28 - i27 > 1) {
                            int i29 = (i28 + i27) / 2;
                            float f16 = fArr[(i29 - lineStart) * 2];
                            int i30 = i28;
                            if ((z14 || f16 <= rectF.right) && (!z14 || f16 >= rectF.left)) {
                                i28 = i30;
                                i27 = i29;
                            } else {
                                i28 = i29;
                            }
                        }
                        i12 = z14 ? i28 : i27;
                    } else {
                        i12 = iD2 - 1;
                    }
                    int iB2 = cVar.b(i12 + 1);
                    if (iB2 == -1 || (iC = cVar.c(iB2)) <= iA) {
                        iD2 = -1;
                        break;
                    }
                    if (iB2 < iA) {
                        iB2 = iA;
                    }
                    if (iC <= iD2) {
                        iD2 = iC;
                    }
                    RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                    int iB3 = iB2;
                    while (true) {
                        rectF3.left = z14 ? fArr[((iD2 - 1) - lineStart) * 2] : fArr[(iB3 - lineStart) * 2];
                        rectF3.right = z14 ? a(fArr, iB3, lineStart) : a(fArr, iD2 - 1, lineStart);
                        if (((Boolean) c7013a.invoke(rectF3, rectF)).booleanValue()) {
                            break;
                        }
                        iD2 = cVar.d(iD2);
                        if (iD2 == -1 || iD2 <= iA) {
                            iD2 = -1;
                            break;
                        }
                        iB3 = cVar.b(iD2);
                        if (iB3 < iA) {
                            iB3 = iA;
                        }
                    }
                } else {
                    iD2 = -1;
                    break;
                }
                iA = iD2;
            }
            if (iA >= 0) {
                return iA;
            }
            if (i21 == i22) {
                return -1;
            }
            i21 += i11;
            i23 = i11;
            aVarArr = aVarArr2;
        }
    }
}
