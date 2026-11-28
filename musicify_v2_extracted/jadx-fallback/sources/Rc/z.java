package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z extends Rc.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f17167c = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17168b;

    static {
            java.lang.String r0 = "com.bumptech.glide.load.resource.bitmap.RoundedCorners"
            java.nio.charset.Charset r1 = Ic.f.f7587a
            byte[] r0 = r0.getBytes(r1)
            Rc.z.f17167c = r0
            return
    }

    public z(int r3) {
            r2 = this;
            r2.<init>()
            if (r3 <= 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            java.lang.String r1 = "roundingRadius must be greater than 0."
            P0.o.f(r1, r0)
            r2.f17168b = r3
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r2) {
            r1 = this;
            byte[] r0 = Rc.z.f17167c
            r2.update(r0)
            r0 = 4
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            int r1 = r1.f17168b
            java.nio.ByteBuffer r1 = r0.putInt(r1)
            byte[] r1 = r1.array()
            r2.update(r1)
            return
    }

    @Override // Rc.f
    public final android.graphics.Bitmap c(Lc.b r7, android.graphics.Bitmap r8, int r9, int r10) {
            r6 = this;
            android.graphics.Paint r9 = Rc.B.f17084a
            int r6 = r6.f17168b
            r9 = 0
            r10 = 1
            if (r6 <= 0) goto La
            r0 = r10
            goto Lb
        La:
            r0 = r9
        Lb:
            java.lang.String r1 = "roundingRadius must be greater than 0."
            P0.o.f(r1, r0)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGBA_F16
            android.graphics.Bitmap$Config r1 = r8.getConfig()
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L1d
            goto L1f
        L1d:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
        L1f:
            android.graphics.Bitmap r1 = Rc.B.c(r7, r8)
            int r2 = r1.getWidth()
            int r3 = r1.getHeight()
            android.graphics.Bitmap r0 = r7.e(r2, r3, r0)
            r0.setHasAlpha(r10)
            android.graphics.BitmapShader r2 = new android.graphics.BitmapShader
            android.graphics.Shader$TileMode r3 = android.graphics.Shader.TileMode.CLAMP
            r2.<init>(r1, r3, r3)
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>()
            r3.setAntiAlias(r10)
            r3.setShader(r2)
            android.graphics.RectF r10 = new android.graphics.RectF
            int r2 = r0.getWidth()
            float r2 = (float) r2
            int r4 = r0.getHeight()
            float r4 = (float) r4
            r5 = 0
            r10.<init>(r5, r5, r2, r4)
            java.util.concurrent.locks.Lock r2 = Rc.B.f17087d
            r2.lock()
            android.graphics.Canvas r4 = new android.graphics.Canvas     // Catch: java.lang.Throwable -> L78
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L78
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.CLEAR     // Catch: java.lang.Throwable -> L78
            r4.drawColor(r9, r5)     // Catch: java.lang.Throwable -> L78
            float r6 = (float) r6     // Catch: java.lang.Throwable -> L78
            r4.drawRoundRect(r10, r6, r6, r3)     // Catch: java.lang.Throwable -> L78
            r6 = 0
            r4.setBitmap(r6)     // Catch: java.lang.Throwable -> L78
            r2.unlock()
            boolean r6 = r1.equals(r8)
            if (r6 != 0) goto L77
            r7.c(r1)
        L77:
            return r0
        L78:
            r6 = move-exception
            r2.unlock()
            throw r6
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof Rc.z
            r1 = 0
            if (r0 == 0) goto Lf
            Rc.z r3 = (Rc.z) r3
            int r2 = r2.f17168b
            int r3 = r3.f17168b
            if (r2 != r3) goto Lf
            r2 = 1
            return r2
        Lf:
            return r1
    }

    @Override // Ic.f
    public final int hashCode() {
            r1 = this;
            r0 = 17
            int r1 = r1.f17168b
            int r1 = p103ed.l.g(r1, r0)
            r0 = -569625254(0xffffffffde0c355a, float:-2.52577E18)
            int r1 = p103ed.l.g(r0, r1)
            return r1
    }
}
