package A1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {
    static {
            return
    }

    public static android.text.StaticLayout a(java.lang.CharSequence r1, android.text.TextPaint r2, int r3, int r4, android.text.TextDirectionHeuristic r5, android.text.Layout.Alignment r6, int r7, android.text.TextUtils.TruncateAt r8, int r9, int r10, boolean r11, int r12, int r13, int r14, int r15) {
            if (r4 < 0) goto L3
            goto L8
        L3:
            java.lang.String r0 = "invalid start value"
            F1.a.a(r0)
        L8:
            int r0 = r1.length()
            if (r4 < 0) goto L11
            if (r4 > r0) goto L11
            goto L16
        L11:
            java.lang.String r0 = "invalid end value"
            F1.a.a(r0)
        L16:
            if (r7 < 0) goto L19
            goto L1e
        L19:
            java.lang.String r0 = "invalid maxLines value"
            F1.a.a(r0)
        L1e:
            if (r3 < 0) goto L21
            goto L26
        L21:
            java.lang.String r0 = "invalid width value"
            F1.a.a(r0)
        L26:
            if (r9 < 0) goto L29
            goto L2e
        L29:
            java.lang.String r0 = "invalid ellipsizedWidth value"
            F1.a.a(r0)
        L2e:
            r0 = 0
            android.text.StaticLayout$Builder r1 = android.text.StaticLayout.Builder.obtain(r1, r0, r4, r2, r3)
            r1.setTextDirection(r5)
            r1.setAlignment(r6)
            r1.setMaxLines(r7)
            r1.setEllipsize(r8)
            r1.setEllipsizedWidth(r9)
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            r1.setLineSpacing(r2, r3)
            r1.setIncludePad(r11)
            r1.setBreakStrategy(r12)
            r1.setHyphenationFrequency(r15)
            r2 = 0
            r1.setIndents(r2, r2)
            int r2 = android.os.Build.VERSION.SDK_INT
            r1.setJustificationMode(r10)
            r3 = 1
            r1.setUseLineSpacingFromFallbacks(r3)
            r3 = 33
            if (r2 < r3) goto L75
            android.graphics.text.LineBreakConfig$Builder r3 = A1.y.a()
            android.graphics.text.LineBreakConfig$Builder r3 = A1.u.a(r3, r13)
            android.graphics.text.LineBreakConfig$Builder r3 = A1.v.a(r3, r14)
            android.graphics.text.LineBreakConfig r3 = A1.w.a(r3)
            A1.x.a(r1, r3)
        L75:
            r3 = 35
            if (r2 < r3) goto L7c
            A1.z.a(r1)
        L7c:
            android.text.StaticLayout r1 = r1.build()
            return r1
    }
}
