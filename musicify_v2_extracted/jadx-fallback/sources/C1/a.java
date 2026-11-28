package C1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends android.text.style.MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1557a;

    public a(float r1) {
            r0 = this;
            r0.<init>()
            r0.f1557a = r1
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r4) {
            r3 = this;
            int r0 = r4.baselineShift
            float r1 = r4.ascent()
            float r3 = r3.f1557a
            float r1 = r1 * r3
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            float r3 = (float) r1
            int r3 = (int) r3
            int r0 = r0 + r3
            r4.baselineShift = r0
            return
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(android.text.TextPaint r4) {
            r3 = this;
            int r0 = r4.baselineShift
            float r1 = r4.ascent()
            float r3 = r3.f1557a
            float r1 = r1 * r3
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            float r3 = (float) r1
            int r3 = (int) r3
            int r0 = r0 + r3
            r4.baselineShift = r0
            return
    }
}
