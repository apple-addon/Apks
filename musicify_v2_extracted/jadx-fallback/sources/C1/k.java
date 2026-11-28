package C1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends android.text.style.MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1588a;

    public k(float r1) {
            r0 = this;
            r0.<init>()
            r0.f1588a = r1
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r2) {
            r1 = this;
            float r0 = r2.getTextSkewX()
            float r1 = r1.f1588a
            float r0 = r0 + r1
            r2.setTextSkewX(r0)
            return
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(android.text.TextPaint r2) {
            r1 = this;
            float r0 = r2.getTextSkewX()
            float r1 = r1.f1588a
            float r0 = r0 + r1
            r2.setTextSkewX(r0)
            return
    }
}
