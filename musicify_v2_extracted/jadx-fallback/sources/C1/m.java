package C1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m extends android.text.style.MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Typeface f1591a;

    public m(android.graphics.Typeface r1) {
            r0 = this;
            r0.<init>()
            r0.f1591a = r1
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r1) {
            r0 = this;
            android.graphics.Typeface r0 = r0.f1591a
            r1.setTypeface(r0)
            return
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(android.text.TextPaint r1) {
            r0 = this;
            android.graphics.Typeface r0 = r0.f1591a
            r1.setTypeface(r0)
            return
    }
}
