package C1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements android.text.style.LeadingMarginSpan {
    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(android.graphics.Canvas r1, android.graphics.Paint r2, int r3, int r4, int r5, int r6, int r7, java.lang.CharSequence r8, int r9, int r10, boolean r11, android.text.Layout r12) {
            r0 = this;
            if (r12 == 0) goto L2d
            if (r2 == 0) goto L2d
            int r0 = r12.getLineForOffset(r9)
            int r3 = r12.getLineCount()
            int r3 = r3 + (-1)
            if (r0 != r3) goto L2d
            java.lang.ThreadLocal<A1.C> r3 = A1.F.f135a
            int r3 = r12.getEllipsisCount(r0)
            if (r3 <= 0) goto L2d
            float r3 = C1.d.a(r12, r0, r2)
            float r0 = C1.d.b(r12, r0, r2)
            float r0 = r0 + r3
            r2 = 0
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 != 0) goto L27
            return
        L27:
            kotlin.jvm.internal.l.d(r1)
            r1.translate(r0, r2)
        L2d:
            return
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean r1) {
            r0 = this;
            r0 = 0
            return r0
    }
}
