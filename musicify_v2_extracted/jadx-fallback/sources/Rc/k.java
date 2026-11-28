package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends Rc.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f17113b = null;

    static {
            java.lang.String r0 = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1"
            java.nio.charset.Charset r1 = Ic.f.f7587a
            byte[] r0 = r0.getBytes(r1)
            Rc.k.f17113b = r0
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r1) {
            r0 = this;
            byte[] r0 = Rc.k.f17113b
            r1.update(r0)
            return
    }

    @Override // Rc.f
    public final android.graphics.Bitmap c(Lc.b r6, android.graphics.Bitmap r7, int r8, int r9) {
            r5 = this;
            android.graphics.Paint r5 = Rc.B.f17084a
            int r5 = java.lang.Math.min(r8, r9)
            float r8 = (float) r5
            r9 = 1073741824(0x40000000, float:2.0)
            float r0 = r8 / r9
            int r1 = r7.getWidth()
            int r2 = r7.getHeight()
            float r1 = (float) r1
            float r3 = r8 / r1
            float r2 = (float) r2
            float r4 = r8 / r2
            float r3 = java.lang.Math.max(r3, r4)
            float r1 = r1 * r3
            float r3 = r3 * r2
            float r2 = r8 - r1
            float r2 = r2 / r9
            float r8 = r8 - r3
            float r8 = r8 / r9
            android.graphics.RectF r9 = new android.graphics.RectF
            float r1 = r1 + r2
            float r3 = r3 + r8
            r9.<init>(r2, r8, r1, r3)
            android.graphics.Bitmap r8 = Rc.B.c(r6, r7)
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.RGBA_F16
            android.graphics.Bitmap$Config r2 = r7.getConfig()
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L3c
            goto L3e
        L3c:
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
        L3e:
            android.graphics.Bitmap r5 = r6.e(r5, r5, r1)
            r1 = 1
            r5.setHasAlpha(r1)
            java.util.concurrent.locks.Lock r1 = Rc.B.f17087d
            r1.lock()
            android.graphics.Canvas r2 = new android.graphics.Canvas     // Catch: java.lang.Throwable -> L6b
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L6b
            android.graphics.Paint r3 = Rc.B.f17085b     // Catch: java.lang.Throwable -> L6b
            r2.drawCircle(r0, r0, r0, r3)     // Catch: java.lang.Throwable -> L6b
            android.graphics.Paint r0 = Rc.B.f17086c     // Catch: java.lang.Throwable -> L6b
            r3 = 0
            r2.drawBitmap(r8, r3, r9, r0)     // Catch: java.lang.Throwable -> L6b
            r2.setBitmap(r3)     // Catch: java.lang.Throwable -> L6b
            r1.unlock()
            boolean r7 = r8.equals(r7)
            if (r7 != 0) goto L6a
            r6.c(r8)
        L6a:
            return r5
        L6b:
            r5 = move-exception
            r1.unlock()
            throw r5
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof Rc.k
            return r0
    }

    @Override // Ic.f
    public final int hashCode() {
            r0 = this;
            r0 = 1101716364(0x41aadb8c, float:21.3572)
            return r0
    }
}
