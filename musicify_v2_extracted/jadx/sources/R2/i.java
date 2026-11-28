package R2;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f16458b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f16457a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short f16459c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f16460d = 1.0f;

    public i(n nVar) {
        p133g1.c.f(nVar, "rasterizer cannot be null");
        this.f16458b = nVar;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f16457a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        n nVar = this.f16458b;
        S2.a aVarB = nVar.b();
        int iA = aVarB.a(14);
        this.f16460d = fAbs / (iA != 0 ? aVarB.f19099b.getShort(iA + aVarB.f19098a) : (short) 0);
        S2.a aVarB2 = nVar.b();
        int iA2 = aVarB2.a(14);
        if (iA2 != 0) {
            aVarB2.f19099b.getShort(iA2 + aVarB2.f19098a);
        }
        S2.a aVarB3 = nVar.b();
        int iA3 = aVarB3.a(12);
        short s10 = (short) ((iA3 != 0 ? aVarB3.f19099b.getShort(iA3 + aVarB3.f19098a) : (short) 0) * this.f16460d);
        this.f16459c = s10;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s10;
    }
}
