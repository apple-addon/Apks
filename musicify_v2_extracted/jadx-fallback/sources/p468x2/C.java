package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends x2.E.b<java.lang.CharSequence> {
    @Override // x2.E.b
    public final java.lang.CharSequence a(android.view.View r1) {
            r0 = this;
            java.lang.CharSequence r0 = x2.E.j.b(r1)
            return r0
    }

    @Override // x2.E.b
    public final void b(android.view.View r1, java.lang.CharSequence r2) {
            r0 = this;
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            x2.E.j.d(r1, r2)
            return
    }

    @Override // x2.E.b
    public final boolean d(java.lang.CharSequence r1, java.lang.CharSequence r2) {
            r0 = this;
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r0 = android.text.TextUtils.equals(r1, r2)
            r0 = r0 ^ 1
            return r0
    }
}
