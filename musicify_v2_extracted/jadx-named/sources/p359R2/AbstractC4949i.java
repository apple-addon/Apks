package p359R2;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import p380S2.C5724a;
import p649g1.C18623c;

/* JADX INFO: renamed from: R2.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4949i extends ReplacementSpan {

    /* JADX INFO: renamed from: b */
    public final C4954n f16659b;

    /* JADX INFO: renamed from: a */
    public final Paint.FontMetricsInt f16658a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c */
    public short f16660c = -1;

    /* JADX INFO: renamed from: d */
    public float f16661d = 1.0f;

    public AbstractC4949i(C4954n c4954n) {
        C18623c.m24751f(c4954n, "rasterizer cannot be null");
        this.f16659b = c4954n;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f16658a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        C4954n c4954n = this.f16659b;
        C5724a c5724aM7196b = c4954n.m7196b();
        int iM8292a = c5724aM7196b.m8292a(14);
        this.f16661d = fAbs / (iM8292a != 0 ? c5724aM7196b.f19344b.getShort(iM8292a + c5724aM7196b.f19343a) : (short) 0);
        C5724a c5724aM7196b2 = c4954n.m7196b();
        int iM8292a2 = c5724aM7196b2.m8292a(14);
        if (iM8292a2 != 0) {
            c5724aM7196b2.f19344b.getShort(iM8292a2 + c5724aM7196b2.f19343a);
        }
        C5724a c5724aM7196b3 = c4954n.m7196b();
        int iM8292a3 = c5724aM7196b3.m8292a(12);
        short s10 = (short) ((iM8292a3 != 0 ? c5724aM7196b3.f19344b.getShort(iM8292a3 + c5724aM7196b3.f19343a) : (short) 0) * this.f16661d);
        this.f16660c = s10;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s10;
    }
}
