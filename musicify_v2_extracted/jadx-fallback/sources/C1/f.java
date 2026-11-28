package C1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends android.text.style.MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1561a;

    public f(float r1) {
            r0 = this;
            r0.<init>()
            r0.f1561a = r1
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r3) {
            r2 = this;
            float r0 = r3.getTextSize()
            float r1 = r3.getTextScaleX()
            float r1 = r1 * r0
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto Lf
            return
        Lf:
            float r2 = r2.f1561a
            float r2 = r2 / r1
            r3.setLetterSpacing(r2)
            return
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(android.text.TextPaint r3) {
            r2 = this;
            float r0 = r3.getTextSize()
            float r1 = r3.getTextScaleX()
            float r1 = r1 * r0
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto Lf
            return
        Lf:
            float r2 = r2.f1561a
            float r2 = r2 / r1
            r3.setLetterSpacing(r2)
            return
    }
}
