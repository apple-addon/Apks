package R2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements android.text.Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.text.Spannable f16479b;

    public p(android.text.Spannable r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f16478a = r0
            r1.f16479b = r2
            return
    }

    @Override // java.lang.CharSequence
    public final char charAt(int r1) {
            r0 = this;
            android.text.Spannable r0 = r0.f16479b
            char r0 = r0.charAt(r1)
            return r0
    }

    @Override // java.lang.CharSequence
    public final java.util.stream.IntStream chars() {
            r0 = this;
            android.text.Spannable r0 = r0.f16479b
            java.util.stream.IntStream r0 = r0.chars()
            return r0
    }

    @Override // java.lang.CharSequence
    public final java.util.stream.IntStream codePoints() {
            r0 = this;
            android.text.Spannable r0 = r0.f16479b
            java.util.stream.IntStream r0 = r0.codePoints()
            return r0
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(java.lang.Object r1) {
            r0 = this;
            android.text.Spannable r0 = r0.f16479b
            int r0 = r0.getSpanEnd(r1)
            return r0
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(java.lang.Object r1) {
            r0 = this;
            android.text.Spannable r0 = r0.f16479b
            int r0 = r0.getSpanFlags(r1)
            return r0
    }

    @Override // android.text.Spanned
    public final int getSpanStart(java.lang.Object r1) {
            r0 = this;
            android.text.Spannable r0 = r0.f16479b
            int r0 = r0.getSpanStart(r1)
            return r0
    }

    @Override // android.text.Spanned
    public final <T> T[] getSpans(int r1, int r2, java.lang.Class<T> r3) {
            r0 = this;
            android.text.Spannable r0 = r0.f16479b
            java.lang.Object[] r0 = r0.getSpans(r1, r2, r3)
            return r0
    }

    @Override // java.lang.CharSequence
    public final int length() {
            r0 = this;
            android.text.Spannable r0 = r0.f16479b
            int r0 = r0.length()
            return r0
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int r1, int r2, java.lang.Class r3) {
            r0 = this;
            android.text.Spannable r0 = r0.f16479b
            int r0 = r0.nextSpanTransition(r1, r2, r3)
            return r0
    }

    @Override // android.text.Spannable
    public final void removeSpan(java.lang.Object r3) {
            r2 = this;
            android.text.Spannable r0 = r2.f16479b
            boolean r1 = r2.f16478a
            if (r1 != 0) goto L15
            boolean r1 = r0 instanceof android.text.PrecomputedText
            if (r1 != 0) goto Le
            boolean r1 = r0 instanceof p430v2.b
            if (r1 == 0) goto L15
        Le:
            android.text.SpannableString r1 = new android.text.SpannableString
            r1.<init>(r0)
            r2.f16479b = r1
        L15:
            r0 = 1
            r2.f16478a = r0
            android.text.Spannable r2 = r2.f16479b
            r2.removeSpan(r3)
            return
    }

    @Override // android.text.Spannable
    public final void setSpan(java.lang.Object r3, int r4, int r5, int r6) {
            r2 = this;
            android.text.Spannable r0 = r2.f16479b
            boolean r1 = r2.f16478a
            if (r1 != 0) goto L15
            boolean r1 = r0 instanceof android.text.PrecomputedText
            if (r1 != 0) goto Le
            boolean r1 = r0 instanceof p430v2.b
            if (r1 == 0) goto L15
        Le:
            android.text.SpannableString r1 = new android.text.SpannableString
            r1.<init>(r0)
            r2.f16479b = r1
        L15:
            r0 = 1
            r2.f16478a = r0
            android.text.Spannable r2 = r2.f16479b
            r2.setSpan(r3, r4, r5, r6)
            return
    }

    @Override // java.lang.CharSequence
    public final java.lang.CharSequence subSequence(int r1, int r2) {
            r0 = this;
            android.text.Spannable r0 = r0.f16479b
            java.lang.CharSequence r0 = r0.subSequence(r1, r2)
            return r0
    }

    @Override // java.lang.CharSequence
    public final java.lang.String toString() {
            r0 = this;
            android.text.Spannable r0 = r0.f16479b
            java.lang.String r0 = r0.toString()
            return r0
    }
}
