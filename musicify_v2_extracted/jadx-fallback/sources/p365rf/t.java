package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.CharSequence f75108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.text.TextPaint f75109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f75111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.text.Layout.Alignment f75112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f75113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f75114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f75115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f75116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f75117j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f75118k;
    public android.text.TextUtils.TruncateAt l;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.lang.Exception {
    }

    public t(java.lang.CharSequence r1, android.text.TextPaint r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f75108a = r1
            r0.f75109b = r2
            r0.f75110c = r3
            int r1 = r1.length()
            r0.f75111d = r1
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL
            r0.f75112e = r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0.f75113f = r1
            r1 = 0
            r0.f75114g = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.f75115h = r1
            r1 = 1
            r0.f75116i = r1
            r0.f75117j = r1
            r1 = 0
            r0.l = r1
            return
    }

    public final android.text.StaticLayout a() throws rf.t.a {
            r7 = this;
            java.lang.CharSequence r0 = r7.f75108a
            if (r0 != 0) goto L8
            java.lang.String r0 = ""
            r7.f75108a = r0
        L8:
            r0 = 0
            int r1 = r7.f75110c
            int r1 = java.lang.Math.max(r0, r1)
            java.lang.CharSequence r2 = r7.f75108a
            int r3 = r7.f75113f
            android.text.TextPaint r4 = r7.f75109b
            r5 = 1
            if (r3 != r5) goto L1f
            float r3 = (float) r1
            android.text.TextUtils$TruncateAt r6 = r7.l
            java.lang.CharSequence r2 = android.text.TextUtils.ellipsize(r2, r4, r3, r6)
        L1f:
            int r3 = r2.length()
            int r6 = r7.f75111d
            int r3 = java.lang.Math.min(r3, r6)
            r7.f75111d = r3
            boolean r6 = r7.f75118k
            if (r6 == 0) goto L37
            int r6 = r7.f75113f
            if (r6 != r5) goto L37
            android.text.Layout$Alignment r6 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            r7.f75112e = r6
        L37:
            android.text.StaticLayout$Builder r0 = android.text.StaticLayout.Builder.obtain(r2, r0, r3, r4, r1)
            android.text.Layout$Alignment r1 = r7.f75112e
            r0.setAlignment(r1)
            boolean r1 = r7.f75117j
            r0.setIncludePad(r1)
            boolean r1 = r7.f75118k
            if (r1 == 0) goto L4c
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.RTL
            goto L4e
        L4c:
            android.text.TextDirectionHeuristic r1 = android.text.TextDirectionHeuristics.LTR
        L4e:
            r0.setTextDirection(r1)
            android.text.TextUtils$TruncateAt r1 = r7.l
            if (r1 == 0) goto L58
            r0.setEllipsize(r1)
        L58:
            int r1 = r7.f75113f
            r0.setMaxLines(r1)
            float r1 = r7.f75114g
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 != 0) goto L6c
            float r2 = r7.f75115h
            r3 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L71
        L6c:
            float r2 = r7.f75115h
            r0.setLineSpacing(r1, r2)
        L71:
            int r1 = r7.f75113f
            if (r1 <= r5) goto L7a
            int r7 = r7.f75116i
            r0.setHyphenationFrequency(r7)
        L7a:
            android.text.StaticLayout r7 = r0.build()
            return r7
    }
}
