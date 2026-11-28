package p045C1;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import p110F1.C1235a;

/* JADX INFO: renamed from: C1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0469h implements LineHeightSpan {

    /* JADX INFO: renamed from: a */
    public final float f1554a;

    /* JADX INFO: renamed from: b */
    public final int f1555b;

    /* JADX INFO: renamed from: c */
    public final boolean f1556c;

    /* JADX INFO: renamed from: d */
    public final boolean f1557d;

    /* JADX INFO: renamed from: e */
    public final float f1558e;

    /* JADX INFO: renamed from: f */
    public final int f1559f;

    /* JADX INFO: renamed from: g */
    public int f1560g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h */
    public int f1561h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i */
    public int f1562i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j */
    public int f1563j = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: k */
    public int f1564k;

    /* JADX INFO: renamed from: l */
    public int f1565l;

    public C0469h(float f10, int i10, boolean z10, boolean z11, float f11, int i11) {
        this.f1554a = f10;
        this.f1555b = i10;
        this.f1556c = z10;
        this.f1557d = z11;
        this.f1558e = f11;
        this.f1559f = i11;
        if ((0.0f > f11 || f11 > 1.0f) && f11 != -1.0f) {
            C1235a.m2148c("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fontMetricsInt) {
        double dCeil;
        int i14 = fontMetricsInt.descent;
        int i15 = fontMetricsInt.ascent;
        if (i14 - i15 <= 0) {
            return;
        }
        boolean z10 = i10 == 0;
        boolean z11 = i11 == this.f1555b;
        int i16 = this.f1559f;
        boolean z12 = this.f1557d;
        boolean z13 = this.f1556c;
        if (z10 && z11 && z13 && z12 && i16 != 2) {
            return;
        }
        if (this.f1560g == Integer.MIN_VALUE) {
            int i17 = i14 - i15;
            int iCeil = (int) Math.ceil(this.f1554a);
            int i18 = iCeil - i17;
            if (i16 != 1 || i18 > 0) {
                float fAbs = this.f1558e;
                if (fAbs == -1.0f) {
                    fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                }
                if (i18 <= 0) {
                    dCeil = Math.ceil(i18 * fAbs);
                } else {
                    dCeil = Math.ceil((1.0f - fAbs) * i18);
                }
                int i19 = (int) dCeil;
                int i20 = fontMetricsInt.descent;
                int i21 = i19 + i20;
                this.f1562i = i21;
                int i22 = i21 - iCeil;
                this.f1561h = i22;
                if (i16 == 0 || i18 >= 0) {
                    if (z13) {
                        i22 = fontMetricsInt.ascent;
                    }
                    this.f1560g = i22;
                    if (z12) {
                        i21 = i20;
                    }
                    this.f1563j = i21;
                    this.f1564k = fontMetricsInt.ascent - i22;
                    this.f1565l = i21 - i20;
                } else if (i16 == 2) {
                    this.f1560g = z13 ? Math.max(fontMetricsInt.ascent, i22) : Math.min(fontMetricsInt.ascent, i22);
                    this.f1563j = z12 ? Math.min(fontMetricsInt.descent, this.f1562i) : Math.max(fontMetricsInt.descent, this.f1562i);
                    this.f1564k = 0;
                    this.f1565l = 0;
                }
            } else {
                int i23 = fontMetricsInt.ascent;
                this.f1561h = i23;
                int i24 = fontMetricsInt.descent;
                this.f1562i = i24;
                this.f1560g = i23;
                this.f1563j = i24;
                this.f1564k = 0;
                this.f1565l = 0;
            }
        }
        fontMetricsInt.ascent = z10 ? this.f1560g : this.f1561h;
        fontMetricsInt.descent = z11 ? this.f1563j : this.f1562i;
    }
}
