package C1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements android.text.style.LineHeightSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1562a;

    public g(float r1) {
            r0 = this;
            r0.<init>()
            r0.f1562a = r1
            return
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(java.lang.CharSequence r1, int r2, int r3, int r4, int r5, android.graphics.Paint.FontMetricsInt r6) {
            r0 = this;
            int r1 = r6.descent
            int r2 = r6.ascent
            int r1 = r1 - r2
            if (r1 > 0) goto L8
            return
        L8:
            float r0 = r0.f1562a
            double r2 = (double) r0
            double r2 = java.lang.Math.ceil(r2)
            float r0 = (float) r2
            int r0 = (int) r0
            float r2 = (float) r0
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 * r3
            float r1 = (float) r1
            float r2 = r2 / r1
            int r1 = r6.descent
            double r3 = (double) r1
            double r1 = (double) r2
            double r3 = r3 * r1
            double r1 = java.lang.Math.ceil(r3)
            int r1 = (int) r1
            r6.descent = r1
            int r1 = r1 - r0
            r6.ascent = r1
            return
    }
}
