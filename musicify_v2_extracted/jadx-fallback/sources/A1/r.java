package A1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final android.graphics.Rect a(android.text.TextPaint r12, java.lang.CharSequence r13, int r14, int r15) {
            boolean r0 = r13 instanceof android.text.Spanned
            if (r0 == 0) goto L68
            r0 = r13
            android.text.Spanned r0 = (android.text.Spanned) r0
            int r1 = r14 + (-1)
            java.lang.Class<android.text.style.MetricAffectingSpan> r2 = android.text.style.MetricAffectingSpan.class
            int r1 = r0.nextSpanTransition(r1, r15, r2)
            if (r1 == r15) goto L68
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            android.text.TextPaint r4 = new android.text.TextPaint
            r4.<init>()
        L20:
            if (r14 >= r15) goto L67
            int r5 = r0.nextSpanTransition(r14, r15, r2)
            java.lang.Object[] r6 = r0.getSpans(r14, r5, r2)
            android.text.style.MetricAffectingSpan[] r6 = (android.text.style.MetricAffectingSpan[]) r6
            r4.set(r12)
            int r7 = r6.length
            r8 = 0
        L31:
            if (r8 >= r7) goto L45
            r9 = r6[r8]
            int r10 = r0.getSpanStart(r9)
            int r11 = r0.getSpanEnd(r9)
            if (r10 == r11) goto L42
            r9.updateMeasureState(r4)
        L42:
            int r8 = r8 + 1
            goto L31
        L45:
            r4.getTextBounds(r13, r14, r5, r3)
            int r14 = r1.right
            int r6 = r3.width()
            int r6 = r6 + r14
            r1.right = r6
            int r14 = r1.top
            int r6 = r3.top
            int r14 = java.lang.Math.min(r14, r6)
            r1.top = r14
            int r14 = r1.bottom
            int r6 = r3.bottom
            int r14 = java.lang.Math.max(r14, r6)
            r1.bottom = r14
            r14 = r5
            goto L20
        L67:
            return r1
        L68:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r12.getTextBounds(r13, r14, r15, r0)
            return r0
    }
}
