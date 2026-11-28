package B1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements B1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f777b;

    public b() {
            r4 = this;
            r4.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.f776a = r0
            r0 = 5
            float[] r1 = new float[r0]
            r2 = 0
        Le:
            if (r2 >= r0) goto L17
            r3 = 2143289344(0x7fc00000, float:NaN)
            r1[r2] = r3
            int r2 = r2 + 1
            goto Le
        L17:
            r4.f777b = r1
            return
    }

    public b(java.lang.CharSequence r1, android.text.TextPaint r2) {
            r0 = this;
            r0.<init>()
            r0.f776a = r1
            r0.f777b = r2
            return
    }

    @Override // B1.c
    public int a(int r9) {
            r8 = this;
            java.lang.Object r0 = r8.f776a
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r4 = r2.length()
            java.lang.Object r0 = r8.f777b
            r1 = r0
            android.text.TextPaint r1 = (android.text.TextPaint) r1
            r3 = 0
            r5 = 0
            r7 = 0
            r6 = r9
            int r6 = r1.getTextRunCursor(r2, r3, r4, r5, r6, r7)
            r9 = -1
            if (r6 != r9) goto L1a
            goto L2c
        L1a:
            int r4 = r2.length()
            java.lang.Object r8 = r8.f777b
            r1 = r8
            android.text.TextPaint r1 = (android.text.TextPaint) r1
            r3 = 0
            r5 = 0
            r7 = 0
            int r8 = r1.getTextRunCursor(r2, r3, r4, r5, r6, r7)
            if (r8 != r9) goto L2d
        L2c:
            return r9
        L2d:
            return r6
    }

    @Override // B1.c
    public int b(int r9) {
            r8 = this;
            java.lang.Object r0 = r8.f776a
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r4 = r2.length()
            java.lang.Object r8 = r8.f777b
            r1 = r8
            android.text.TextPaint r1 = (android.text.TextPaint) r1
            r3 = 0
            r5 = 0
            r7 = 2
            r6 = r9
            int r8 = r1.getTextRunCursor(r2, r3, r4, r5, r6, r7)
            return r8
    }

    @Override // B1.c
    public int c(int r9) {
            r8 = this;
            java.lang.Object r0 = r8.f776a
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r4 = r2.length()
            java.lang.Object r8 = r8.f777b
            r1 = r8
            android.text.TextPaint r1 = (android.text.TextPaint) r1
            r3 = 0
            r5 = 0
            r7 = 0
            r6 = r9
            int r8 = r1.getTextRunCursor(r2, r3, r4, r5, r6, r7)
            return r8
    }

    @Override // B1.c
    public int d(int r9) {
            r8 = this;
            java.lang.Object r0 = r8.f776a
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r4 = r2.length()
            java.lang.Object r0 = r8.f777b
            r1 = r0
            android.text.TextPaint r1 = (android.text.TextPaint) r1
            r3 = 0
            r5 = 0
            r7 = 2
            r6 = r9
            int r6 = r1.getTextRunCursor(r2, r3, r4, r5, r6, r7)
            r9 = -1
            if (r6 != r9) goto L1a
            goto L2c
        L1a:
            int r4 = r2.length()
            java.lang.Object r8 = r8.f777b
            r1 = r8
            android.text.TextPaint r1 = (android.text.TextPaint) r1
            r3 = 0
            r5 = 0
            r7 = 2
            int r8 = r1.getTextRunCursor(r2, r3, r4, r5, r6, r7)
            if (r8 != r9) goto L2d
        L2c:
            return r9
        L2d:
            return r6
    }

    public void e(Sb.C4 r3, float r4) {
            r2 = this;
            java.lang.Object r0 = r2.f776a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r3)
            java.lang.Object r3 = r2.f777b
            float[] r3 = (float[]) r3
            int r3 = r3.length
            int r1 = r0.size()
            if (r3 >= r1) goto L27
            java.lang.Object r3 = r2.f777b
            float[] r3 = (float[]) r3
            int r1 = r0.size()
            int r1 = r1 + 2
            float[] r3 = java.util.Arrays.copyOf(r3, r1)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            r2.f777b = r3
        L27:
            java.lang.Object r2 = r2.f777b
            float[] r2 = (float[]) r2
            int r3 = r0.size()
            int r3 = r3 + (-1)
            r2[r3] = r4
            return
    }
}
