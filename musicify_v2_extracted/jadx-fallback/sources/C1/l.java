package C1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends android.text.style.CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1590b;

    public l(boolean r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f1589a = r1
            r0.f1590b = r2
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r2) {
            r1 = this;
            boolean r0 = r1.f1589a
            r2.setUnderlineText(r0)
            boolean r1 = r1.f1590b
            r2.setStrikeThruText(r1)
            return
    }
}
