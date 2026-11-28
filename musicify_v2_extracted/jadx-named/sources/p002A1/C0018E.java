package p002A1;

import android.graphics.RectF;
import android.text.Layout;
import java.text.Bidi;
import p023B1.InterfaceC0218c;
import p110F1.C1235a;
import p902ui.C23533d;
import p902ui.C23535f;
import p985z1.C25668a;

/* JADX INFO: renamed from: A1.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0018E {
    /* JADX INFO: renamed from: a */
    public static final float m68a(float[] fArr, int i10, int i11) {
        return fArr[((i10 - i11) * 2) + 1];
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0266 A[EDGE_INSN: B:145:0x0266->B:172:0x02c2 BREAK  A[LOOP:5: B:155:0x0282->B:207:0x0282]] */
    /* JADX INFO: renamed from: b */
    public static final int m69b(C0017D c0017d, Layout layout, C0034o c0034o, int i10, RectF rectF, InterfaceC0218c interfaceC0218c, C25668a c25668a, boolean z10) {
        C0034o.a[] aVarArr;
        int i11;
        C0034o.a[] aVarArr2;
        int i12;
        int iMo426c;
        int i13;
        int i14;
        int iMo425b;
        Bidi bidiCreateLineBidi;
        float fM109a;
        float fM109a2;
        float fM109a3;
        int lineTop = layout.getLineTop(i10);
        int lineBottom = layout.getLineBottom(i10);
        int lineStart = layout.getLineStart(i10);
        int lineEnd = layout.getLineEnd(i10);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i15 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i15];
        Layout layout2 = c0017d.f84f;
        int lineStart2 = layout2.getLineStart(i10);
        int iM63f = c0017d.m63f(i10);
        if (i15 < (iM63f - lineStart2) * 2) {
            C1235a.m2146a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        C0032m c0032m = new C0032m(c0017d);
        boolean z11 = false;
        boolean z12 = layout2.getParagraphDirection(i10) == 1;
        int i16 = 0;
        while (lineStart2 < iM63f) {
            boolean zIsRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z12 && !zIsRtlCharAt) {
                fM109a = c0032m.m109a(z11, z11, true, lineStart2);
                fM109a3 = c0032m.m109a(true, true, true, lineStart2 + 1);
            } else if (z12 && zIsRtlCharAt) {
                fM109a3 = c0032m.m109a(false, false, false, lineStart2);
                fM109a = c0032m.m109a(true, true, false, lineStart2 + 1);
            } else {
                if (zIsRtlCharAt) {
                    fM109a2 = c0032m.m109a(false, false, true, lineStart2);
                    fM109a = c0032m.m109a(true, true, true, lineStart2 + 1);
                } else {
                    fM109a = c0032m.m109a(false, false, false, lineStart2);
                    fM109a2 = c0032m.m109a(true, true, false, lineStart2 + 1);
                }
                fM109a3 = fM109a2;
            }
            fArr[i16] = fM109a;
            fArr[i16 + 1] = fM109a3;
            i16 += 2;
            lineStart2++;
            z12 = z12;
            z11 = false;
        }
        Layout layout3 = c0034o.f106a;
        int lineStart3 = layout3.getLineStart(i10);
        int lineEnd2 = layout3.getLineEnd(i10);
        int iM114d = c0034o.m114d(lineStart3, false);
        int iM115e = c0034o.m115e(iM114d);
        int i17 = lineStart3 - iM115e;
        int i18 = lineEnd2 - iM115e;
        Bidi bidiM111a = c0034o.m111a(iM114d);
        if (bidiM111a == null || (bidiCreateLineBidi = bidiM111a.createLineBidi(i17, i18)) == null) {
            aVarArr = new C0034o.a[]{new C0034o.a(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            aVarArr = new C0034o.a[runCount];
            int i19 = 0;
            while (i19 < runCount) {
                int i20 = runCount;
                aVarArr[i19] = new C0034o.a(bidiCreateLineBidi.getRunStart(i19) + lineStart3, bidiCreateLineBidi.getRunLimit(i19) + lineStart3, bidiCreateLineBidi.getRunLevel(i19) % 2 == 1);
                i19++;
                runCount = i20;
            }
        }
        C23533d c23535f = z10 ? new C23535f(0, aVarArr.length - 1, 1) : new C23533d(aVarArr.length - 1, 0, -1);
        int i21 = c23535f.f78732a;
        int i22 = c23535f.f78733b;
        int i23 = c23535f.f78734c;
        if ((i23 <= 0 || i21 > i22) && (i23 >= 0 || i22 > i21)) {
            return -1;
        }
        while (true) {
            C0034o.a aVar = aVarArr[i21];
            boolean z13 = aVar.f113c;
            int iMo424a = aVar.f111a;
            int iMo427d = aVar.f112b;
            float f10 = z13 ? fArr[((iMo427d - 1) - lineStart) * 2] : fArr[(iMo424a - lineStart) * 2];
            float fM68a = z13 ? m68a(fArr, iMo424a, lineStart) : m68a(fArr, iMo427d - 1, lineStart);
            boolean z14 = aVar.f113c;
            if (z10) {
                float f11 = rectF.left;
                if (fM68a >= f11) {
                    i11 = i23;
                    float f12 = rectF.right;
                    if (f10 <= f12) {
                        if ((z14 || f11 > f10) && (!z14 || f12 < fM68a)) {
                            int i24 = iMo424a;
                            int i25 = iMo427d;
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
                            i14 = iMo424a;
                        }
                        int iMo426c2 = interfaceC0218c.mo426c(i14);
                        if (iMo426c2 != -1 && (iMo425b = interfaceC0218c.mo425b(iMo426c2)) < iMo427d) {
                            if (iMo425b >= iMo424a) {
                                iMo424a = iMo425b;
                            }
                            if (iMo426c2 > iMo427d) {
                                iMo426c2 = iMo427d;
                            }
                            aVarArr2 = aVarArr;
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int iMo426c3 = iMo426c2;
                            while (true) {
                                rectF2.left = z14 ? fArr[((iMo426c3 - 1) - lineStart) * 2] : fArr[(iMo424a - lineStart) * 2];
                                rectF2.right = z14 ? m68a(fArr, iMo424a, lineStart) : m68a(fArr, iMo426c3 - 1, lineStart);
                                if (((Boolean) c25668a.invoke(rectF2, rectF)).booleanValue()) {
                                    break;
                                }
                                iMo424a = interfaceC0218c.mo424a(iMo424a);
                                if (iMo424a != -1 && iMo424a < iMo427d) {
                                    iMo426c3 = interfaceC0218c.mo426c(iMo424a);
                                    if (iMo426c3 > iMo427d) {
                                        iMo426c3 = iMo427d;
                                    }
                                }
                            }
                        }
                        iMo424a = -1;
                        break;
                    }
                } else {
                    i11 = i23;
                }
                aVarArr2 = aVarArr;
                iMo424a = -1;
                break;
            } else {
                i11 = i23;
                aVarArr2 = aVarArr;
                float f14 = rectF.left;
                if (fM68a < f14) {
                    iMo427d = -1;
                    break;
                }
                float f15 = rectF.right;
                if (f10 <= f15) {
                    if ((z14 || f15 < fM68a) && (!z14 || f14 > f10)) {
                        int i27 = iMo424a;
                        int i28 = iMo427d;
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
                        i12 = iMo427d - 1;
                    }
                    int iMo425b2 = interfaceC0218c.mo425b(i12 + 1);
                    if (iMo425b2 == -1 || (iMo426c = interfaceC0218c.mo426c(iMo425b2)) <= iMo424a) {
                        iMo427d = -1;
                        break;
                    }
                    if (iMo425b2 < iMo424a) {
                        iMo425b2 = iMo424a;
                    }
                    if (iMo426c <= iMo427d) {
                        iMo427d = iMo426c;
                    }
                    RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                    int iMo425b3 = iMo425b2;
                    while (true) {
                        rectF3.left = z14 ? fArr[((iMo427d - 1) - lineStart) * 2] : fArr[(iMo425b3 - lineStart) * 2];
                        rectF3.right = z14 ? m68a(fArr, iMo425b3, lineStart) : m68a(fArr, iMo427d - 1, lineStart);
                        if (((Boolean) c25668a.invoke(rectF3, rectF)).booleanValue()) {
                            break;
                        }
                        iMo427d = interfaceC0218c.mo427d(iMo427d);
                        if (iMo427d == -1 || iMo427d <= iMo424a) {
                            iMo427d = -1;
                            break;
                        }
                        iMo425b3 = interfaceC0218c.mo425b(iMo427d);
                        if (iMo425b3 < iMo424a) {
                            iMo425b3 = iMo424a;
                        }
                    }
                } else {
                    iMo427d = -1;
                    break;
                }
                iMo424a = iMo427d;
            }
            if (iMo424a >= 0) {
                return iMo424a;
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
