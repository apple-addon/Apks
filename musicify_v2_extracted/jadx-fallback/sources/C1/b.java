package C1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends android.text.style.MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f1558a;

    public b(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f1558a = r1
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r1) {
            r0 = this;
            java.lang.String r0 = r0.f1558a
            r1.setFontFeatureSettings(r0)
            return
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(android.text.TextPaint r1) {
            r0 = this;
            java.lang.String r0 = r0.f1558a
            r1.setFontFeatureSettings(r0)
            return
    }
}
