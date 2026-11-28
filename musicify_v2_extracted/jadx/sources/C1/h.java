package C1;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements LineHeightSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f1567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1569g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1570h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1571i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1572j = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1573k;
    public int l;

    public h(float f10, int i10, boolean z10, boolean z11, float f11, int i11) {
        this.f1563a = f10;
        this.f1564b = i10;
        this.f1565c = z10;
        this.f1566d = z11;
        this.f1567e = f11;
        this.f1568f = i11;
        if ((0.0f > f11 || f11 > 1.0f) && f11 != -1.0f) {
            F1.a.c("topRatio should be in [0..1] range or -1");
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
        boolean z11 = i11 == this.f1564b;
        int i16 = this.f1568f;
        boolean z12 = this.f1566d;
        boolean z13 = this.f1565c;
        if (z10 && z11 && z13 && z12 && i16 != 2) {
            return;
        }
        if (this.f1569g == Integer.MIN_VALUE) {
            int i17 = i14 - i15;
            int iCeil = (int) Math.ceil(this.f1563a);
            int i18 = iCeil - i17;
            if (i16 != 1 || i18 > 0) {
                float fAbs = this.f1567e;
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
                this.f1571i = i21;
                int i22 = i21 - iCeil;
                this.f1570h = i22;
                if (i16 == 0 || i18 >= 0) {
                    if (z13) {
                        i22 = fontMetricsInt.ascent;
                    }
                    this.f1569g = i22;
                    if (z12) {
                        i21 = i20;
                    }
                    this.f1572j = i21;
                    this.f1573k = fontMetricsInt.ascent - i22;
                    this.l = i21 - i20;
                } else if (i16 == 2) {
                    this.f1569g = z13 ? Math.max(fontMetricsInt.ascent, i22) : Math.min(fontMetricsInt.ascent, i22);
                    this.f1572j = z12 ? Math.min(fontMetricsInt.descent, this.f1571i) : Math.max(fontMetricsInt.descent, this.f1571i);
                    this.f1573k = 0;
                    this.l = 0;
                }
            } else {
                int i23 = fontMetricsInt.ascent;
                this.f1570h = i23;
                int i24 = fontMetricsInt.descent;
                this.f1571i = i24;
                this.f1569g = i23;
                this.f1572j = i24;
                this.f1573k = 0;
                this.l = 0;
            }
        }
        fontMetricsInt.ascent = z10 ? this.f1569g : this.f1570h;
        fontMetricsInt.descent = z11 ? this.f1572j : this.f1571i;
    }
}
