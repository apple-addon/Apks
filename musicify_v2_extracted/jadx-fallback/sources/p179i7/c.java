package p179i7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Ic.m<android.graphics.Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f59686d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59688c;

    static {
            java.lang.String r0 = "com.apple.android.music.cache.FitCenterCropToViewTransformation"
            java.nio.charset.Charset r1 = Ic.f.f7587a
            byte[] r0 = r0.getBytes(r1)
            p179i7.c.f59686d = r0
            return
    }

    @Override // Ic.m
    public final Kc.v<android.graphics.Bitmap> a(android.content.Context r11, Kc.v<android.graphics.Bitmap> r12, int r13, int r14) {
            r10 = this;
            com.bumptech.glide.c r0 = com.bumptech.glide.c.a(r11)
            Lc.b r0 = r0.f52344a
            java.lang.Object r1 = r12.get()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            int r2 = r1.getWidth()
            float r2 = (float) r2
            int r3 = r1.getHeight()
            float r3 = (float) r3
            float r2 = r2 / r3
            float r3 = (float) r13
            float r4 = (float) r14
            float r3 = r3 / r4
            r5 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 > 0) goto L3d
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 <= 0) goto L3d
            Rc.r r10 = new Rc.r
            r10.<init>()
            android.content.res.Resources r14 = r11.getResources()
            int r0 = L8.a.f11626q
            r0 = 2131165631(0x7f0701bf, float:1.7945485E38)
            float r14 = r14.getDimension(r0)
            float r4 = r4 - r14
            int r14 = (int) r4
            Kc.v r10 = r10.a(r11, r12, r13, r14)
            return r10
        L3d:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r13 != r2) goto L44
            r1.getWidth()
        L44:
            if (r14 != r2) goto L49
            r1.getHeight()
        L49:
            r11.getApplicationContext()
            int r11 = r10.f59687b
            if (r11 == 0) goto L61
            int r10 = r10.f59688c
            if (r10 != 0) goto L55
            goto L61
        L55:
            int r13 = r1.getWidth()
            int r14 = r1.getHeight()
            if (r11 != r13) goto L64
            if (r14 != r10) goto L64
        L61:
            r2 = r1
            goto Lf1
        L64:
            int r2 = r11 - r13
            int r2 = java.lang.Math.abs(r2)
            float r2 = (float) r2
            int r3 = r10 - r14
            int r3 = java.lang.Math.abs(r3)
            float r3 = (float) r3
            float r4 = (float) r11
            float r5 = r2 / r4
            float r6 = (float) r10
            float r7 = r3 / r6
            r8 = 1092616192(0x41200000, float:10.0)
            int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r2 >= 0) goto L8e
            int r2 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r2 >= 0) goto L8e
            r2 = 1028443341(0x3d4ccccd, float:0.05)
            int r3 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r3 >= 0) goto L8e
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 >= 0) goto L8e
            goto L61
        L8e:
            android.graphics.Bitmap$Config r2 = r1.getConfig()
            if (r2 == 0) goto L99
            android.graphics.Bitmap$Config r2 = r1.getConfig()
            goto L9b
        L99:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
        L9b:
            android.graphics.Bitmap r2 = r0.e(r11, r10, r2)
            r3 = 1
            r2.setHasAlpha(r3)
            int r3 = r13 - r11
            int r3 = r3 / 2
            r5 = 0
            int r3 = java.lang.Math.max(r5, r3)
            int r7 = r14 - r10
            int r7 = r7 / 2
            int r7 = java.lang.Math.max(r5, r7)
            int r8 = java.lang.Math.min(r11, r13)
            int r9 = java.lang.Math.min(r10, r14)
            if (r13 <= r11) goto Lda
            if (r14 <= r10) goto Lda
            float r3 = (float) r13
            float r3 = r3 / r4
            float r7 = (float) r14
            float r7 = r7 / r6
            int r8 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r8 >= 0) goto Ld0
            float r6 = r6 * r3
            int r3 = (int) r6
            int r14 = r14 - r3
            int r7 = r14 / 2
            r14 = r3
            r3 = r5
            goto Ldc
        Ld0:
            float r4 = r4 * r7
            int r3 = (int) r4
            int r13 = r13 - r3
            int r13 = r13 / 2
            r7 = r3
            r3 = r13
            r13 = r7
            r7 = r5
            goto Ldc
        Lda:
            r13 = r8
            r14 = r9
        Ldc:
            android.graphics.Rect r4 = new android.graphics.Rect
            int r13 = r13 + r3
            int r14 = r14 + r7
            r4.<init>(r3, r7, r13, r14)
            android.graphics.Rect r13 = new android.graphics.Rect
            r13.<init>(r5, r5, r11, r10)
            android.graphics.Canvas r10 = new android.graphics.Canvas
            r10.<init>(r2)
            r11 = 0
            r10.drawBitmap(r1, r4, r13, r11)
        Lf1:
            boolean r10 = r1.equals(r2)
            if (r10 == 0) goto Lf8
            return r12
        Lf8:
            Rc.e r10 = Rc.C1885e.d(r0, r2)
            return r10
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r1) {
            r0 = this;
            byte[] r0 = p179i7.c.f59686d
            r1.update(r0)
            return
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p179i7.c
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            i7.c r4 = (p179i7.c) r4
            int r0 = r4.f59687b
            int r2 = r3.f59687b
            if (r2 != r0) goto L16
            int r3 = r3.f59688c
            int r4 = r4.f59688c
            if (r3 != r4) goto L16
            r3 = 1
            return r3
        L16:
            return r1
    }

    @Override // Ic.f
    public final int hashCode() {
            r0 = this;
            r0 = 0
            return r0
    }
}
