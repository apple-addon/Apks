package C1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends android.text.style.CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1587d;

    public j(int r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f1584a = r1
            r0.f1585b = r2
            r0.f1586c = r3
            r0.f1587d = r4
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r4) {
            r3 = this;
            float r0 = r3.f1586c
            int r1 = r3.f1584a
            float r2 = r3.f1587d
            float r3 = r3.f1585b
            r4.setShadowLayer(r2, r3, r0, r1)
            return
    }
}
