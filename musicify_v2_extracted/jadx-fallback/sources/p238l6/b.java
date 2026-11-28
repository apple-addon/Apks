package p238l6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p238l6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f63431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f63432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f63433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f63434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f63435e;

    public b() {
            r1 = this;
            r0 = 0
            r1.<init>(r0, r0, r0, r0)
            return
    }

    public b(float r3, float r4, float r5, float r6) {
            r2 = this;
            r2.<init>()
            r2.f63431a = r3
            r2.f63432b = r4
            r2.f63433c = r5
            r2.f63434d = r6
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 < 0) goto L4d
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 < 0) goto L4d
            int r1 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r1 < 0) goto L4d
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 < 0) goto L4d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<l6.b> r1 = p238l6.b.class
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            r1 = 45
            r0.append(r1)
            r0.append(r3)
            r3 = 44
            r0.append(r3)
            r0.append(r4)
            r0.append(r3)
            r0.append(r5)
            r0.append(r3)
            r0.append(r6)
            java.lang.String r3 = r0.toString()
            r2.f63435e = r3
            return
        L4d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "All radii must be >= 0."
            r2.<init>(r3)
            throw r2
    }

    @Override // p238l6.c
    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f63435e
            return r0
    }

    @Override // p238l6.c
    public final android.graphics.Bitmap b(android.graphics.Bitmap r12, p198j6.g r13) {
            r11 = this;
            r0 = 2
            r1 = 0
            android.graphics.Paint r2 = new android.graphics.Paint
            r3 = 3
            r2.<init>(r3)
            j6.g r4 = p198j6.g.f60224c
            boolean r4 = kotlin.jvm.internal.l.c(r13, r4)
            if (r4 == 0) goto L26
            int r13 = r12.getWidth()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            int r4 = r12.getHeight()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r13, r4)
            goto L8d
        L26:
            j6.a r4 = r13.f60225a
            boolean r5 = r4 instanceof p198j6.a.C0719a
            j6.a r6 = r13.f60226b
            if (r5 == 0) goto L48
            boolean r5 = r6 instanceof p198j6.a.C0719a
            if (r5 == 0) goto L48
            j6.a$a r4 = (p198j6.a.C0719a) r4
            int r13 = r4.f60219a
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            j6.a$a r6 = (p198j6.a.C0719a) r6
            int r4 = r6.f60219a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r13, r4)
            goto L8d
        L48:
            int r4 = r12.getWidth()
            int r5 = r12.getHeight()
            j6.a r13 = r13.f60225a
            boolean r7 = r13 instanceof p198j6.a.C0719a
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 == 0) goto L5d
            j6.a$a r13 = (p198j6.a.C0719a) r13
            int r13 = r13.f60219a
            goto L5e
        L5d:
            r13 = r8
        L5e:
            boolean r7 = r6 instanceof p198j6.a.C0719a
            if (r7 == 0) goto L66
            j6.a$a r6 = (p198j6.a.C0719a) r6
            int r8 = r6.f60219a
        L66:
            j6.f r6 = p198j6.f.FILL
            double r4 = Z5.h.a(r4, r5, r13, r8, r6)
            int r13 = r12.getWidth()
            double r6 = (double) r13
            double r6 = r6 * r4
            int r13 = p347qi.a.a(r6)
            int r6 = r12.getHeight()
            double r6 = (double) r6
            double r4 = r4 * r6
            int r4 = p347qi.a.a(r4)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r13, r4)
        L8d:
            java.lang.Object r13 = r5.component1()
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            java.lang.Object r4 = r5.component2()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            android.graphics.Bitmap$Config r5 = r12.getConfig()
            if (r5 != 0) goto La9
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
        La9:
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createBitmap(r13, r4, r5)
            android.graphics.Canvas r6 = new android.graphics.Canvas
            r6.<init>(r5)
            android.graphics.PorterDuff$Mode r7 = android.graphics.PorterDuff.Mode.CLEAR
            r6.drawColor(r1, r7)
            android.graphics.Matrix r7 = new android.graphics.Matrix
            r7.<init>()
            int r8 = r12.getWidth()
            int r9 = r12.getHeight()
            j6.f r10 = p198j6.f.FILL
            double r8 = Z5.h.a(r8, r9, r13, r4, r10)
            float r8 = (float) r8
            float r13 = (float) r13
            int r9 = r12.getWidth()
            float r9 = (float) r9
            float r9 = r9 * r8
            float r13 = r13 - r9
            float r9 = (float) r0
            float r13 = r13 / r9
            float r4 = (float) r4
            int r10 = r12.getHeight()
            float r10 = (float) r10
            float r10 = r10 * r8
            float r4 = r4 - r10
            float r4 = r4 / r9
            r7.setTranslate(r13, r4)
            r7.preScale(r8, r8)
            android.graphics.BitmapShader r13 = new android.graphics.BitmapShader
            android.graphics.Shader$TileMode r4 = android.graphics.Shader.TileMode.CLAMP
            r13.<init>(r12, r4, r4)
            r13.setLocalMatrix(r7)
            r2.setShader(r13)
            float r12 = r11.f63431a
            float r13 = r11.f63432b
            float r4 = r11.f63434d
            float r11 = r11.f63433c
            r7 = 8
            float[] r7 = new float[r7]
            r7[r1] = r12
            r1 = 1
            r7[r1] = r12
            r7[r0] = r13
            r7[r3] = r13
            r12 = 4
            r7[r12] = r4
            r12 = 5
            r7[r12] = r4
            r12 = 6
            r7[r12] = r11
            r12 = 7
            r7[r12] = r11
            android.graphics.RectF r11 = new android.graphics.RectF
            int r12 = r6.getWidth()
            float r12 = (float) r12
            int r13 = r6.getHeight()
            float r13 = (float) r13
            r0 = 0
            r11.<init>(r0, r0, r12, r13)
            android.graphics.Path r12 = new android.graphics.Path
            r12.<init>()
            android.graphics.Path$Direction r13 = android.graphics.Path.Direction.CW
            r12.addRoundRect(r11, r7, r13)
            r6.drawPath(r12, r2)
            return r5
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p238l6.b
            if (r1 == 0) goto L2b
            l6.b r4 = (p238l6.b) r4
            float r1 = r4.f63431a
            float r2 = r3.f63431a
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L2b
            float r1 = r3.f63432b
            float r2 = r4.f63432b
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L2b
            float r1 = r3.f63433c
            float r2 = r4.f63433c
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L2b
            float r3 = r3.f63434d
            float r4 = r4.f63434d
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L2b
            return r0
        L2b:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f63431a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f63432b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f63433c
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f63434d
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }
}
